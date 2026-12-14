# Intervals: a start, an end, and what the pair decides

[Repository root](../README.md) | Source inventory

## What this topic covers

An interval is two numbers with everything between them included. Almost every question about intervals is a comparison of two of those numbers, and almost every wrong answer comes from one of two places: the boundary, where two intervals meet at a single point, or the convention, where a program treats the end as included and another treats it as excluded.

This chapter follows the source's eighteen rows in order. It starts with the representation itself, because every later row is a different question asked of the same pair: how much a collection covers, whether two meet, which pieces the union has, how many overlap at one point, and which of them a schedule can keep. It ends with the rows where the representation is not enough and a table, a heap or a segment tree takes over.

The first row states the representation and the comparisons that come with it. An interval is a start and an end; two intervals share a point when the later start is not past the earlier end; the shared length is the earlier end minus the later start, floored at zero; one interval contains another when both of its numbers are inside. A whole collection is read by sorting the starts and the ends apart and pairing them by position, which gives the size of the union without building it. The lesson is three intervals, 1 to 3, 2 to 6 and 8 to 10, whose union covers nine points and leaves one free day out of ten. The practice is 3169, which counts the days a set of meetings leaves free, and 2446, which decides whether two events on the same day conflict; both are free, both are new to the atlas, and 252 Meeting Rooms turned out to be subscription-only. Start-End Pairing is new to the atlas, so the row writes patterns/start-end-pairing.md with a compiled template. No source rows remain unfinished.

## Why it matters and where it appears

Intervals are the shape of anything scheduled: meetings, tasks, bookings, windows of availability. The interview questions built on them ask for a count, a merge, a conflict or a maximum, and every one of those is a comparison of starts and ends. Getting the representation and the boundary right is what makes the rest of the chapter possible.

## Prerequisites

- Sorting with a comparator, which every row of this chapter uses.
- The idea of a pair as a value, which is the representation itself.
- The closed and half-open conventions, and the knowledge that a program must pick one.

## Fundamental concepts and terminology

- A closed interval includes both ends, so 1 to 3 and 3 to 5 share the point 3.
- A half-open interval includes the start and excludes the end, so the same two are separate.
- Overlap means at least one shared point; containment means every point of one is in the other.
- The union of a collection is the set of points any interval covers; the pieces are its maximal runs.
- A sweep is a walk over sorted endpoints that keeps a count of what is currently open.

## Complete source-order subtopic index

