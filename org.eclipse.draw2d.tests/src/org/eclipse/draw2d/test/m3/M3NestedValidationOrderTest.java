/*
 * Copyright (c) 2026 Synexia and others.
 * SPDX-License-Identifier: Apache-2.0 OR EPL-2.0
 */
package org.eclipse.draw2d.test.m3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.draw2d.Figure;
import org.eclipse.draw2d.IFigure;
import org.eclipse.draw2d.internal.m3.M3ChildValidation;
import org.eclipse.draw2d.internal.m3.M3FigureChildren;
import org.eclipse.draw2d.internal.m3.M3FigureTrust;
import org.junit.jupiter.api.Test;

/** Re-entrant validation cannot overwrite the outer figure-order snapshot. */
public class M3NestedValidationOrderTest {

    private static final class CountingFigure extends Figure {
        private final char name;
        private final StringBuilder events;
        private final Runnable callback;

        CountingFigure(char name, StringBuilder events, Runnable callback) {
            this.name = name;
            this.events = events;
            this.callback = callback;
        }

        @Override
        public void validate() {
            events.append(name);
            if (callback != null) callback.run();
        }
    }

    private static Figure trigger(StringBuilder events, Runnable callback) {
        Figure first = new Figure();
        first.add(new CountingFigure('A', events, callback));
        first.invalidateTree();
        return first;
    }

    private static M3ChildValidation index(Figure first, IFigure... rest) {
        List<IFigure> children = new ArrayList<>();
        children.add(first);
        for (IFigure child : rest) children.add(child);
        return new M3FigureChildren(new Figure(), children).validation();
    }

    @Test
    public void nestedValidationKeepsOuterUntrustedSiblings() {
        StringBuilder events = new StringBuilder();
        M3ChildValidation[] active = new M3ChildValidation[1];
        boolean[] once = {false};
        Figure first = trigger(events, () -> {
            if (!once[0]) {
                once[0] = true;
                active[0].validateChildren();
            }
        });
        CountingFigure b = new CountingFigure('B', events, null);
        CountingFigure c = new CountingFigure('C', events, null);
        assertTrue((M3FigureTrust.of(first) & M3FigureTrust.VALIDATE) != 0);
        assertEquals(0, M3FigureTrust.of(b) & M3FigureTrust.VALIDATE);
        active[0] = index(first, b, c);
        active[0].validateChildren();
        assertEquals("ABCBC", events.toString());
        assertEquals(3, active[0].validated());
        events.setLength(0);
        active[0].validateChildren();
        assertEquals("BC", events.toString());
        assertEquals(2, active[0].validated());
    }

    @Test
    public void multipleNestedFramesPreserveIndependentVisitOrders() {
        StringBuilder events = new StringBuilder();
        M3ChildValidation[] active = new M3ChildValidation[1];
        boolean[] firstEntry = {false};
        boolean[] secondEntry = {false};
        Figure first = trigger(events, () -> {
            if (!firstEntry[0]) {
                firstEntry[0] = true;
                active[0].validateChildren();
            }
        });
        CountingFigure b = new CountingFigure('B', events, () -> {
            if (!secondEntry[0]) {
                secondEntry[0] = true;
                active[0].validateChildren();
            }
        });
        active[0] = index(first, b,
                new CountingFigure('C', events, null),
                new CountingFigure('D', events, null));
        active[0].validateChildren();
        assertEquals("ABBCDCDBCD", events.toString());
        assertEquals(4, active[0].validated());
    }

    @Test
    public void failedNestedCallRestoresTheParentValidationFrame() {
        StringBuilder events = new StringBuilder();
        M3ChildValidation[] active = new M3ChildValidation[1];
        boolean[] once = {false};
        boolean[] throwOnce = {true};
        Figure first = trigger(events, () -> {
            if (!once[0]) {
                once[0] = true;
                active[0].validateChildren();
            }
        });
        CountingFigure b = new CountingFigure('B', events, () -> {
            if (throwOnce[0]) {
                throwOnce[0] = false;
                throw new IllegalStateException("expected nested failure"); //$NON-NLS-1$
            }
        });
        active[0] = index(first, b, new CountingFigure('C', events, null));
        assertThrows(IllegalStateException.class, () -> active[0].validateChildren());
        events.setLength(0);
        active[0].validateChildren();
        assertEquals("BC", events.toString());
        assertEquals(2, active[0].validated());
    }
}
