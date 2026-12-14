# Bounds versus input cases

These are different axes, not competing algorithms. First choose the cost function, then say how its growth is bounded.

## Shared purpose

Both make a performance claim precise. A case identifies which inputs of size n contribute to the function. A bound relates that function to a simpler growth rate after a fixed threshold.

## Fundamental difference

For a first-match linear scan, the best nonempty input needs one equality test. The worst input needs n. A uniformly selected successful first-match position has mean (n+1)/2. These are three different functions.

Each function can have an O, Omega or Theta description. The best-case function is Theta(1), and therefore also O(1) and Omega(1). The worst-case function is Theta(n), and therefore also O(n) and Omega(n). The notation does not choose the case.

## Preconditions and model

Say what n measures and which operations are counted. The successful-average formula needs a probability distribution. A loose upper bound such as O(n²) is true for the linear worst case but less informative than Theta(n).

## Worked choice

If the question asks whether every query meets a hard budget, inspect the worst-case function. If it asks about an expected workload, state the workload distribution. If it asks whether the bound is tight, establish matching inequalities on that same function.

Do not join a best-case Omega(1) statement with a worst-case O(n) statement and announce a tight bound. Those inequalities concern different functions.

## Strengths and limitations

Worst-case analysis provides a guarantee but may describe uncommon inputs. Average-case analysis can describe a known distribution but changes when that distribution changes. Tight notation provides precision within either case but says nothing about actual nanoseconds.

## Problem examples and decision

[Contains Duplicate](../problem-sets/contains-duplicate.md) exposes early exit and an all-distinct full scan. [Binary Search](../problem-sets/binary-search.md) has a constant immediate-match case and logarithmic worst-case query work under a sorted contract. The same axes apply to both.

[First-match source](../02-time-and-space-complexity/src/main/java/atlas/complexity/BoundPatterns.java) includes a comparison count. Its tests derive the uniform-success mean from all target positions rather than assuming it from one trace.

[Upper bounds](../patterns/upper-bound-analysis.md) | [Lower bounds](../patterns/lower-bound-analysis.md) | [Input cases](../patterns/input-case-analysis.md) | [Repository root](../README.md)