1. [Interval Representation](notes/01-interval-representation.md). Locally reviewed teaching and code. Mapped technique: [Pairing a start with an end](../patterns/start-end-pairing.md).
2. [Sort Intervals](notes/02-sort-intervals.md). Locally reviewed teaching and code. Mapped technique: [Interval sorting](../patterns/interval-sorting.md).
3. [Merge Overlapping Intervals](notes/03-merge-overlapping-intervals.md). Locally reviewed teaching and code. Mapped technique: [Sorting with a greedy merge](../patterns/sorting-greedy-merge.md).
4. [Insert Interval](notes/04-insert-interval.md). Locally reviewed teaching and code. Mapped technique: [Sorting with a greedy merge](../patterns/sorting-greedy-merge.md).
5. [Remove Overlapping Intervals](notes/05-remove-overlapping-intervals.md). Locally reviewed teaching and code. Mapped technique: [Sort by ending time](../patterns/sort-by-ending-time.md).
6. [Meeting Rooms I](notes/06-meeting-rooms-i.md). Locally reviewed teaching and code. Mapped technique: [Sorted overlap detection](../patterns/sorted-overlap-detection.md).
7. [Meeting Rooms II](notes/07-meeting-rooms-ii.md). Locally reviewed teaching and code. Mapped techniques: [Min heap with interval sorting](../patterns/min-heap-interval-sorting.md) and [Endpoint sweep counting](../patterns/endpoint-sweep-counting.md).
8. [Minimum Platforms](notes/08-minimum-platforms.md). Locally reviewed teaching and code. Mapped technique: [Endpoint sweep counting](../patterns/endpoint-sweep-counting.md) for both the event list and the pointer walk.
9. [Interval Intersection](notes/09-interval-intersection.md). Locally reviewed teaching and code. Mapped technique: [Two pointers for ordered streams](../patterns/two-pointer-ordered-merge.md).
10. [Interval Union Length](notes/10-interval-union-length.md). Locally reviewed teaching and code. Mapped technique: [Sorting with a greedy merge](../patterns/sorting-greedy-merge.md); the length by pairing is taught in [Pairing a start with an end](../patterns/start-end-pairing.md).
11. [Maximum Concurrent Events](notes/11-maximum-concurrent-events.md). Locally reviewed teaching and code. Mapped technique: [Endpoint sweep counting](../patterns/endpoint-sweep-counting.md).
12. [Employee Free Time](notes/12-employee-free-time.md). Locally reviewed teaching and code. Mapped techniques: [K-way merge with source cursors](../07-sorting-algorithms/patterns/k-way-merge-cursors.md) and [Sorting with a greedy merge](../patterns/sorting-greedy-merge.md).
13. [Weighted Interval Scheduling](notes/13-weighted-interval-scheduling.md). Locally reviewed teaching and code. Mapped technique: [Weighted interval scheduling](../patterns/weighted-interval-scheduling.md).
14. [Maximum Number of Events](notes/14-maximum-number-of-events.md). Locally reviewed teaching and code. Mapped technique: [Min heap with interval sorting](../patterns/min-heap-interval-sorting.md).
15. [Range Updates](notes/15-range-updates.md). Locally reviewed teaching and code. Mapped technique: [Range update with a final prefix](../patterns/range-update-final-prefix.md).
16. [Calendar Booking Problems](notes/16-calendar-booking-problems.md). Locally reviewed teaching and code. Mapped techniques: [Ordered Map](../patterns/ordered-map-booking.md) for one request, [Endpoint sweep counting](../patterns/endpoint-sweep-counting.md) for the count, and [Segment Tree](../patterns/segment-tree.md) for the same count as the calendar changes.
17. [Interval Coverage](notes/17-interval-coverage.md). Locally reviewed teaching and code. Mapped techniques: [Greedy Range Expansion](../patterns/greedy-range-expansion.md) for the rounds of steps and the covered stretch over ranges.
18. [Interval Stabbing](notes/18-interval-stabbing.md). Locally reviewed teaching and code. Mapped technique: [Interval stabbing with a greedy shot](../patterns/interval-stabbing.md); the selection reading of the same end-sorted scan is [Sort by ending time](../patterns/sort-by-ending-time.md).

## Important algorithms and recognition

- Two intervals meet exactly when the later start is not past the earlier end.
- A union's size comes from sorting starts and ends apart and pairing them by position.
- A union's pieces come from sorting the intervals by start and extending the last piece.
- A count of overlaps at a point comes from a sweep over the endpoints.
- A selection problem over intervals usually sorts by end and takes what does not conflict.
- A set of sorted schedules merges with one heap over their fronts, and the gaps between the merged intervals are the stretches every schedule is free over.
- A weighted choice over intervals sorts by end, finds the last interval that fits with a binary search, and takes or skips each interval in one pass.
- One event a day is a min heap of end days, pushed as events start, dropped when they end, with the earliest end attended first.
- Many range updates batch into two marks each, and one prefix walk over the marks recovers every value.
- A booking request is decided by the floor and ceiling entries of an ordered map keyed by start, and the busiest moment by a sweep or a range-add tree.
- Steps and ranges both grow a covered stretch one round at a time, and the fewest rounds is the answer.
- The fewest points that stab every interval come from sorting by end, placing a point at the end of the first interval still uncovered and dropping everything that point stabs, and the same scan read as a count of kept intervals answers the same number.

## Related patterns and comparisons

- [Interval sorting](../patterns/interval-sorting.md) is the ordering every later row depends on.
- [Endpoint sweep counting](../patterns/endpoint-sweep-counting.md) counts what is open at a point.
- [Interval stabbing](../patterns/interval-stabbing.md) picks the fewest points that hit every interval.
- [Sorted overlap detection](../patterns/sorted-overlap-detection.md) is the test for whether any two intervals share a point.
- [Min heap with interval sorting](../patterns/min-heap-interval-sorting.md) keeps the ends of the intervals still running.

## Available Java implementations and tests

