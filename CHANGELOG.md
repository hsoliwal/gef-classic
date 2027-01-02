# Unreleased fork changes (hsoliwal/gef-classic)

> **Unreleased draft. This is not a release.** No version, release name,
> update site or date has been decided (see "Open before release"). This
> section describes the fork. The sections after it, from "GEF Classic 3.30.0"
> on, are upstream's changelog.
>
> - Checked against `master` at `3746c324fb4d` (merge of #55, 2026-12-04).
>   The previous check was at `d1e3f48a2ed9` (merge of #49, 2026-11-30).
> - Covers the pull requests merged into `master` from #1 to #55 (2026-10-04
>   to 2026-12-04). In the topic sections, pull requests that only change
>   documentation, agent policy, CI, tests or proof material are not itemised;
>   #52 (CI) is one of them. The section "Changes merged from 2026-11-30 to
>   2026-12-04" lists every change of #54 and #55, including CI and tests; #53
>   changed only these notes.
>   GitHub counts 54 merged pull requests. #6 and #16 were merged into other
>   branches, and #1 and #2 were merged before the `master` baseline commit
>   `6c47ea1` ("First public release baseline", 2026-10-07); none of these four
>   is in `master`'s history. #46 was closed without merging. #49 merged
>   upstream `master` (see "What the fork is based on").
> - Measured numbers are copied from the pull request named next to them. They
>   come from the author's headless local runs and are not CI benchmarks.

## Read this first

- **Behaviour changes without any property:**
  - printed output changes size on systems whose screen DPI is not 96
    (upstream PR eclipse-gef/gef-classic#992, adopted in #30);
  - connections whose anchors are scrolled out of view, but whose path crosses
    the viewport, are now painted (#43);
  - Zest core requires Draw2d 3.22.0 or later, and disposing a `Graph` disposes
    its cached label images (upstream PR #1084, adopted in #30);
  - `MarqueeSelectionTool.setGlobalMarqueeRectangleFigureCreator(null)` now
    throws `NullPointerException` at the call (#48).

  See "Default behaviour changes" and "Upgrade notes".
- **Three adopted upstream pull requests are still open upstream** (#992,
  #1084, #1121). If upstream merges them in a different form, the fork and
  upstream will differ.
- **Version numbers collide with upstream.** The fork keeps upstream's
  `org.eclipse.*` bundle names.
  - **Bundle:** the fork's `org.eclipse.gef` 3.27.0 carries both the
    `MarqueeSelectionTool` creator API (#48) and upstream's
    `HierarchicalGridLayer.setLineWidth`, `setMajorAlpha` and `setMinorAlpha`
    (all `@since 3.27`, merged in #49). Upstream `master` also has
    `org.eclipse.gef` 3.27.0 (`a1f94cf9a5`, 2026-11-18), but with only the
    `HierarchicalGridLayer` setters. The same bundle version therefore carries
    different API in the fork and upstream.
  - **Features:** the fork keeps upstream's 3.30 versions, so a future upstream
    3.30.0 release would carry the same feature versions with different
    content.
- **No API analysis gate.** The build runs only the p2
  `compare-version-with-baselines` check, which does not check `@since` tags or
  minor bumps for new API.
- **Merged pull requests that describe themselves as unqualified:** #37, #42,
  #43, #51, #52, #54 and #55 are titled DRAFT or HOLD. #37, #42 and #43 list
  native pixel, resource or performance checks as not run; #51 lists
  source-built native Tycho/JUnit runs on GTK, Win32 and Cocoa as not done.
  #55 lists measured UI, heap and latency workloads as not done. #47 states
  that the GEF release stays HOLD for the full Windows/GTK/Cocoa native matrix,
  pixels, resources and performance.

## Open before release

These are owner decisions. These notes do not decide them.

- **Adopted upstream pull requests.** Whether to ship #992 (print scale), #1084
  (Zest image registry) and #1121 (marquee creator API) while they are still
  open upstream.
- **Release name, update site and versions**, given the bundle and feature
  version collisions with upstream described above.
- **Defaults.** Whether to make the Draw2d viewport mode or sparse native
  repaint a default. Both are off on `master`.
- **Upstream sync (done for now).** #49 merged upstream `master` at
  `a3e0737368`; on 2026-11-30 and again on 2026-12-04 upstream had no newer
  commit. Later upstream commits will need another sync before a release.
- **API analysis.** Whether to add an API Tools step to the build. Upstream
  does not run one in Maven either.
- **Source-byte check (pins updated).** #52 updated the "Draw2D product
  source-byte admission" workflow to eight pinned files. #55 added a ninth,
  `M3NestedValidationOrderTest.java`, and updated the pins of
  `M3ChildValidation.java` and `Draw2dTestSuite.java`; the check passed on
  #55's last head (run 46870231757). It compares file hashes only.
- **Licensing presentation.** See "Licensing facts". No decision is recorded
  here.
- **Placement of these notes.** They are a section of `CHANGELOG.md`, above
  upstream's entries.

## What the fork is based on

- **Upstream base:** eclipse-gef/gef-classic `master` at `a3e0737368`
  (2026-11-29, "Add major and minor alpha setters for HierarchicalGridLayer"),
  merged into the fork by #49. That is the 3.30 development stream, after the
  3.29.0 release (tag `R_3_29`, 2026-09-01). On 2026-11-30 upstream `master`
  had no newer commit.
- **What #49 brought in** (upstream commits `a1f94cf9a5`, `7c44156d44`,
  `c376f589a0` and `a3e0737368`):
  - `HierarchicalGridLayer.setLineWidth`, `setMajorAlpha` and `setMinorAlpha`
    (`@since 3.27`), with upstream's raise of `org.eclipse.gef` to 3.27.0;
  - lazy GEF activation during workbench startup: `ColorProviderService` is now
    a `ServiceTracker` that the GEF bundle activator opens, instead of a
    declarative-services component. `org.eclipse.gef` therefore declares
    `Import-Package: org.osgi.util.tracker;version="[1.5,2.0)"` instead of
    `Service-Component`, and upstream's `ColorProviderServiceTest` is added;
  - a newer `actions/setup-java` in CI.
- **Requirements** are otherwise unchanged: the bundles keep `JavaSE-17`, and
  Draw2d accepts SWT 3.126 or later. CI builds and tests on Java 21 and 25.

## Versions

| Bundle or feature | Released in 3.29.0 | Upstream base (`a3e0737368`) | Fork `master` |
|---|---|---|---|
| `org.eclipse.draw2d` | 3.23.100 | 3.24.0 | 3.24.0 |
| `org.eclipse.gef` | 3.26.100 | 3.27.0 | **3.27.0** |
| `org.eclipse.zest.core` | 1.19.0 | 1.19.100 | 1.19.100 |
| All 7 features | 3.29.0 | 3.30.0 | 3.30.0 |

- `org.eclipse.gef` 3.27.0: #48 raised it for the new public API in
  `MarqueeSelectionTool` and changed those `@since` tags from 3.26 to 3.27.
  Upstream raised it separately (`a1f94cf9a5`) for the `HierarchicalGridLayer`
  setters. Since #49, the fork's 3.27.0 carries both APIs, while upstream's
  3.27.0 carries only the setters.
- Draw2d needs no minor bump: its only new API in this stream,
  `Label.setIconSize` (`@since 3.24`), comes from upstream.
- Zest core needs no minor bump: its new classes are in
  `org.eclipse.zest.core.widgets.internal`, exported only to
  `org.eclipse.zest.tests`.

## Draw2d: opt-in viewport mode

Off by default. With `-Ddraw2d.viewport.mode=viewport`, a container with many
children keeps a child index. Painting, hit testing, validation, `XYLayout` and
freeform extents then cost work proportional to the visible or changed
children instead of all children (#14, #15).

- The index lives in the existing `Figure`, `Layer`, `XYLayout`,
  `AbstractConstraintLayout` and `FreeformHelper` code. No figure, canvas or
  update manager is replaced.
- A container whose class overrides `getChildren()` or
  `getChildrenRevIterable()` is not indexed. A child whose class overrides the
  bounds, visibility, hit-test or validation methods is answered by the stock
  code for those questions.
- Without the property, each hook reduces to one constant test, and Draw2d
  behaves as upstream.

| Property | Default | Effect |
|---|---|---|
| `draw2d.viewport.mode` | unset (`original`) | `viewport` turns the mode on; any other value keeps stock Draw2d |
| `draw2d.viewport.minChildren` | `64` | child count at which a container gets its index |
| `draw2d.viewport.trustConstraints` | `false` | `true` lets `XYLayout` skip its snapshot sweep. Only safe when constraints are replaced through `setConstraint`, never changed in place |
| `draw2d.viewport.verify` | `false` | `true` re-checks every indexed answer against the stock scan and throws `IllegalStateException` on a difference. Meant for test runs |

Measured on a headless figure stack with 100,000 nodes, stock against viewport
mode:

| Operation | #14 | #15 (after its optimization pass) |
|---|---|---|
| `findFigureAt` | 1,906 µs to 1.3 µs | 3.65 ms to 0.6 µs |
| `findMouseEventTargetAt` | 1,449 µs to 2.6 µs | not re-measured |
| paint of a 50 x 50 damage | 2.56 ms to 21 µs | 4.35 ms to 0.7 µs |
| move one node and update | 106 ms to 5.1 to 5.6 ms (48 µs with `trustConstraints`) | 28.4 ms and 3.2 MB to 2.35 ms and 1 KB (0.19 ms with `trustConstraints`) |
| freeform extent after a move | 3.29 ms to 2.5 to 7 µs | not re-measured |
| scroll and update | not measured | 24 ms to 53 µs |

- #15 also reports 0 bytes allocated per paint and per hit test in steady
  state.
- Both pull requests check the mode with a recorded differential: stock Draw2d
  and the fork run the same seeded public-API scripts in separate class loaders
  (24 seeds x 400 steps x 3 variants, identical).
- Later fixes inside the mode:
  - **#17:** the retained preferred and dirty slot queues stay bounded across
    relayouts. With 64 children and 1,000 relayouts, the preferred list grew to
    64,064 entries and the dirty list to 1,064 before; both stay at 64 after.
  - **#34:** vacated spatial-hash cells are reclaimed when figures move. With
    one figure moving over 8,192 positions, the table reached 16,384 slots
    before and stays at 32 after.
  - **#51:** the child-validation worklist keeps at most one entry per child
    slot when children are removed and re-added, or their validity is toggled.
    In an isolated model of the validator, 50,000 validity toggles left 50,130
    queue entries before and 130 after. The pull request is titled DRAFT/HOLD
    and compiled the validator against test-only stand-ins for that model. Its
    new `M3ValidationRetentionTest` runs in the Draw2d suite.
  - **#55:** when a child's `validate()` re-enters its parent's validation
    synchronously, the outer pass no longer loses a callback. Before, the
    nested pass overwrote the outer pass's lists, so a sibling whose class
    overrides validation could be validated one time too few (`ABCC` instead
    of `ABCBC` in #55's reproduction). See "Changes merged from 2026-11-30 to
    2026-12-04".

## Draw2d: opt-in sparse native repaint

Off by default. With `-Ddraw2d.native.sparseDamage=true`,
`DeferredUpdateManager` can send up to 32 separate `Control.redraw` rectangles
instead of one bounding rectangle (#42).

- It applies only to the exact `DeferredUpdateManager` class with a
  `NativeGraphicsSource`, and only when the rectangles cover at most 25% of the
  bounding rectangle.
- Otherwise it falls back to the stock single-rectangle repaint. It also falls
  back when a listener replaces the root or the graphics source during the
  update.
- **No speedup is claimed.** #42 notes that several `redraw` calls are not one
  native batch and may be slower on some platforms.

## Default behaviour changes in Draw2d

These apply without any property.

- **Damage aggregation (#7).** An empty clipped contribution no longer becomes
  the origin of the repaint area. In one offscreen-first scene, the requested
  graphics bounds shrank from (0, 0, 330, 210) to (320, 200, 10, 10), that is
  from 69,300 to 100 pixels. This measures the requested repaint area, not
  frame time.
- **`Geometry.linesIntersect` (#19; #20 carried the same change).** The
  orientation test now computes the exact sign for any `int` coordinates,
  without `BigInteger` and without allocating. Before, signed `long` overflow
  could misclassify segments near the `int` limits. Against an exact-integer
  reference, the old code disagreed on 3,909 selected boundary cases. The
  public signature is unchanged.
- **`ManhattanConnectionRouter.getDirection` (#35).** The four distances are
  computed in `long` before subtracting, so very large coordinates no longer
  pick the wrong anchor side. In 80,000 checks against a `BigInteger`
  reference, the old code was wrong 7,954 times and the new code never. The tie
  order (LEFT, UP, DOWN, RIGHT) is unchanged.
- **Connections crossing nested viewports (#43).**
  `ViewportAwareConnectionLayerClippingStrategy` used to hide a connection
  whenever its source or target anchor was outside the nearest common viewport.
  It now hides it only when the routed polyline does not cross that viewport
  either. As a result, more connections are painted than upstream paints. The
  clip is still the common viewport's rectangle; per-fragment clipping is not
  implemented.

## Upstream pull requests adopted before upstream merged them (#30)

| Upstream PR | State upstream on 2026-11-30 | What it changes |
|---|---|---|
| eclipse-gef/gef-classic#992 "Unify print result for all OS" | open | `PrintFigureOperation` scales by the printer DPI divided by 96 instead of by the printer DPI divided by the screen DPI. `PrinterGraphics` scales font heights by the screen DPI divided by 96; the graphics zoom and the printer DPI no longer enter that calculation. **Printed output changes size on systems whose screen DPI is not 96.** |
| eclipse-gef/gef-classic#1084 "[Zest] Fix memory-leak in GraphLabel when images are cached" | open | The Zest `Graph` now uses its own `LightweightSystem` and an image registry. Images cached by `CachedLabel` are registered there and disposed with the `Graph`, instead of never. `org.eclipse.zest.core` now requires Draw2d 3.22.0 or later (was 3.21.0). |
| eclipse-gef/gef-classic#1121 "Added Creator Infrastructure for Marquee Selection Feedback Figure" | open | New public API in `MarqueeSelectionTool` (see "New public API"). |
| eclipse-gef/gef-classic#1210 "Draw images at set icon size in Label" | merged 2026-11-16 | Now identical to upstream (`Label.setIconSize`, `@since 3.24`). |

## New public API

| Bundle | API | `@since` on `master` |
|---|---|---|
| `org.eclipse.gef` | `MarqueeSelectionTool.setGlobalMarqueeRectangleFigureCreator(Supplier<? extends IFigure>)` (static) | 3.27 |
| `org.eclipse.gef` | `MarqueeSelectionTool.setMarqueeRectangleFigureCreator(Supplier<? extends IFigure>)` | 3.27 |

- `createMarqueeRectangleFigure()` returns the instance creator's figure if one
  is set, otherwise the global creator's. By default, that is the stock marquee
  figure.
- The global setter rejects `null` with a `NullPointerException` and keeps the
  current creator (#48). The instance setter accepts `null`, which means "use
  the global creator".

No other public or protected API was added, removed or changed:

- New code in Draw2d is in `org.eclipse.draw2d.internal` and the new package
  `org.eclipse.draw2d.internal.m3`. Both are exported only to friend bundles
  (`x-friends`).
- The new Zest classes `GraphLightweightSystem` and `ImageRegistry` are in
  `org.eclipse.zest.core.widgets.internal`, exported only to
  `org.eclipse.zest.tests`.

## Build changes

- **Target platform environment (#18, #21, #22).** Target-platform resolution
  keeps upstream's `JavaSE-25` for the default and `master` targets; the
  `2024-09` baseline target now resolves with `JavaSE-21` (upstream used
  `JavaSE-25` for every target). The `eclipse-run` step of the `promotion`
  module uses `JavaSE-21` (upstream: `JavaSE-25`). Bundle `JavaSE-17`
  requirements are unchanged. The documentation builds of the three
  `*.doc.isv` bundles now fail when Javadoc fails (#22).
- **Opt-in `chromellm-advice` profile (#31, #32).** It asks a local ChromeLLM
  engine for build advice before and after each module build. It is off unless
  `-Pchromellm-advice` or `-Dchromellm.advice=true` is given, and it never
  changes the build result.
- **Test reports (#47).** CI builds the Tycho test booter with a corrected
  Surefire 3.5.6 reporter, so each report declares one test per executed test
  case, and the strict report check accepts the Draw2d report.
- **Required test methods (#54, #55).** The verification build now also fails
  unless the Tycho test reports contain the two `M3ValidationRetentionTest`
  methods (#54) and the three `M3NestedValidationOrderTest` methods (#55),
  each exactly once and without failure, error or skip, in the Java 21/25
  matrix and in the three Java 21 native jobs.

## Upgrade notes

- **Printing:** expect a different print scale where the screen DPI is not 96
  (adopted upstream #992).
- **Zest:** deploy Draw2d 3.22.0 or later with this Zest core. Disposing a
  `Graph` now disposes its cached label images.
- **Connections in nested viewports:** connections whose anchors are scrolled
  out of view but whose path crosses the viewport are now painted (#43).
- **Marquee creator:** a `null` global creator now fails at the setter instead
  of at the next marquee drag (#48).
- **Opt-in modes:** the viewport mode and sparse native repaint stay off unless
  their system property is set. Set them at JVM start; they are read once.

## Changes merged from 2026-11-30 to 2026-12-04 (#53 to #55)

#53 changed only these notes. #54 was merged on 2026-11-30 and #55 on
2026-12-04; both are titled DRAFT/HOLD.

### Fixes

- **Reentrant child validation in viewport mode (#55).**
  `M3ChildValidation` gives a nested validation pass its own lists, so a
  synchronous re-entry from a child's `validate()` no longer drops a callback
  of the outer pass. The scratch lists for nested passes are allocated on the
  first re-entry and reused; the depth and the `validated()` counter are
  restored when a nested pass ends, also after an exception. This applies only
  with `-Ddraw2d.viewport.mode=viewport`; public API is unchanged.

### Performance

- No change in this range claims a speed-up. #55 states that the ordinary,
  non-reentrant pass keeps its existing lists and allocates nothing extra; it
  reports no measurement.

### CI and build

- #54: the verification build requires the two `M3ValidationRetentionTest`
  methods in the Tycho test reports of the Java 21/25 matrix and of the three
  native jobs (see "Build changes").
- #55: the same check for the three `M3NestedValidationOrderTest` methods; the
  source-byte admission workflow pins nine files instead of eight.

### Tests

- #55 adds `M3NestedValidationOrderTest` (three JUnit 5 tests: one nested
  visit, a deeper nesting, and recovery after an exception in a nested pass)
  to the Draw2d suite.
- On #55's last head, both verification runs (46870127726 and 46870231704)
  passed every job, macOS included, and "Test Results" reported 17,756 tests
  passing.
- On #54's last head, "Test Results" reported 17,753 tests passing; the macOS
  verify jobs were cancelled.

### Known issues and holds

- **No completed `master` run after #55:** the verification build for the
  merge of #55 (run 47292222764) was queued on 2026-12-04.
- **macOS jobs on `master`:** every verification build on `master` from the
  merge of #50 to the merge of #54 concluded as failed only because macOS jobs
  were cancelled; all other jobs passed (see "Test status").
- #55's description lists measured UI, heap and latency workloads under
  re-entry as not done. Its own local checks used test-only stand-ins for
  `Figure` and the child index; the CI runs on its head (above) used the real
  classes.

## Known limitations

- **Shared Zest image registry:** the fallback registry is created with
  `Display.getDefault()` when its class loads. Labels outside a Zest `Graph`
  share it, and it is disposed only with that Display.
- **Viewport mode:**
  - Containers whose class overrides `getChildren()` or
    `getChildrenRevIterable()` are not indexed.
  - `trustConstraints` gives wrong layouts if application code changes a
    constraint object in place.
- **Sparse native repaint:** no performance gain is claimed, and pixels have
  not been compared on any platform (#42).
- **Nested-viewport connections:** the connection is clipped to the common
  viewport rectangle, not to each viewport it crosses (#43).
- **API analysis:** `CachedLabel` in `org.eclipse.zest.core` calls
  `Figure.internalGetLightweightSystem()`, which is marked `@NoReference`.
  This comes from upstream PR #1084. API Tools has not been run.

## Licensing facts

Facts only. No licensing decision is recorded here.

- 27 source files on `master` contain `Apache-2.0 OR EPL-2.0`; the upstream
  base has none. 12 of them are in the shipped bundle `org.eclipse.draw2d`
  (`org/eclipse/draw2d/internal/m3`); the other 15 are tests, including
  `M3NestedValidationOrderTest` from #55.
- `LICENSE`, `NOTICE.md` and the `about.html` files are unchanged from the
  upstream base. `org.eclipse.draw2d/about.html` describes the content as
  EPL-2.0.
- The repository root has a rights notice, `M3-SYNEXIA-RIGHTS.md`.

## Test status at the time of writing

- **Checked on 2026-12-04.** The "GEF Class verification build" runs for the
  merges of #50, #51, #52, #49, #53 and #54 (runs 46363550109, 46365000613,
  46365468475, 46368424539, 46370017361 and 46375214294) all concluded as
  failed, because macOS jobs were cancelled; no job failed.
  - At the merge of #54 (`87388b6f8630`, run 46375214294, attempt 3), 11 jobs
    passed and three macOS jobs (Java 25 verify against both targets, and the
    Java 21 native job) were cancelled. "Test Results" on that commit: all
    17,753 tests pass. It reports the same at the merges of #49 and #53.
  - The run for the merge of #55 (`3746c324fb4d`, run 47292222764) was
    queued.
- The rest of this section is as written on 2026-11-30.
- **Latest completed `master` run:** "GEF Class verification build" run
  46349630760 on `038a5a8e` (merge of #48) passed all 14 of its jobs.
  - 9 verify jobs: Java 25 on Linux, Windows and macOS against the 2024-09 and
    master targets, and Java 21 on each OS against the 2024-09 target.
  - 3 native jobs: Java 21 SWT sparse-redraw jobs on Linux, Windows and macOS.
    They show that the redraw path runs; they are not a pixel comparison.
  - "Test Results": 17,746 tests, 0 failures, 0 errors; 187,950 runs, 66 of
    them skipped. Per bundle (#47): Draw2d 17,577, GEF 46, Zest 123.
- **#49 (upstream sync):** on its head `1a67a57`, 24 of the 26 checks of its
  push and pull-request runs (46354223760, 46354321612) passed. The other two,
  the "Java 21 OS macos-latest Target 2024-09 verify" job of each run, had not
  started when #49 was merged and were still queued at 06:54 UTC on
  2026-11-30. Neither run has completed, so there is no "Test Results" check
  for #49 yet.
- **#51:** on its branch, the verify jobs that had finished (Linux and Windows)
  passed; they run the Draw2d suite, which now includes
  `M3ValidationRetentionTest`. Its other verify jobs, macOS among them, were
  still queued when last checked.
- **Later `master` commits** (merges of #50, #51, #52 and #49): their runs were
  still queued or in progress when these notes were written, with no failed
  job so far.
- **"Draw2D product source-byte admission":** it failed on #51's head because
  of a stale pin, and passed on #52's head after #52 updated the pins. All
  eight pinned files match `master`.
- **Not covered:** API Tools, pixel comparison, resource and performance
  measurement, and a signed or promoted build.

# GEF Classic 3.31.0

## Draw2D

- `ScaledGraphics` and `PrinterGraphics` now scale line dash patterns and
  dash offsets with the zoom, like the line width, and `getLineAttributes()`
  returns them unzoomed. Code that scaled dashes itself to compensate for the
  missing scaling has to drop its own scaling, as the dashes are scaled twice
  otherwise.

## GEF

- New theming example view (`org.eclipse.gef.examples.theming`) to try out
  the colors of GEF and the platform in light and dark themes.
- The flow example (`org.eclipse.gef.examples.flow`) got a modern look with
  rounded shapes, new SVG icons and colors that follow a switch between the
  light and dark theme.

## Zest

- Removal of Zest 1.x API. Most noticeably, the LayoutAlgorithm.Zest1 interface
  and all of its implementations.

# GEF Classic 3.30.0

## Draw2D

- Introduction of a new `AWTGraphics` class, which supports painting on a Swing
  surface using a `Graphics2D` object.

- Introduction of a new `SVGGraphics` class, which supports exporting a Figure
  to an SVG document. This class requires Batik and is therefore only available
  in the `org.eclipse.draw2d.svg` bundle.

## GEF

## Zest

# GEF Classic 3.29.0

## Draw2D

## GEF

## Zest

- Several of the style provider interface have been deprecated for removal, with
  replacement API available:

  `IConnectionStyleProvider`, `IConnectionStyleProvider2`
  ⇒ Replaced by `ConnectionStyleDecorator`.

  `IEntityConnectionStyleProvider`, `IEntityConnectionStyleProvider2`
  ⇒ Replaced by `EntityConnectionStyleDecorator`.

  `IEntityStyleProvider`
  ⇒ Replaced by `EntityStyleDecorator`.

  `ISelfStyleProvider`
  ⇒ Replaced by `GraphDecorator`.
  
  See the [migration guide](https://github.com/eclipse-gef/gef-classic/tree/master/org.eclipse.zest.doc.isv/guide-src/migration-guide.adoc) for more details.

## General


# GEF Classic 3.28.0

## Draw2D
- Added `ImagePrintFigureOperation` for painting a Figure on an Image. Using this class in favor of `IFigure.paint(...)`
  avoids visual artifacts and clipping that result from fractional scaling.
  

## GEF

## Zest

## General


# GEF Classic 3.27.0

## Draw2D

- Added new PrecisionPointList class. This class was created during the previous
  release and has now been finalized.
- **Deprecated ScaledGraphics**  
  *To be removed after 2028-03 release*   
  All scaling needs for Draw2d can be handled by SWT natively and there are several issues in the implementation of 
  ScaledGraphics. Therefore, use `SWTGraphics` instead.   
  
  As part of this deprecation also all methods and flags allowing to switch to between `SWTGraphics` and 
  `ScaledGraphics` are deprecated and the default behavior is changed to use `SWTGraphics`.
  The default behavior can be switched back to use `ScaledGraphics` by setting the system property 
  `draw2d.useScaledGraphicsByDefault` to `true`. Note that this is a temporary property that will
  at latest be removed together with the `ScaledGraphics` itself.
  
  **Action Required:** If your application depends on `ScaledGraphics` you need to actively switch it on for the following classes:
    - ScaleableFreeformLayeredPane
    - ScalableFreeformRootEditPart
    - ScalableLayeredPane
    - ScalableRootEditPart
    - ScalableLightweightSystem
- Added `Rectangle.getBounds()`
- Added `Graphics.drawImage(Image,int,int,int,int)` and `Graphics.drawImage(Image,Rectangle)` to draw scaled images and
  is a convenience function for `Graphics.drawImage(Image,int,int,int,int,int,int,int,int)` in case the whole image
  should be scaled. Using this method may also be faster than the other `drawImage` methods.
  Note: This method is able to properly scale SVG images when used with the latest SWT release.
- Implemented AbstractZoomManager.zoomTo(Rectangle): This allows to implement features 
  as zoom to selection or any given bounding box (e.g., Marquee selected box). 
  This feature was originally request in [Bug 172463](https://bugs.eclipse.org/bugs/show_bug.cgi?id=172463)   
- Implemented `SWTGraphics.getAbsoluteScale()`
  This feature was originally requested in [Bug 267462](https://bugs.eclipse.org/bugs/show_bug.cgi?id=267462)

## GEF

* Due to an oversight, the generic types of the following type had to be adapted:
  * <T> Map<~~IFigure~~T, EditPart> EditPartViewer.getVisualPartMap()`
  * EditPartViewer.findObjectAtExcluding(Point, Collection<~~IFigure~~?>)
  * EditPartViewer.findObjectAtExcluding(Point, Collection<~~IFigure~~?>, Conditional)

While this change is binarily-compatible, consumers might experience compilation issues if:

a) If the map returned by `getVisualPartMap()` is stored in a local variable.
b) If `findObjectAtExcluding` is overridden by subclasses.

Reason for this change is the `TreeViewer`, where the visual part of an `EditPart` is
realized as a `Widget` and not an `IFigure`. For the `findObjectAtExcluding` method
specifically, the `TreeViewer` is using `EditPart`'s as exclusion set.

* Added new `IToolTipHelperFactory` interface that is used as factory in the
  `DomainEventDispatcher` to create the `ToolTipHelper` instance. Clients may
  contribute their own implementation via an OSGi service.
  Alternatively, clients may inject a custom `ToolTipHelper` instance directly
  by overriding `createToolTipHelper()` in `SWTEventDispatcher`.
  Added `ImagePrintGraphicalViewerOperation` for painting the printable layer
  of a GraphicalViewer on an Image.

## Zest

## General


# GEF Classic 3.26.0

## Draw2D

## GEF

## Zest

## General

- Experimental: The native HighDPI scaling provided by SWT can be replaced with a Draw2D-based scaling may by setting
                the `*draw2d.enableAutoscale*` to `*true*`. Doing so avoids visual artifacts that result from
                fractional scaling. This property is only available on Windows and enabled by default.

# GEF Classic 3.25.0

## Draw2D

## GEF

 - Raised minimum requirement to Eclipse 2024-09

## Zest

# GEF Classic 3.24.0

## Draw2D

 - Following methods in PrintOperation have been deprecated for removal, with
   the drop-in replacements:
    - `PrinterGraphics getFreshPrinterGraphics()` &rarr; `Graphics getFreshGraphics()`
    - `setupGraphicsForPage(PrinterGraphics)` &rarr; `setupGraphicsForPage(Graphics)`
   
   Subclasses may replace the default PrinterGraphics by overriding the
   protected `createGraphics(SWTGraphics, Printer)` method.
   ```java
   PrintOperation op = new PrintFigureOperation(p, fig) {
      @Override
      protected Graphics createGraphics(SWTGraphics g, Printer p) {
         ...
      }
   };
   ```
 - `IFigure`'s can register themselves to mouse scroll events using the `MouseWheelListener`.

## GEF

 - When used with SWT 3.130.0 or newer, the `org.eclipse.swt.svg` bundle (or similar) is required.
 - FlyoutPaletteComposite: createFlyoutPreferences(Preferences) has been marked for removal.
   Please use createFlyoutPreferences(IPreferenceStore) instead.

## Zest

# GEF Classic 3.23.0

## Draw2D

## GEF
 - `DrawerEditPart` can be adapted to a `Clickable`
 - `ToolEntryEditPart` can be adapted to a `Clickable`
 - In addition to the previous release, it is now also possible to customize the background and foreground color of the palette entries.
 - The deprecated `org.eclipse.gef.editparts.ZoomListener` interface has been deleted.

## Zest
- The Zest Graph style have to be set via the `setGraphStyle()` method rather than the constructor. Reason being that otherwise, the same style is used to initialize the underlying `FigureCanvas`.

# GEF Classic 3.22.0

## Draw2D
 - The refresh rate of the [Thumbnail](https://github.com/eclipse-gef/gef-classic/blob/master/org.eclipse.draw2d/src/org/eclipse/draw2d/parts/Thumbnail.java) and [DeferredUpdateManager](https://github.com/eclipse-gef/gef-classic/blob/master/org.eclipse.draw2d/src/org/eclipse/draw2d/DeferredUpdateManager.java) classes can be configured via the `setRefreshRate(int)` method. Events are then updated only once every given number of milliseconds, to reduce the CPU load when processing large amounts of update requests.

## GEF
 - _Linux Only_ The overlay scrolling of the palette can be configured via the _PaletteViewerPreferences.PREFERENCE_SCROLLBARS_MODE_ preference. Supported values are _SWT.NONE_ and _SWT.SCROLLBAR_OVERLAY_.
 - The refresh rate of the [TargetingTool](https://github.com/eclipse-gef/gef-classic/blob/master/org.eclipse.gef/src/org/eclipse/gef/tools/TargetingTool.java) class can be configured via the `setRefreshRate(int)` method. Events are then updated only once every given number of milliseconds, to reduce the CPU load when processing large amounts of update requests.
 - The look of the palette viewer can be customized via the ColorProvider interface. Supported model elements and properties are:
   - PaletteEntry (hover, selection) 
   - PaletteTemplateEntry (selection)
 - Rulers can now be created with custom dots per unit settings. The `RulerProvider` interface has now a new unit constant `UNIT_CUSTOM`. When this is used the `RulerProvider` can provide via the new `getCustomRulerDPU()` an application specific dots per unit setting.

## Zest
 - Integration of Zest 2.0 development branch. See the [wiki](https://github.com/eclipse-gef/gef-classic/wiki/Zest#zest-2x) for more details. In case only default layout algorithms are used, the initial migration should be seamless. Otherwise the algorithms can be adapted to run in legacy mode by extending `AbstractLayoutAlgorithm.Zest1` or have to be re-implemented using the new API by extending `AbstractLayoutAlgorithm`. Note that this legacy mode will be removed in a future release. The following list contains the most significant, deprecated features:
   - `ContinuousLayoutAlgorithm` and `Stoppable`, with no replacement.
   - `ProgressListener` and `ProgressEvent`, with no replacement.
   - `LayoutConstraints`, `ConstrainAdapter`, with no replacement.
   - `BendPoint`, replaced by Draw2D `BendPoint` and `ConnectionRouter` API.
   - `Filter`, replaced by `LayoutFilter`

# GEF Classic 3.21.0

As part of this release, several of the icons have been converted from gif to png and updated to also contain a 200% zoom variant, in order to improve compatibility with high-DPI screens. See [here](https://github.com/eclipse-gef/gef-classic/milestone/6) for a full list of changes.

## Draw2d
 - Previously deprecated methods/fields in the Geometry component have been marked as "for removal".

## GEF
 - Removal of deprecated Stack View and Debug Console.
 - The PaletteAnimator may no longer be accessed using the edit-part registry. Use the dedicated getter and setter methods of the PaletteViewer instead.
 - The convenience method `getEditPartForModel(Object)` has been added to the EditPartViewer, substituting `getEditPartRegistry().get(Object)`.

# GEF Classic 3.20.0 

## Draw2d
 - Introduction of new base class `org.eclipse.draw2d.AbstractConstraintLayout` that provides a generic constraint map management for 
   layout implementations. 
   Currently used by `XYLayout`,  `DelegatingLayout`, and in GEF `RulerLayout`.   

## GEF
 - Clients can now configure the accessible steps of tools through methods `accGetStep()`, `accStepIncrement` and `accStepReset` 
   from `org.eclipse.gef.tools.AbstractTool`.

# GEF Classic 3.19.0 (Eclipse 2024-03)

## Draw2d
 - Removal of dependency to ICU. If required, downstream projects may contribute
   their own BreakIterator and Bidi implementations using the
   `BreakIteratorProvider` and `BidiProvider`.
 - The selection, stack and property `Actions` of the `GraphicalEditor` can only
   hold Strings and no longer support objects of type IAction.
 
# GEF Classic 3.15.0 (Eclipse 2022-12)

## General
 - Code clean-up and reduced deprecated code usage
 - Reduced dependencies to com.ibm.icu.text package

## Draw2d
 - Common ZoomManager code from GEF and ZEST was moved to Draw2d to reduce code duplication
 - Introduction of ZoomScrollPolicies allowing to configure how the ZoomManager will scroll after zooming
 - New MouseLocationZoomScrollPolicy which maintains the content under the mouse during zooming
 - Fixed thumbnailing for Mac OS
 - Fixed unwanted drawing artifacts that could occur during drag operations

## GEF
 - Clients can now provide their own marquee selection figure 
 - Fixed resizing from left or top: When reaching minimum size it moved the element
 
## Zest
 - Improved scroll performance on ZEST
 - Enable custom graph nodes and connections

# GEF Classic 3.14.0 (Eclipse 2022-06)

GEF-Legacy was revived as GEF Classic. This first reactivation release contains "only" the upgrade to Java 11.



# [GEF 4.0.0 (Neon)](https://projects.eclipse.org/projects/tools.gef/releases/4.0.0-neon)

Annual release providing minor revisions of the GEF-Legacy components Draw2d 3.x (3.11.0), GEF (MVC) 3.x (3.11.0), and Zest 1.x (1.7.0). As the new GEF4 components were graduated as production components in version 1.0.0 with this release, the GEF-Legacy components have been put into pure maintenance mode, i.e. annual service releases will be provided for critical fixes or in case patches are provided by the community.


# [GEF 3.10.1 (Mars.1)](https://projects.eclipse.org/projects/tools.gef/releases/3.10.1-mars.1)

## General

The GEF 3.10.1 (Mars SR1) release provides service revisions of the production components Draw2d 3.x (3.10.1), GEF (MVC) 3.x (3.10.1), and Zest 1.x (1.6.1).

# [GEF 3.10.0 (Mars)](https://projects.eclipse.org/projects/tools.gef/releases/3.10.0-mars)

## General

The GEF 3.10.0 (Mars) release provides minor releases for the Draw2d 3.x (3.10.0), GEF (MVC) 3.x (3.10.0), and Zest 1.x (1.6.0) components, as well as a first snapshot release (0.1.0).

## Draw2d 3.10.0

Only minor changes have been applied to the Draw2d 3.x production component, which is in maintenance mode.

### Tooltip Delay (3.10.0 M1)

TooltipHelper now allows clients to set the tooltip delay (see Bug [#323656](https://bugs.eclipse.org/bugs/show_bug.cgi?id=323656)).

## GEF (MVC) 3.10.0

Only minor changes have been applied to the GEF (MVC) 3.x production component, which is in maintenance mode.

### Redoing Commands (M2)

Added Command#canRedo(), which by default delegates to Command#canExecute() but can be overwritten to decide whether a command is redoable or not. The CommandStack now evaluates this when checking of the command on its top can be redone (CommandStack#canRedo()) (see Bug [#332351](https://bugs.eclipse.org/bugs/show_bug.cgi?id=332351)).

## Zest 1.6.0

Only minor changes have been applied to the Zest 1.x production component, which is in maintenance mode.

# [GEF 3.9.0 (Kepler)](https://projects.eclipse.org/projects/tools.gef/releases/3.9.0-kepler)

## Zest

### Zest 1.x Reference Documentation (M4)

Zest reference documentation is now provided in terms of a org.eclipse.zest.doc.isv plug-in, which contributes the API reference and an initial developer guide (an extract of the old Zest 1.x wiki page) to the GEF developer guide (formerly known as GEF and Draw2d Plug-in Developer Guide). See Bug [#394137](https://bugs.eclipse.org/bugs/show_bug.cgi?id=394137) for details.

# [GEF 3.8.0 (Juno)](https://projects.eclipse.org/projects/tools.gef/releases/3.8.0-9)

## General

### CBI-Compliant Infrastructure

The major concern of the 3.8 release has been to modernize the rather outdated release engineering infrastructure of GEF and make it suitable for a CBI scenario. That is, the GEF cvs repository has been migrated to Git (see Bug [#351232](https://bugs.eclipse.org/bugs/show_bug.cgi?id=351232) for details) and the CI build system has been migrated from the outdated common modeling build infrastructure to Tycho/Hudson (see Bug [#363394](https://bugs.eclipse.org/bugs/show_bug.cgi?id=363394) for details). As a result of this migration, the repository has been cleaned up (old projects were removed) and several build-related problems have been ruled out as well (e.g. missing javadocs). Furthermore, the update-sites have been re-created and the web contents (downloads page) has been updated accordingly.

### GEF 4 Provisional Component

The second major concern during the 3.8 release period was the initiation of a GEF4 provisional component. While up to the 3.8 release, work has been spent on creating a new double-precsision Geometry API (see Bug [#355997](https://bugs.eclipse.org/bugs/show_bug.cgi?id=355997) for details), plans are to port the remaining parts of the Draw2d and GEF (MVC) 3.8 code base to after the Juno release, as well as the up to now independently developed Zest2 code base (see Bug [#372365](https://bugs.eclipse.org/bugs/show_bug.cgi?id=372365) for details).

# [GEF 3.7.0 (Indigo)](https://projects.eclipse.org/projects/tools.gef/releases/3.7.0-indigo)

## General

### Improved Mac OS X compatibility (M3, M4, M5, M6)

Special focus has been spent on resolving Mac specific inconsistencies. While some issues (e.g. proper key bindings) could be resolved directly within Draw2d/GEF, most of the problems were caused by underlying SWT inconsistencies, which were (identified by the GEF team and) resolved by the SWT team. Most notably, XOR painting mode is now supported by SWT on Mac Cocoa, which was the root cause for several issues on this platform, e.g. the incorrect painting of feedback figures.

Even while this has not been enforced via plug-in dependencies, it is thus recommended to use GEF 3.7 in combination with SWT/Eclipse 3.7, because you will not profit from these fixes otherwise. See bugzilla for a complete list of all Mac-specific issues that are resolved in 3.7.

## Draw2d

### Refactoring of Geometry API (M4)

Geometry API was refactored to guarantee consistency between integer-precision and double-precision version of Point/PrecisionPoint, Dimension/PrecisionDimension, and Rectangle/PrecisionRectangle. Synchronization between the still exposed integer-precision fields (x, y, width, height) and the no-longer exposed double-precision fields (preciseX, preciseY, preciseWidth, preciseHeight) is performed automatically by precision classes now, so clients may use the precision versions transparently, being no longer forced to perform a manual update of the respective fields. See Bugs [#124904](https://bugs.eclipse.org/bugs/show_bug.cgi?id=124904), [#142628](https://bugs.eclipse.org/bugs/show_bug.cgi?id=142628), and [#271235](https://bugs.eclipse.org/bugs/show_bug.cgi?id=271235) for details.

### Refactoring of FlowLayout and ToolbarLayout (M5)

OrderedLayout was introduced as a new common superclass of FlowLayout and ToolbarLayout. As a consequence, FlowLayoutEditPolicy could be generalized and may now work with OrderedLayout, being no longer restricted to FlowLayout based figures alone. See Bug [#88884](https://bugs.eclipse.org/bugs/show_bug.cgi?id=88884) for details.

## GEF

### Refactoring of LayoutEditPolicy, ConstrainedLayoutEditPolicy, and XYLayoutEditPolicy (M4)

Layout edit policies have been refactored to remove duplicate code and allow better extensibility.

 - LayoutEditPolicy was enhanced by adding methods relevant for translations, used in all layout edit policies (removed duplicate code from subclasses):
   - Added getLayoutOrigin()(pulled up from ConstrainedLayoutEditPolicy)
   - Added translateFromAbsoluteToLayoutRelative(Translatable t) (synthesized from duplicated code spread throughout different layout edit policies)
   - Added translateFromLayoutRelativeToAbsolute(Translatable t) (synthesized from duplicated code spread throughout different layout edit policies)
 - ConstrainedLayoutEditPolicy was changed as follows:
   - Added createAddCommand(ChangeBoundsRequest request, EditPart child, Object constraint) as a replacement for createAddCommand(EditPart child, Object constraint), which was in turn deprecated (this is now handled similar as in case of change constraint commands).
   - Made createChangeConstraintCommand(EditPart child, Object constraint) concrete (empty body) and deprecated it to indicate that clients should instead createChangeConstraintCommand(ChangeBoundsRequest request, EditPart child, Object constraint)
   - Added getConstraintFor(Request request, GraphicalEditPart child, Rectangle rectangle), which subsumes the duplicate code fragments located in getConstraintFor(ChangeBoundsRequest request, GraphicalEditPart child) and getConstraintFor(CreateRequest request) before (both of these methods now delegate to the new method).
 - XYLayoutEditPolicy was changed as follows:
   - Replaced overwritten version of getConstraintFor(ChangeBoundsRequest request, GraphicalEditPart child) with an overwritten version of the newly introduced getConstraintFor(Request request, GraphicalEditPart child, Rectangle rect).

See Bug [#320852](https://bugs.eclipse.org/bugs/show_bug.cgi?id=320852) for details.

### Refactoring of Primary Drag Edit Policies (M4)

Primary drag edit policies were refactored to allow clients to easier provide custom handles and related select/drag/resize trackers.

 - NonResizableEditPolicy was changed by introducing hook methods to allow clients to customize the creation of handles and drag/select trackers used by them:
   - Added createDragHandle(List handles, int direction)
   - Added createMoveHandle(List handles, int direction)
   - Added createDragTracker(), which is used by createDragHandle(List handles, int direction) to construct the drag tracker for the created drag handle.
   - Added createSelectTracker(), which is used by createMoveHandle(List handles, int direction) to construct the select tracker for the created move handle.
 - ResizableEditPolicy was similarly changed by introducing the following methods:
   - Added createResizeHandle(List handles, int direction)
   - Added createResizeTracker(int), which is used by createResizeHandle(List handles, int direction) to create the resize tracker for the constructed resize handle.

The refactoring was performed in combination with the enhancement of ResizeTracker and CreationTool with support for constraints on resize and size-on-drop. See Bug [#67541](https://bugs.eclipse.org/bugs/show_bug.cgi?id=67541) for details.

### Enhancement of ResizeTracker and CreationTool (M4)

Extended ResizeTracker and CreationTool so that they now offer means to enforce certain constraints (by default, minimum and maximum size constraints) during resize as well as size-on-drop (dragging during creation). This was realized by adding methods to enforce size constraints:

 - ResizeTracker#enforceConstraintsForResize(ChangeBoundsRequest)
 - CreationTool#enforceConstraintsForSizeOnDropCreate(CreateRequest)

which are called whenever the source respectively target request is updated. By default, both ensure that minimum and maximum size constraints, which are inferred via respective hook methods:

 - ResizeTracker#getMaximumSizeFor(ChangeBoundsRequest)
 - ResizeTracker#getMinimumSizeFor(ChangeBoundsRequest)
 - CreationTool#getMaximumSizeFor(CreateRequest)
 - CreationTool#getMinimumSizeFor(CreateRequest)

Clients may overwrite the respective hook methods to infer maximum and minimum sizes for certain requests, or overwrite and adjust the enforcement of constraints as a whole (in case additional constraints have to be ensured). While the CreationTool could already be easily exchanged with a customized subclass by specifying a tool class upon construction of a CreationToolEntry, the ResizableEditPolicy was now enhanced to allow clients to specify a custom ResizeTracker as well, which will be used for all resize handles.

The logic example was enhanced to demonstrate how the new features can be used. See Bug [#67541](https://bugs.eclipse.org/bugs/show_bug.cgi?id=67541) for details.

### Enhancement of MarqueeSelectionTool (M4)

MarqueeSelectionTool was enhanced to now offer the following default marquee behaviors:

 - BEHAVIOR_CONNECTIONS_TOUCHED (supported since 3.1)
 - BEHAVIOR_CONNECTIONS_CONTAINED
 - BEHAVIOR_NODES_TOUCHED
 - BEHAVIOR_NODES_CONTAINED (supported since 3.1, default behavior)
 - BEHAVIOR_NODES_TOUCHED_AND_RELATED_CONNECTIONS
 - BEHAVIOR_NODES_CONTAINED_AND_RELATED_CONNECTIONS (supported since 3.1, formerly known as BEHAVIOR_NODES_AND_CONNECTIONS, which was in turn deprecated).

It was furthermore refactored to allow clients to customize marquee selection behavior via subclassing and overwriting one or more of the following methods:

 - performMarqueeSelect()
 - calculateMarqueeSelectedEditParts()
 - isMarqueeSelectable(EditPart)

The following methods are now also exposed (protected visibility) so clients can use access the current tool mode and the selection rectangle in their customization code:

 - getCurrentMarqueeSelectionRectangle()
 - getCurrentSelectionMode()

The logic example was enhanced to demonstrate all new marquee behaviors. See Bug [#67991](https://bugs.eclipse.org/bugs/show_bug.cgi?id=67991) for details.

### Enhancement of MarqueeToolEntry (M4)

MarqueeToolEntry has been enhanced to use different icons dependent on the marquee behavior of the tool.

 - MarqueeEntry Nodes.png BEHAVIOR_NODE_TOUCHED and BEHAVIOR_NODES_CONTAINED
 - MarqueeEntry Connections.png BEHAVIOR_CONNECTIONS_TOUCHED and BEHAVIOR_CONNECTIONS_CONTAINED
 - MarqueeEntry Nodes and Connections.png BEHAVIOR_NODES_TOUCHED_AND_RELATED_CONNECTIONS and BEHAVIOR_NODES_CONTAINED_AND_RELATED_CONNECTIONS

See Bug [#185960](https://bugs.eclipse.org/bugs/show_bug.cgi?id=185960) for details.

### Exposition of MatchSizeAction (M4)

Similar to MatchWidthAction and MatchHeightAction, a concrete MatchSizeAction MatchSizeAction.png was now made available.

The logic example was enhanced to demonstrate use of the new action. See Bug [#107916](https://bugs.eclipse.org/bugs/show_bug.cgi?id=107916) for details.

### Refactoring/Exposition of UndoablePropertySheetEntry/UndoablePropertySheetPage (M6)

UndoablePropertySheetEntry was refactored and opened for subclassing (see Bug [#91257](https://bugs.eclipse.org/bugs/show_bug.cgi?id=91257)). An UndoablePropertySheetPage was introduced, which uses the UndoablePropertySheetEntry as its root entry and additionally supports the undo/redo of changes in case the associated editor is currently inactive (because the property view is active) by delegating to the editor's undo and redo actions (see Bug [#287684](https://bugs.eclipse.org/bugs/show_bug.cgi?id=287684)). SetValueCommand and ResetValueCommand were refactored into a single SetPropertyValueCommand, which was exposed as well (see Bug [#130721](https://bugs.eclipse.org/bugs/show_bug.cgi?id=130721)).

# [GEF 3.6.0 (Helios)](https://projects.eclipse.org/projects/tools.gef/releases/3.6.0-10)

## Draw2d

### Puristic Scrollbar

Draw2d now provides a puristic scrollbar as alternative to the classic scrollbar.

<img src=".changelog/3.6/Scrollbars.png" />

<img src=".changelog/3.6/PuristicScrollbars.png" />

### Ghost Image Figure

Semi-transparent ghost image figures now be easily created for arbitrary Draw2d figures, e.g. to render feedback.

<img src=".changelog/3.6/GhostFigure.png" />

### Clipping Strategy

Draw2d figures can now be parameterized with a clipping strategy (IClippingStrategy) to establish custom clipping behavior for their children. If no clipping strategy is provided, the default clipping behavior prior to 3.6 is applied, i.e. child figures are clipped at their parent's client area.

As this default clipping behavior leads to quite poor results in case connections are drawn from nested viewports ...

<img src=".changelog/3.6/DefaultClippingStrategy.png" />

... a clipping strategy implementation (ViewportAwareConnectionLayerClippingStrategy) to deal with this is now available, being the default clipping strategy of the logic editor's ConnectionLayer.

<img src=".changelog/3.6/ViewportAwareConnectionLayerClippingStrategy.png" />

## GEF

### Scrollable Selection Feedback

GEF now offers a special SelectionEditPolicy to render the hidden contents of a viewport by means of semi-transparent ghost images for the nested children and related connections. That is, in case the ScrollableFeedbackSelectionPolicy is registered at a host edit part, the hidden contents can now be easily made visible by a primary selection of the host figure.

<img src="https://wiki.eclipse.org/images/8/8b/ScrollableSelectionFeedback.png" />

# [GEF 3.5.0 (Galileo)](https://projects.eclipse.org/projects/tools.gef/releases/3.5.0-9)

## Draw 2D

### LineBorder supports line style

LineBorder now provides getter and setter methods for line style, and a new constructor that allows specifying this new attribute. Paint method is also updated to take line style into account. If line style is not specified, the default value is used, which is solid line style.

### Support the new SWT Line Attribute and fractional line widths

<img src=".changelog/3.5/linestyle.png" />

### Graphics now implements getAdvanced()

<img src=".changelog/3.5/advanced.png" />

## Zest

### Curved Connections

Zest now supports curved connections between nodes. This can be set by calling setDepth(int) on a GraphConnection.

<img src=".changelog/3.5/curved.png" />

### Nested Content Provider

Zest now supports nested graphs through the use of a content provider. A snippet showing this is available here.

<img src=".changelog/3.5/nested.png" />

# [GEF 3.0.0](https://projects.eclipse.org/projects/tools.gef/releases/3.0.0)

## Rulers and Guides

GEF viewers can now display accessible rulers along their top and left edges. A ruler can display pixels, centimeters or inches. Guides can be created on the ruler by clicking on an empty spot on the ruler or via its context menu. Parts in the graphical editor can be dragged and attached to the guides. They can also be attached when resizing. Alternatively, snapping can be disabled by holding down the Alt key while dragging. Feedback is shown in the form of a red line when a part is being attached to a guide.

<img src=".changelog/3.0/rulers-guides.gif" />

Parts that are attached to a guide will then move with the guide.

<img src=".changelog/3.0/guide-drag.gif" />

A mechanism is available to show or hide rulers.

<img src=".changelog/3.0/rulers-menu.jpg" />

## Grid

GEF now provides a grid. Parts can be snapped to a grid during creation, moving or resizing. It is also possible to have connection bendpoints snap to it. (Note that snapping during creation and snapping of connection bendpoints, although possible, have not been implemented in the logic example.) Alternatively, snapping can be disabled by holding down the Alt key while dragging. Grid snapping and visibility are two distinct properties, and it is possible to enable one without the other. Like the rulers, the grid can be turned off, if so desired.

<img src=".changelog/3.0/grid.gif" />

## Snap to Geometry

The Snap to Geometry feature allows you to quickly align parts being dragged to other parts in the diagram. Edges of parts being resized can be snapped as well. A blue feedback line shows what the part is snapping to. In the screenshot below, the circuit being dragged is aligning to the vertical center of the topmost circuit, and the bottom of the other two circuits.

<img src=".changelog/3.0/geometry.gif" />

As with the other snapping features, it can be disabled by holding down Alt while dragging, or can be permanently turned off.

## Constrained Move and Resize

Holding down the Shift key while moving a part will restrict that part's movement to one of the primary eight directions (N, S, E, W and the intermediaries). Doing the same while resizing will cause a proportionate resize: the height to width ratio will be maintained.

## Centered Resize

Holding down the Ctrl key while resizing will cause a resize to happen in the opposite direction of the drag as well, such that the center of the part being resized will not change after the resize is done. 

<img src=".changelog/3.0/centered-resize.gif" />

## Cloning

Holding down the Ctrl key while dragging activates cloning. Instead of moving the parts being dragged, copies of those parts will be created at the new location.  During cloning, the cursor will also change to indicate creation.

## Palette View

GEF 3.0 introduces the Palette View. This allows users to customize the size and placement of the palette, and even close it when not needed. Moreover, that size and placement remains the same between multiple GEF-based editors.

## Fly-out Palette

For clients that require the palette to be always visible, and to provide further customizability to the end-user, the fly-out palette is also being introduced. The palette flies out over the top of the editor when the user hovers over it (or clicks on it), and auto-hides when not in use.

<img src=".changelog/3.0/flyout-hidden.gif" />

The user can also pin it open, if so desired.

<img src=".changelog/3.0/flyout-context-menu.gif" />

It can be resized, docked on either size of the editor, and is completely accessible. The fly-out is only visible when the palette view is not. It automatically comes up when the palette view is closed (or when the user switches to a perspective in which the view is not open), and disappears when the palette view is opened. The palette state (selection, drawer expansion, etc.) is maintained when switching from the view to the fly-out and vice-versa.

## Palette Stacks

It is now possible to create stacks of entries on the palette. The active entry in the stack is the one visible on the top. A drop-down menu allows changing the active entry. When the palette is in any layout other than list, the drop-down can only be accessed via Alt+Down.

<img src=".changelog/3.0/palette-stack.gif" />

## Shortest Path Connection Routing

An automatic connection routing technique, that employs the shortest path algorithm to find paths around obstacles, is now available in GEF.

<img src=".changelog/3.0/shortestPaths.gif" />

This feature can be activated in the logic example by deselecting everything in the diagram and then changing the connection router via the property sheet.

<img src=".changelog/3.0/propertySheet.gif" />

## Panning

With the PanningSelectionTool, it is possible to pan by moving the mouse while holding down spacebar and mouse button 1 (left mouse button). This is demonstrated in the logic example, which uses the PanningSelectionTool as the default tool, instead of the SelectionTool.

## Match Size of Figures

New actions are available that can, with more than one part selected, resize all selected parts to have the same height or width as that of the primary selection (the part that was last selected).

<img src=".changelog/3.0/matchSize.jpg" />
