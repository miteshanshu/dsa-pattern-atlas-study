# Check if Array Is Sorted and Rotated

[Official problem 1752](https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/description/) is Easy. Decide whether the current array could come from a nondecreasing array after some rotation, including zero. Duplicate values are allowed. The actual Java entry is boolean check(int[] nums).

This question does not ask me to construct a rotation or mutate the input. I need to recognize whether one legal cut of the circular order produces a nondecreasing line. Sorting the input itself would destroy exactly the order I must judge.

## Verified examples and bounds

[3,4,5,1,2] gives true because starting at one gives [1,2,3,4,5]. [2,1,3,4] gives false. [1,2,3] gives true with zero rotation. Official length is one through 100 and each value is one through 100. The visible number is 1752; the current verified internal identifier is 1878.

The official note defines B[i]=A[(i+x) modulo length], a positive left source lookup. Official 189 requests a positive right distance. There is no contradiction between their different conventions. This question quantifies over some rotation, so trying all cuts gives the same set in either direction. That does not justify ignoring direction in a requested output problem.

The course methods accept any nonempty int array and remain read-only. Null throws NullPointerException and empty throws IllegalArgumentException. Negative/full-width payloads are an explicit extension beyond the official positive bound. Comparisons do not subtract values, avoiding arithmetic overflow at the int endpoints.

## Hints, from broad to specific

1. Try every position as the beginning of a circular read. Does one complete reading stay nondecreasing?
2. A failed reading must cross an edge where the current value is strictly greater than the next.
3. One cut can remove one circular edge from the linear reading. How many strict circular drops can it hide?
4. Include the last-to-first edge, use strict greater-than rather than greater-than-or-equal, and accept at most one drop.

## Baseline: test every possible cut

byEveryCut starts a circular reading at each position in turn. It compares n-1 successive edges, wrapping from the last index to zero when needed. Equal neighbors are legal. A reading fails at its first strict drop. If a complete reading succeeds, return true; if every starting position fails, return false.

Each possible rotated order has exactly one of these starts. A successful reading therefore constructs a witness. Conversely, if some sorted rotation exists, its first position appears in the outer loop and all its adjacent comparisons pass. This proves both directions without assuming that a particular minimum occurrence must be the right cut.

For [3,4,5,1,2], starts at three and four fail when they reach five-to-one. Starting at five fails immediately. Starting at one reads one,two,three,four,five and succeeds. The original array is never rearranged.

The outer loop tries at most n starts and each reads at most n-1 edges, giving quadratic worst-case time and constant scalar workspace. Best-case successful first reading still checks the line's n-1 edges, so best-case work is linear for growing n. Repeated equal or increasing runs can make many failed cuts do overlapping work. The optimized approach summarizes exactly that repeated failure information.

## Optimized state: strict drops around the ring

A circular edge is a strict drop when values[i] is greater than the next value, including the edge from the final slot to the first. check counts these drops and returns false at the second. Otherwise it finishes and returns true. Equality is not a violation of nondecreasing order.

