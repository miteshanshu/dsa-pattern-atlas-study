# Rotate Array

[Official problem 189](https://leetcode.com/problems/rotate-array/description/) is Medium. Rotate the supplied integer array to the right by a nonnegative number of steps. The actual Java entry is void rotate(int[] nums,int k). The required result lives in the original array, not only in a locally rebound reference.

I start with the destination contract: original index i belongs at (i+s) modulo n, where s is the requested distance normalized by n. For [1,2,3,4,5,6,7] and three right steps, the answer is [5,6,7,1,2,3,4]. Reversing the original once would give a different order.

## Verified official examples and bounds

The second official example is [-1,-100,3,99], right distance two, producing [3,99,-1,-100]. The first example also shows every repeated-step state: [7,1,2,3,4,5,6], then [6,7,1,2,3,4,5], then [5,6,7,1,2,3,4].

Official input length is one through 100000. Every int payload is allowed, from -2147483648 through 2147483647. k is zero through 100000. Both visible and internal problem IDs are 189. The follow-up asks for several solutions and an in-place constant-extra-space method.

The repository methods accept any nonempty int array and any nonnegative int distance, explicitly extending only the distance bound beyond the official maximum. Negative distance throws IllegalArgumentException before writes; null throws NullPointerException; empty input throws IllegalArgumentException. The [separate range core](../04-arrays/notes/06-array-rotation.md) has a different course contract that accepts empty ranges and signed long distances. Do not silently transfer that extension to this official-shaped entry.

## Hints, from broad to specific

1. Save the last payload, move the earlier values right and put the saved value at index zero.
2. Repeating a full shift k times can do quadratic work after normalization. Can each original go directly to its final destination?
3. A second buffer removes overwrite dependencies. For constant workspace, compare reversing adjacent blocks with carrying displaced originals through destination cycles.
4. One cycle may cover only part of the input. Prove coverage with gcd or track the total placements across the consecutive cycle starts.

## Baseline: repeated single steps

bySteps normalizes k by the nonempty array length. Each round saves the last value, scans backward copying the prior slot into the next, then restores the saved value at zero. Backward scanning preserves all yet-unread originals. At the end of one round, every value has moved right once with wraparound.

Induction over rounds proves the requested rotation. The outer loop has s rounds and each round moves n payloads, so work is Theta(1+n*s). When s is near n, this is quadratic. Zero or a whole-length multiple is a constant-work no-op after validation. Auxiliary storage is constant. This is a useful traceable baseline, not the arbitrary-large-input default.

## Direct modular placement with a buffer

byBuffer allocates n result slots for a nonzero shift. It writes original value values[source] into result[(source+s) modulo n], then copies the complete buffer back into the supplied array. Destination uniqueness follows because adding a fixed shift modulo n is a permutation.

During construction, every earlier source has been placed correctly and the input still holds all originals. Copyback starts only after the complete result exists. The caller's original object therefore receives the right values. Assigning values=result locally would not provide those caller-visible writes.

Time is linear, including construction and copyback. The buffer is linear auxiliary storage, not a returned result because this method returns void. It satisfies the base problem but not the follow-up's constant-extra-space goal. Zero normalized shift returns before allocation and does constant work.

## Reversal Algorithm: the three concrete states

This standalone implementation reverses the whole array first, then the first s slots, then the rest. It is equivalent to the core's other valid order, which reverses both original blocks before reversing all. Their split positions belong to their own operation order and must not be mixed.

![Diagram: rotate array](diagrams/rotate-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Official input 1,2,3,4,5,6,7<br/>Right distance 3"] --> B["Whole reversal: 7,6,5,4,3,2,1"]
 B --> C["Reverse first 3: 5,6,7,4,3,2,1"]
 C --> D["Reverse remaining 4: 5,6,7,1,2,3,4"]
 D --> E["Same result from destination cycles<br/>Original caller object owns the writes"]
 style E fill:#e5f2ed,stroke:#347568
```

</details>

[Editable source](diagrams/rotate-array.mmd).


Write the original as A|B with B of length s. The first reversal gives reversed B followed by reversed A. Reversing the first s restores B, and reversing the rest restores A. Thus the final order is B|A. Each helper has the safe two-endpoint mirror invariant and stops when the boundaries meet or cross.

For the official seven-value example, the full reversal is [7,6,5,4,3,2,1]. Reversing the first three yields [5,6,7,4,3,2,1]. Reversing the remaining four yields [5,6,7,1,2,3,4]. The total nonzero-shift work is linear with constant scalar workspace. No copied halves or recursive stack are hidden.

## Cyclic Replacement: finish every route

The default rotate method carries one original value to its final destination, saves the destination's displaced original and continues with that saved value. Before a write, saved owns the next original to place. The write settles exactly one required destination without losing the next needed payload.

![Diagram: rotate array overwrite and cycles](diagrams/rotate-array-overwrite-and-cycles.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Six slots, right shift 2<br/>Original 0 belongs at index 2"] --> B["Wrong: write 0 at index 2<br/>Then read index 2 for the next move<br/>Original 2 has already been lost"]
 A --> C["Correct: save displaced 2 first<br/>Place carried 0, then carry 2"]
 C --> D["Route 0,2,4 closes<br/>Only three positions were placed"]
 D --> E["Next route 1,3,5 closes<br/>Total placed reaches 6<br/>All positions are now final"]
 style B fill:#fbeae7,stroke:#b64035
```

</details>

[Editable source](diagrams/rotate-array-overwrite-and-cycles.mmd).


For n=6 and s=2, the first route is 0,2,4,0. After it closes, only three positions are final. The second route is 1,3,5,1. One route is enough only when gcd(n,s)=1.

The implementation counts placed destinations instead of explicitly computing gcd. A cycle has n/g positions for g=gcd(n,s), and each cycle stays in one remainder class modulo g. Consecutive starts zero through g-1 therefore begin disjoint routes. placed reaches n after exactly g complete cycles, before the outer loop can begin a duplicate class. This justifies the stopping condition; a counter alone would not prove coverage for an arbitrary index graph.

For a nonzero shift, exactly n destination writes are performed and each has constant scalar work. Total time is linear and auxiliary space is constant. There is no visited array. Zero shift returns before the first route. Both the strict return-to-start test and the total placement count have different jobs: one closes a route, the other finishes all routes.

## Complete original Java

```java
package atlas.arrays;

import java.util.Objects;

/** Four standalone approaches for official 189; every method mutates the supplied object. */
public final class RotateArrayPractice {
  private RotateArrayPractice() {}

  public static void bySteps(int[] values, int distance) {
    int shift = checkedStep(values, distance);
    for (int round = 0; round < shift; round++) {
      int saved = values[values.length - 1];
      for (int i = values.length - 1; i > 0; i--) values[i] = values[i - 1];
      values[0] = saved;
    }
  }

  public static void byBuffer(int[] values, int distance) {
    int shift = checkedStep(values, distance);
    if (shift == 0) return;
    int[] result = new int[values.length];
    for (int source = 0; source < values.length; source++) {
      int destination = (int) (((long) source + shift) % values.length);
      result[destination] = values[source];
    }
    System.arraycopy(result, 0, values, 0, values.length);
  }

  public static void byReversals(int[] values, int distance) {
    int shift = checkedStep(values, distance);
    if (shift == 0) return;
    reverse(values, 0, values.length);
    reverse(values, 0, shift);
    reverse(values, shift, values.length);
  }

  /** The placement count ends the outer loop after all disjoint cycles finish. */
  public static void rotate(int[] values, int distance) {
    int shift = checkedStep(values, distance);
    if (shift == 0) return;
    int placed = 0;
    for (int start = 0; placed < values.length; start++) {
      int current = start;
      int saved = values[start];
      do {
        int next = (int) (((long) current + shift) % values.length);
        int displaced = values[next];
        values[next] = saved;
        saved = displaced;
        current = next;
        placed++;
      } while (current != start);
    }
  }

  private static void reverse(int[] values, int from, int to) {
    int low = from;
    int high = to - 1;
    while (low < high) {
      int saved = values[low];
      values[low++] = values[high];
      values[high--] = saved;
    }
  }

  private static int checkedStep(int[] values, int distance) {
    Objects.requireNonNull(values, "values");
    if (values.length == 0) throw new IllegalArgumentException("nonempty input required");
    if (distance < 0) throw new IllegalArgumentException("nonnegative distance required");
    return distance % values.length;
  }
}
```

[Compiled source](../04-arrays/src/main/java/atlas/arrays/RotateArrayPractice.java) | [Independent tests](../04-arrays/src/test/java/atlas/arrays/RotateArrayPracticeTest.java). The [chapter](../04-arrays/README.md) links the runnable RotationPatternsDemo. Run the Arrays module tests from the root.

The repository groups approaches in a utility class. A real judge uses class Solution and one ordinary public void rotate(int[],int) method. Remove the package, rename the class and remove its private utility constructor. For a nondefault approach, first rename/remove the existing static rotate entry, then expose the chosen method as the ordinary rotate entry. Keep its validation and any reversal helper. Four actual standalone ordinary-instance adaptations compiled and passed both official examples, eight example checks. These are local executions, not online accepted submissions.

## Numeric safety and costs

No method adds payloads. All int values remain valid, including both endpoints. Local source/destination addition is widened to long before the remainder. Casting an already overflowed int result would be too late. The normalized shift lies in [0,n), so every final destination is a legal index.

The baseline takes Theta(1+n*s) time and constant space. For nonzero shift, buffer copyback is linear time/linear auxiliary space, three reversals are linear/constant and cyclic replacement is linear/constant. Their zero-shift paths are constant-work no-ops. Input sign, duplicates or sortedness do not reduce the number of required placements in the nonzero fast paths. Fewer writes is not a measured claim of faster elapsed time.

## Independent checks, mistakes and revision

Tests check all 3279 nonempty ternary arrays through length seven over distances zero through twice length plus one, against an independent List rotation. Three thousand seeded full-int arrays, all-equal/repeated values, original aliases, singleton, zero/multiple/maximum-int course distances and negative/null/empty rejection exercise the actual methods. Official length 100000 and distance limits are exercised on suitable buffer/reversal/cycle implementations, not the deliberately quadratic worst-case baseline.

Do not return only a new local reference, overwrite before saving, stop after one gcd class, mark visits using a legal payload, rotate left for a right request or use sorting to change order. The [three mapped guides](../04-arrays/notes/06-array-rotation.md) separate these preconditions and failures.

Why is a buffer copied back? The required result belongs to the original object. Why normalize before repeating? Whole-length turns change nothing but otherwise waste work. Why can two nested cycle loops still be linear? Their routes partition the positions. What does the follow-up change? It rules out input-sized auxiliary buffers, not just slow time bounds.

[Sorted rotation recognition](check-if-array-is-sorted-and-rotated.md) asks a different, read-only question. [The comparison](../comparisons/rotation-mapping-vs-reversal-vs-cycles.md) explains that choice. Source ledger | [Arrays](../04-arrays/README.md) | [Root](../README.md)
