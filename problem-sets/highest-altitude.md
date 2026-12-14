# Find the Highest Altitude: ordered changes with a running maximum

[Find the Highest Altitude](https://leetcode.com/problems/find-the-highest-altitude/), LeetCode 1732, Easy. Official statement and metadata verified on 22 November 2026.

## Recognition

Each array entry is a change, not an absolute altitude. The current state comes from applying the changes in order. The answer includes the initial point before any change.

## Increasing hints

1. Start current altitude at zero.
2. Add the next gain to reach the next point.
3. Update the maximum after each change, while retaining zero as a candidate.

## Original solution

For gains `[-5,1,5,0,-7]`, altitudes are initially 0, then -5, -4, 1, 1 and -6. The maximum is 1. Current altitude and highest altitude are different state fields. Keeping only the current value loses an earlier peak.

The prefix invariant says current is the altitude after the processed changes and best is the maximum among all points reached so far, including the initial point. Adding the next gain reaches the next point. Taking max preserves the second part of the invariant.

## Connection to event processing

Array order already supplies event order, so there is no need to sort. The gaps between points have no additional state changes in this model. This is a minimal ordered-delta example. A timestamped balance system needs an explicit timestamp and tie rule before using the same transition idea.

## Implementation and complexity

Use `AtlasPractice.highestAltitude` in [the compiled source](../01-programming-fundamentals/src/main/java/atlas/basics/AtlasPractice.java). It uses checked addition. The original small gains fit int. Empty input is allowed by the utility and returns zero; null is rejected.

Each of n changes is visited once, so time is O(n). Current and best use O(1) auxiliary space. Building a complete prefix array is a valid O(n)-space baseline but is unnecessary when only the maximum is needed.

## Checks and common mistakes

Tests cover a positive peak, an entirely negative trip, empty input and overflow. Starting best from the first gain rather than zero incorrectly loses the initial point. Sorting gains changes intermediate altitudes and answers a different problem, even though the final total remains the same.

[Event processing](../patterns/event-processing.md) | [State simulation](../patterns/state-simulation.md) | [Root](../README.md)
