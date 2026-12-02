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
 *     Hitesh Soliwal (Synexia) - initial API and implementation
 *******************************************************************************/
package org.eclipse.draw2d.internal.m3;

import java.util.Arrays;

import org.eclipse.draw2d.IFigure;

/**
 * Incremental child validation: Figure.validate ends with
 * {@code children.forEach(IFigure::validate)}, which for a trusted child that
 * is already valid returns at once. This part keeps a bit per slot that is set
 * while the child may be invalid (every child when the index is created, then
 * exactly the setValid(false) calls) and validates, in child-list order, only
 * the flagged children and the children whose classes override validation.
 * Children invalidated during the pass are picked up when they lie ahead of
 * the cursor, as the stock loop would reach them.
 */
public final class M3ChildValidation {

	private final M3FigureChildren index;
	private long[] invalid = new long[1];
	// A slot remains queued until collection compacts it, even across clear/reuse.
	private boolean[] pendingQueued = new boolean[16];
	private final M3IntList pending = new M3IntList();
	private final M3IntList visit = new M3IntList();
	private final M3IntList special = new M3IntList();
	// Nested validation must not overwrite the outer pass's candidate cursor.
	// Allocate per-depth scratch only on first reentry; reuse it thereafter.
	private M3IntList[] nestedVisits;
	private M3IntList[] nestedSpecials;
	private int validationDepth;
	private int marks;
	private int validated;

	M3ChildValidation(M3FigureChildren index) {
		this.index = index;
		for (int s = 0; s < index.slots.slotLimit(); s++) {
			if (index.slots.figure(s) != null) {
				mark(s);
			}
		}
	}

	/** Children validated by the last pass (for tests and benchmarks). */
	public int validated() {
		return validated;
	}

	private boolean flagged(int slot) {
		return slot >>> 6 < invalid.length && (invalid[slot >>> 6] & (1L << slot)) != 0;
	}

	private void mark(int slot) {
		if (slot >>> 6 >= invalid.length) {
			invalid = Arrays.copyOf(invalid, Math.max((slot >>> 6) + 1, invalid.length * 2));
		}
		if (slot >= pendingQueued.length) {
			pendingQueued = Arrays.copyOf(pendingQueued, Math.max(slot + 1, pendingQueued.length * 2));
		}
		if (!flagged(slot)) {
			invalid[slot >>> 6] |= 1L << slot;
			if (!pendingQueued[slot]) {
				pendingQueued[slot] = true;
				pending.add(slot);
			}
			marks++;
		}
	}

	private void unmark(int slot) {
		if (flagged(slot)) {
			invalid[slot >>> 6] &= ~(1L << slot);
		}
	}

	void added(int slot) {
		unmark(slot);
		mark(slot);
	}

	void removed(int slot) {
		unmark(slot);
	}

	void validity(int slot, boolean valid) {
		if (valid) {
			unmark(slot);
		} else {
			mark(slot);
		}
	}

	/** Collects the flagged and always-asked children ahead of {@code cursor}, sorted by label. */
	private void collect(long cursor, M3IntList visits, M3IntList specials) {
		long[] labels = index.slots.labels();
		visits.clear();
		int kept = 0;
		for (int i = 0; i < pending.size(); i++) {
			int s = pending.get(i);
			if (flagged(s) && index.slots.figure(s) != null) {
				pending.set(kept++, s);
				if (labels[s] > cursor && (index.slots.trust(s) & M3FigureTrust.VALIDATE) != 0) {
					visits.add(s);
				}
			} else {
				pendingQueued[s] = false;
			}
		}
		while (pending.size() > kept) {
			pending.removeLast();
		}
		specials.clear();
		index.addSpecial(specials, M3FigureTrust.VALIDATE);
		for (int i = 0; i < specials.size(); i++) {
			if (labels[specials.get(i)] > cursor) {
				visits.add(specials.get(i));
			}
		}
		visits.sortBy(labels);
	}

	/** The children loop of Figure.validate. */
	public void validateChildren() {
		final int depth = validationDepth++;
		final int callerValidated = validated;
		int localValidated = 0;
		validated = 0;
		try {
			final M3IntList visits;
			final M3IntList specials;
			if (depth == 0) {
				visits = visit;
				specials = special;
			} else {
				final int index = depth - 1;
				if (nestedVisits == null || index >= nestedVisits.length) {
					int capacity = Math.max(index + 1,
							nestedVisits == null ? 1 : nestedVisits.length * 2);
					nestedVisits = nestedVisits == null ? new M3IntList[capacity]
							: Arrays.copyOf(nestedVisits, capacity);
					nestedSpecials = nestedSpecials == null ? new M3IntList[capacity]
							: Arrays.copyOf(nestedSpecials, capacity);
				}
				if (nestedVisits[index] == null) {
					nestedVisits[index] = new M3IntList();
					nestedSpecials[index] = new M3IntList();
				}
				visits = nestedVisits[index];
				specials = nestedSpecials[index];
			}
			long cursor = Long.MIN_VALUE;
			int expected = this.index.modCount;
			collect(cursor, visits, specials);
			for (int i = 0; i < visits.size(); i++) {
				int slot = visits.get(i);
				IFigure child = this.index.slots.figure(slot);
				boolean trusted = (this.index.slots.trust(slot) & M3FigureTrust.VALIDATE) != 0;
				cursor = this.index.slots.labels()[slot];
				if (trusted && !flagged(slot)) {
					continue;
				}
				unmark(slot);
				int before = marks;
				child.validate();
				validated = ++localValidated;
				this.index.checkUnmodified(expected);
				if (marks != before) {
					collect(cursor, visits, specials);
					i = -1;
				}
			}
		} finally {
			validationDepth--;
			validated = depth == 0 ? localValidated : callerValidated;
		}
	}
}