- `atlas.intervals.IntervalPairs` with the overlap, containment and shared-length comparisons, the union by pairing and the marking check, `atlas.intervals.Q3169` and `atlas.intervals.Q2446`, and `atlas.intervals.IntervalsDemo`.
- `atlas.intervals.IntervalOrder` with the start and end orderings, the fitting count, the touching-pair count and the subset search, `atlas.intervals.Q2580` and `atlas.intervals.Q2274`, and `atlas.intervals.IntervalOrderDemo`.
- `atlas.intervals.IntervalMerge` with the one-scan merge, the repair reading, the covered count, the depth and the insert, `atlas.intervals.Q729` and `atlas.intervals.Q731`, and `atlas.intervals.IntervalMergeDemo`.
- `atlas.intervals.IntervalInsert` with the three-stretch insert, the append-and-merge reading, the pieces count and the run reading, `atlas.intervals.Q436` and `atlas.intervals.Q228`, and `atlas.intervals.IntervalInsertDemo`.
- `atlas.intervals.IntervalRemove` with the keep-by-earliest-end count, the subset search and the weighted readings with and without a budget, `atlas.intervals.Q2008` and `atlas.intervals.Q1751`, and `atlas.intervals.IntervalRemoveDemo`.
- `atlas.intervals.OverlapDetection` with the sorted overlap test, the pair count, the boundary sweep and the slot totals, `atlas.intervals.Q1854` and `atlas.intervals.Q1109`, and `atlas.intervals.OverlapDetectionDemo`.
- `atlas.intervals.RoomScheduling` with the heap reading, the two-pointer sweep, the boundary events, the closed reading and the busiest moment, `atlas.intervals.Q373` and `atlas.intervals.Q502`, and `atlas.intervals.RoomSchedulingDemo`.
- `atlas.intervals.PlatformEvents` with the event list, the arrival-first variant, the pointer walk, the closed reading and the busiest instant, `atlas.intervals.Q88` and `atlas.intervals.Q977`, and `atlas.intervals.PlatformEventsDemo`.
- `atlas.intervals.IntervalIntersection` with the two-list walk, the count, the shared length, the half-open reading and the first shared stretch, `atlas.intervals.Q15` and `atlas.intervals.Q392`, and `atlas.intervals.IntervalIntersectionDemo`.
- `atlas.intervals.IntervalUnion` with the merge into pieces, the covered length, the length by pairing, the piece count and the gaps, `atlas.intervals.Q2570` and `atlas.intervals.Q26`, and `atlas.intervals.IntervalUnionDemo`.
- `atlas.intervals.ConcurrentEvents` with the boundary sweep, the busiest moment, the count at a moment, the first moment a target is reached and the count profile, `atlas.intervals.Q121` and `atlas.intervals.Q53`, and `atlas.intervals.ConcurrentEventsDemo`.
- `atlas.intervals.EmployeeFreeTime` with the k-way merge of the schedules, the merge of one schedule against itself, the gaps every schedule shares, their total length and the schedules busy at a moment, `atlas.intervals.Q23` and `atlas.intervals.Q352`, and `atlas.intervals.EmployeeFreeTimeDemo`.
- `atlas.intervals.WeightedIntervalScheduling` with the sort by end, the binary search for the last compatible interval, the best weighted total and the count of non-overlapping intervals, `atlas.intervals.Q354` and `atlas.intervals.Q33`, and `atlas.intervals.WeightedIntervalSchedulingDemo`.
- `atlas.intervals.MaximumEvents` with the sort by start, the day-by-day greedy over a heap of end days, the days attended and the same pass with a capacity per day, `atlas.intervals.Q215` and `atlas.intervals.Q1046`, and `atlas.intervals.MaximumEventsDemo`.
- `atlas.intervals.RangeUpdates` with the batched updates, the coverage counts, the largest coverage and the first position reaching a target, `atlas.intervals.Q1674` and `atlas.intervals.Q995`, and `atlas.intervals.RangeUpdatesDemo`.
- `atlas.intervals.BookingCalendar` with the neighbour test, the sweep count and the same count read from a tree, `atlas.intervals.RangeAddMaxTree`, `atlas.intervals.Q1893` and `atlas.intervals.Q315`, and `atlas.intervals.BookingCalendarDemo`.
- `atlas.intervals.CoverageJump` with the round walk, the round ends, the furthest reach, the covered stretch over ranges and the union length, `atlas.intervals.Q763` and `atlas.intervals.Q1306`, and `atlas.intervals.CoverageJumpDemo`.
- `atlas.intervals.StabbingPoints` with the fewest points, the points themselves, the count of non-overlapping intervals and the check that a set of points stabs every interval, `atlas.intervals.Q495` and `atlas.intervals.Q3111`, and `atlas.intervals.StabbingPointsDemo`.
- Tests: `IntervalPairsTest` and `IntervalPairsPracticeTest`, twenty three methods, `IntervalOrderTest` and `IntervalOrderPracticeTest`, twenty three more, `IntervalMergeTest` and `IntervalMergePracticeTest`, twenty four more, `IntervalInsertTest` and `IntervalInsertPracticeTest`, twenty five more, `IntervalRemoveTest` and `IntervalRemovePracticeTest`, twenty four more, `OverlapDetectionTest` and `OverlapDetectionPracticeTest`, twenty four more, and `RoomSchedulingTest` and `RoomSchedulingPracticeTest`, twenty four more, and `PlatformEventsTest` and `PlatformEventsPracticeTest`, twenty four more, and `IntervalIntersectionTest` and `IntervalIntersectionPracticeTest`, twenty four more, and `IntervalUnionTest` and `IntervalUnionPracticeTest`, twenty four more, and `ConcurrentEventsTest` and `ConcurrentEventsPracticeTest`, twenty four more., and `EmployeeFreeTimeTest` and `EmployeeFreeTimePracticeTest`, twelve more., and `WeightedIntervalSchedulingTest` and `WeightedIntervalSchedulingPracticeTest`, eleven more., and `MaximumEventsTest` and `MaximumEventsPracticeTest`, nine more., and `RangeUpdatesTest` and `RangeUpdatesPracticeTest`, nine more., and `BookingCalendarTest` and `BookingCalendarPracticeTest`, nine more., and `CoverageJumpTest` and `CoverageJumpPracticeTest`, eleven more., and `StabbingPointsTest` and `StabbingPointsPracticeTest`, eleven more.

