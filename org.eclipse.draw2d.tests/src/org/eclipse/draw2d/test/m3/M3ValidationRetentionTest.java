/*******************************************************************************
 * Copyright (c) 2026 Synexia, Hitesh Soliwal (hsoliwal@gmail.com) and others.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Apache License, Version 2.0, or (at your option) the Eclipse
 * Public License 2.0, which are available at
 * https://www.apache.org/licenses/LICENSE-2.0 and
 * https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: Apache-2.0 OR EPL-2.0
 *
 * Contributors:
 *     Hitesh Soliwal (Synexia) - validation queue retention regression
 *******************************************************************************/
package org.eclipse.draw2d.test.m3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import org.eclipse.draw2d.Figure;
import org.eclipse.draw2d.IFigure;
import org.eclipse.draw2d.geometry.Rectangle;
import org.eclipse.draw2d.internal.m3.M3ChildSlots;
import org.eclipse.draw2d.internal.m3.M3ChildValidation;
import org.eclipse.draw2d.internal.m3.M3FigureChildren;
import org.eclipse.draw2d.internal.m3.M3IntList;
import org.junit.jupiter.api.Test;

/**
 * Child validation's queued slots must be bounded by the index high-water
 * mark, not by how often the same slot was invalidated or recycled.
 * Direct indexing runs in both original and viewport JVM modes.
 */
public class M3ValidationRetentionTest {

    private static final int CHILDREN = 80;

    private static Object field(Object instance, Class<?> owner, String name) throws Exception {
        Field f = owner.getDeclaredField(name);
        f.setAccessible(true);
        return f.get(instance);
    }

    private static final class Fixture {
        final List<IFigure> children = new ArrayList<>();
        final M3FigureChildren index;
        final M3ChildValidation validation;
        final M3ChildSlots slots;
        final M3IntList pending;

        Fixture() throws Exception {
            for (int i = 0; i < CHILDREN; i++) {
                Figure child = new Figure();
                child.setBounds(new Rectangle(i * 3, i * 2, 2, 2));
                children.add(child);
            }
            index = new M3FigureChildren(new Figure(), children);
            validation = index.validation();
            slots = (M3ChildSlots) field(index, M3FigureChildren.class, "slots");
            pending = (M3IntList) field(validation, M3ChildValidation.class, "pending");
        }

        void assertBounded() {
            assertTrue(pending.size() <= slots.slotLimit(),
                    "queued slots " + pending.size() + " exceed high water " + slots.slotLimit());
            boolean[] seen = new boolean[slots.slotLimit()];
            for (int i = 0; i < pending.size(); i++) {
                int s = pending.get(i);
                assertTrue(s >= 0 && s < seen.length, "unallocated slot " + s);
                assertFalse(seen[s], "duplicate retained slot " + s);
                seen[s] = true;
            }
        }
    }

    @Test
    public void removedAndReaddedChildrenNeverDuplicateQueuedSlots() throws Exception {
        Fixture f = new Fixture();
        f.assertBounded();
        for (int pass = 0; pass < 2000; pass++) {
            IFigure old = f.children.remove(f.children.size() - 1);
            int slot = f.slots.slotOf(old);
            f.index.removed(old);
            Figure replacement = new Figure();
            f.children.add(replacement);
            f.index.added(replacement, -1, f.children);
            assertEquals(slot, f.slots.slotOf(replacement));
            if (pass % 3 == 0) {
                f.index.validity(replacement, true);
                f.index.validity(replacement, false);
            }
            f.assertBounded();
            if (pass % 17 == 0) {
                f.validation.validateChildren();
                f.assertBounded();
            }
        }
        f.validation.validateChildren();
        f.assertBounded();
    }

    @Test
    public void invalidationCyclesCompactAndCanQueueAgain() throws Exception {
        Fixture f = new Fixture();
        f.validation.validateChildren();
        for (int pass = 0; pass < 1000; pass++) {
            IFigure child = f.children.get(pass % CHILDREN);
            f.index.validity(child, false);
            f.index.validity(child, true);
            f.index.validity(child, false);
            f.assertBounded();
            if (pass % 19 == 0) f.validation.validateChildren();
        }
        for (IFigure child : f.children) f.index.validity(child, true);
        f.validation.validateChildren();
        assertEquals(0, f.pending.size(), "stale membership must compact away");
        for (IFigure child : f.children) f.index.validity(child, false);
        f.assertBounded();
        assertEquals(CHILDREN, f.pending.size());
        f.validation.validateChildren();
        assertEquals(CHILDREN, f.validation.validated());
        f.assertBounded();
    }
}