![Diagram: check if array is sorted and rotated](diagrams/check-if-array-is-sorted-and-rotated.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 3,4,5,1,2<br/>Inspect the whole ring"] --> B["3 to 4: no drop<br/>4 to 5: no drop<br/>5 to 1: first strict drop"]
 B --> C["1 to 2: no drop<br/>2 to 3 wraps: no drop<br/>One cut before 1 gives 1,2,3,4,5"]
 C --> D["Return true without any writes"]
 D -. "Different input" .-> E["2,1,3,4 has drops 2 to 1 and 4 to 2<br/>Ignoring the wrap would miss the second<br/>Return false"]
 style E fill:#fbeae7,stroke:#b64035
```

</details>

[Editable source](diagrams/check-if-array-is-sorted-and-rotated.mmd).


For [3,4,5,1,2], the only strict drop is five-to-one. Cut immediately after it, before one. Every other edge is nondecreasing, so that linear reading is sorted. For [2,1,3,4], two-to-one is an internal drop and four-to-two is a wrap drop. One cut cannot remove both, so no sorted rotation exists.

![Diagram: sorted rotation equality and cuts](diagrams/sorted-rotation-equality-and-cuts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 2,1,2,2<br/>Only 2 to 1 is a strict drop"] --> B["Equal 2 to 2 edges are not drops<br/>Cut before 1 gives 1,2,2,2"]
 B --> C["All equal 7,7,7 has zero drops<br/>It is already nondecreasing<br/>Zero rotations are allowed"]
 C --> D["Increasing 1,2,3 has one wrap drop<br/>That is also valid<br/>The test is at most one, not exactly zero"]
```

</details>

[Editable source](diagrams/sorted-rotation-equality-and-cuts.mmd).


For [2,1,2,2], only the first edge drops. Equal two-to-two edges are harmless. For [7,7,7], the count is zero and the already-equal array is valid. For [1,2,3], the wrap three-to-one is one drop, also valid. Requiring exactly one would wrongly reject all-equal input; requiring zero would wrongly reject ordinary increasing input.

## Why at most one is necessary and sufficient

Any linear reading of a ring omits exactly one circular edge, the edge crossing its cut. If it is nondecreasing, none of its included edges can be a strict drop. Thus the ring can contain at most one strict drop. Two distinct drops cannot both be omitted by one cut.

For sufficiency, if there is one strict drop, choose the first position after that edge. Every included edge is then nondecreasing. If there are no strict drops, walking around the entire ring gives a chain of nondecreasing comparisons returning to the initial value. All values must be equal, so any cut works. This includes a singleton whose self-edge is equal.

The code's `&&` short-circuits: drops increments only when the strict comparison is true. It returns as soon as the counter becomes two. The increasing index processes each edge at most once and the finite loop terminates. The counter never grows with a huge input because the second drop ends the method.

## Complete original Java

```java
package atlas.arrays;

import java.util.Objects;

/** Recognizes a rotated nondecreasing order without rearranging or sorting the input. */
public final class SortedRotationPractice {
  private SortedRotationPractice() {}

  public static boolean byEveryCut(int[] values) {
    requireNonempty(values);
    for (int start = 0; start < values.length; start++) {
      int previous = start;
      boolean sorted = true;
      for (int used = 1; used < values.length; used++) {
        int next = previous + 1 == values.length ? 0 : previous + 1;
        if (values[previous] > values[next]) {
          sorted = false;
          break;
        }
        previous = next;
      }
      if (sorted) return true;
    }
    return false;
  }

  public static boolean check(int[] values) {
    requireNonempty(values);
    int drops = 0;
    for (int i = 0; i < values.length; i++) {
      int next = i + 1 == values.length ? 0 : i + 1;
      if (values[i] > values[next] && ++drops > 1) return false;
    }
    return true;
  }

  private static void requireNonempty(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("nonempty input required");
  }
}
```

[Compiled source](../04-arrays/src/main/java/atlas/arrays/SortedRotationPractice.java) | [Independent tests](../04-arrays/src/test/java/atlas/arrays/SortedRotationPracticeTest.java). The chapter's RotationPatternsDemo prints actual recognition results without changing the supplied arrays. Run the Arrays module tests from the repository root.

For the judge, remove the package, rename the utility class to Solution and remove its private constructor. Expose one ordinary public boolean check(int[]) entry. When exposing byEveryCut, rename/remove the existing static check first so signatures do not collide. Keep the nonempty helper. Both actual ordinary-instance adaptations compiled and passed all three official examples, six checks. These are local executions, not online accepted submissions.

## Costs, edges and independent checks

The scan has linear worst-case time and constant auxiliary space. It can reject after two early drops, giving constant best-case work for suitable inputs. Valid rotations require the full ring scan. There is no hidden full-payload validation pass because every int value is legal in the course contract; null/empty checks are constant work. All index increments stay at most n, and comparison uses no payload subtraction.

The all-cuts baseline has quadratic worst-case and linear best-case work with constant space. Neither approach allocates a sorted copy in production. A sorted copy appears only in the independent test oracle: it enumerates List rotations of independently sorted payloads and checks for an exact match with the unchanged original.

The tests check every one of 97655 five-payload arrays through length seven and 3000 seeded full-int arrays. Deliberate fixtures include duplicates at the cut, all-equal values, zero rotation, both int endpoints, two-element descending order versus three-element descending order, the missing-wrap counterexample, official maximum dimensions, large 200000-position linear cases, null/empty rejection and no-write behavior.

## Mistakes, recognition and revision

Do not ignore the wrap edge, count equality as a drop, insist on a positive rotation, assume values are distinct or sort the original before deciding. Selecting the first occurrence of a minimum without proving the resulting entire read can fail with duplicates. A circular sortedness question is not a maximum/minimum query or a request to apply in-place cycles.

Why can one cut hide at most one bad edge? A line omits only its boundary edge from the ring. Why are two values always rotatable into nondecreasing order? At most one of the two opposite strict comparisons can hold. Why do all-equal values pass? They have no strict drops and zero rotation is allowed. Why is a copy-based oracle useful? It validates the original cyclic order without repeating the production drop-count proof.

[Rotate Array](rotate-array.md) constructs a particular caller-visible result. [The source rotation note](../04-arrays/notes/06-array-rotation.md) and [comparison](../comparisons/rotation-mapping-vs-reversal-vs-cycles.md) distinguish that contract from recognition. Source ledger | [Arrays](../04-arrays/README.md) | [Root](../README.md)