## Available diagrams

- [Meeting Rooms I](diagrams/06-meeting-rooms-i.png), [why the neighbour is enough](diagrams/ovl-sorted.png), [the sweep](diagrams/ovl-sweep.png), [the three readings](diagrams/ovl-forms.png), [the sixth ledger](diagrams/ovl-ledger.png), [the sixth practice route](diagrams/ovl-practice.png), [the population solution](diagrams/ovl-solution-1854.png), [the bookings solution](diagrams/ovl-solution-1109.png).
- [Remove Overlapping Intervals](diagrams/05-remove-overlapping-intervals.png), [why the earliest end wins](diagrams/rmv-by-end.png), [the weighted reading](diagrams/rmv-weighted.png), [the four readings](diagrams/rmv-forms.png), [the fifth ledger](diagrams/rmv-ledger.png), [the fifth practice route](diagrams/rmv-practice.png), [the taxi solution](diagrams/rmv-solution-2008.png), [the events solution](diagrams/rmv-solution-1751.png).
- [Insert Interval](diagrams/04-insert-interval.png), [the ordered walk](diagrams/ins-walk.png), [the run reading](diagrams/ins-runs.png), [the three readings](diagrams/ins-forms.png), [the fourth ledger](diagrams/ins-ledger.png), [the fourth practice route](diagrams/ins-practice.png), [the right interval solution](diagrams/ins-solution-436.png), [the summary ranges solution](diagrams/ins-solution-228.png).
- [Merge Overlapping Intervals](diagrams/03-merge-overlapping-intervals.png), [why one pass is enough](diagrams/mrg-scan.png), [the insert](diagrams/mrg-insert.png), [the three readings](diagrams/mrg-forms.png), [the third ledger](diagrams/mrg-ledger.png), [the third practice route](diagrams/mrg-practice.png), [the calendar solution](diagrams/mrg-solution-729.png), [the double-booking solution](diagrams/mrg-solution-731.png).
- [Sort Intervals](diagrams/02-sort-intervals.png), [why the earliest end leaves the most room](diagrams/srt-by-end.png), [why the later start answers coverage](diagrams/srt-by-start.png), [the two keys](diagrams/srt-forms.png), [the second ledger](diagrams/srt-ledger.png), [the second practice route](diagrams/srt-practice.png), [the grouping solution](diagrams/srt-solution-2580.png), [the floors solution](diagrams/srt-solution-2274.png).
- [Interval Representation](diagrams/01-interval-representation.png), [the overlap rules](diagrams/sep-overlap.png), [the union size by pairing](diagrams/sep-union.png), [the readings](diagrams/sep-forms.png), [the first ledger](diagrams/sep-ledger.png), [the first practice route](diagrams/sep-practice.png), [the free-day solution](diagrams/sep-solution-3169.png), [the conflict solution](diagrams/sep-solution-2446.png).
