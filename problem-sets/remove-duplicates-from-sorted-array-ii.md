# Remove Duplicates from Sorted Array II

[Official problem](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/), LeetCode 80, Medium. The complete statement, both examples, bounds and actual Java entry were checked on 23 November 2026. Public and internal identity are both 80. The judge method is an ordinary instance method `int removeDuplicates(int[] nums)` in class Solution. Local repository methods are static for direct testing; separate ordinary-instance adaptations were compiled and exercised.

## At most two changes the retained history

The input is nondecreasing. Keep each distinct value at most twice, without changing the relative order of retained items. Store the result at the front of the same array and return its length k. The first k slots are answer data. Anything after them can be ignored. The array object does not shrink.

Official length is 1 through 30000, and each value is between -10000 and 10000. The task explicitly requires O(1) extra memory and forbids a separate output array. Our course methods also accept empty arrays and the whole int domain. They reject null and check nondecreasing order before writes, so an invalid late descending pair leaves input unchanged. That upfront validation means two linear passes in the optimized methods, not one total pass.

The earlier [one-copy exercise](remove-duplicates-from-sorted-array.md) uses the last retained representative. Now the result can legitimately end in two equal values. Comparing only with the last kept value would remove too much. We need enough retained history to distinguish a legal second copy from an unwanted third.

## Hints in increasing detail

Start by grouping equal input values into runs. Decide how many values each run should contribute. A direct method can remove the third active copy repeatedly, but it must recheck the position filled by a shifted replacement.

A linear alternative can carry the current run's retained count and append only while it is below two. Another linear alternative asks whether the current item equals the result value two positions behind write. That position belongs to retained output, not a fixed original input position. Handle an output shorter than two before making that comparison.

![Diagram: remove duplicates twice prefix](diagrams/remove-duplicates-twice-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 1 1 1 2 2 3; write 0"] --> B["Keep first two 1 values; write 2"]
 B --> C["Third 1 equals output at write minus 2; skip"]
 C --> D["Read first 2; compare output slot 0 containing 1; keep"]
 D --> E["Read next 2; compare output slot 1 containing 1; keep"]
 E --> F["Read 3; compare output slot 2 containing 2; keep"]
 F --> G["Return count 5; prefix 1 1 2 2 3; tail ignored"]
```

</details>

[Editable retained-prefix trace](diagrams/remove-duplicates-twice-prefix.mmd).

## A direct deletion baseline

Validate sortedness first. Keep an active end initially equal to the array length, and examine position two. If its active value equals the value two active positions earlier, there are already two equal retained predecessors in this sorted active prefix. Delete the current copy by shifting its suffix left and reduce end. Stay at the same read position because a replacement moved into it. Otherwise advance read.

The first two active positions are always legal. At each iteration, the prefix before read already obeys the at-most-two rule. Deleting a third copy preserves every survivor's order. Rechecking prevents a long run from leaving an unnoticed third copy. Advancing accepts a legal next item. Either end decreases or read increases, so the unprocessed active region becomes empty and the method terminates.

No clearing is required. Returning the correct active end and prefix is enough. A long equal run makes the repeated shifts expensive. This method is useful as an understandable baseline and a local small-input cross-check, not the preferred 30000 element strategy even though it is also tested at that bound.

## A linear run counter

Keep the previous original value, how many copies of its current run were appended, and the output write count. Read a current item into a local variable before any assignment. If it starts a new run, reset the retained count. Keep it only while fewer than two copies of that run have been retained. A rejected third or later copy does not need the count to grow forever; remembering two already means full.

At read-loop entry, the output prefix is the correct capped representation of the consumed originals, and the run count is zero, one or two for the current run. A new run clears the old count; each accepted copy extends the prefix. Sortedness guarantees that a completed run will not reappear later. The write frontier never passes read, so the original next input remains available. Read moves once per original position, proving both linear scanning and termination.

## A linear retained-prefix test

The compact test keeps an item when write is below two, or when it differs from values[write-2]. Why two positions back? If a sorted retained prefix already ends with two copies of item, its value two places behind the next free output slot is item. Another copy is rejected. If that value differs, the prefix has fewer than two copies of item, so this one is legal.

This argument uses sorted output. On arbitrary unsorted values, two-back history cannot represent all earlier multiplicities. It also uses retained output, whose positions move when items are dropped. A raw in-place comparison with read-2 can observe a physical slot changed by compaction and reject a legal copy.

![Diagram: retained versus original two back](diagrams/retained-versus-original-two-back.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original 1 1 1 2 2 2; read reaches 4; write 3"] --> B["Earlier compaction wrote 2 at physical slot 2"]
 B --> C["Wrong in-place test compares values at read 4 and read minus 2"]
 C --> D["Both physical slots now contain 2; wrongly skip second 2"]
 D --> E["Correct test compares output at write minus 2; slot 1 is 1"]
 E --> F["Keep second 2; retained prefix 1 1 2 2"]
 F --> G["Output history tracks kept copies; physical input history changed"]
```

</details>

[Editable output-history reminder](diagrams/retained-versus-original-two-back.mmd).

For [1,1,1,2,2,2], keeping the first two ones sets write=2. Reject the third one. Copy the first value 2 at original read 3 into output slot 2 and set write=3. At read 4, the wrong values[read-2] reads that changed slot 2, now 2, and falsely rejects the legal second two. The correct values[write-2] reads slot 1, still 1, and keeps it. This is a concrete overwrite-history failure, not a claim that all read-distance formulations are impossible with another carefully preserved state.

## Complete tested implementation

```java
package atlas.arrays;

import java.util.Objects;

/** Official80 keeps at most two copies of each sorted value. Course also accepts empty/all ints. */
public final class BoundedDuplicatesPractice {
  private BoundedDuplicatesPractice() {}

  private static void check(int[] values) {
    Objects.requireNonNull(values, "values");
    for (int i = 1; i < values.length; i++) {
      if (values[i - 1] > values[i])
        throw new IllegalArgumentException("input must be nondecreasing");
    }
  }

  /** Quadratic constant-state baseline. Recheck a replacement after deleting a third copy. */
  public static int byDeleting(int[] values) {
    check(values);
    int end = values.length;
    int read = 2;
    while (read < end) {
      if (values[read] == values[read - 2]) {
        for (int at = read + 1; at < end; at++) values[at - 1] = values[at];
        end--;
      } else read++;
    }
    return end;
  }

  /** Linear run-counter alternative; validation occurs before all writes. */
  public static int byRunCount(int[] values) {
    check(values);
    int write = 0;
    int previous = 0;
    int copies = 0;
    for (int read = 0; read < values.length; read++) {
      int item = values[read];
      if (read == 0 || item != previous) copies = 0;
      previous = item;
      if (copies < 2) {
        values[write++] = item;
        copies++;
      }
    }
    return write;
  }

  /** Linear constant-state retained-prefix test, not a comparison with original read minus two. */
  public static int atMostTwo(int[] values) {
    check(values);
    int write = 0;
    for (int read = 0; read < values.length; read++) {
      int item = values[read];
      if (write < 2 || values[write - 2] != item) values[write++] = item;
    }
    return write;
  }
}
```

The implementation validates before changing storage. The previous scalar in the run-counter method may start at zero because read==0 resets the run state before it is used as a previous value. Zero is not an absence sentinel. Negative values and both signed extrema remain valid. Comparisons use equality/order directly, not a subtraction that could overflow.

## Correctness and the final boundary

For the compact method, assume the first write slots are exactly the correctly capped version of the original consumed prefix. If write<2, keeping another value cannot create a third copy. Otherwise a matching value two positions back means the sorted output already ends in two copies, so skipping is required. A different value means at most one matching retained copy at the end, so appending is required. The new prefix remains sorted and correctly capped.

Before each append, write<=read. Reading the item into a scalar preserves the current original even when source and destination coincide. An append cannot reach a future input position. The read index increases to length, so every original is considered once. At termination the prefix represents the whole input under the rule and write is k. Unspecified trailing slots do not enter the proof.

## Both official examples

For [1,1,1,2,2,3], keep the first two ones, skip the third, keep both twos and then three. Return 5 with prefix [1,1,2,2,3]. The remaining slot is ignored.

For [0,0,1,1,1,1,2,3,3], keep both zeros and the first two ones. Reject the next two ones. Keep two and both threes. Return 7 with prefix [0,0,1,1,2,3,3]. None of these decisions require clearing old values after k.

## Complexity and alternatives

Deletion has quadratic worst-case time for a long run because many suffixes move. With no excess copies it has linear work, including validation. It uses constant scalar workspace and no output array. Run counting and retained-prefix testing take Theta(n+1) time, including a full validation pass and a full compaction pass, and constant scalar workspace. Their result is one scalar; answer storage is part of the caller array.

A hash table of counts is unnecessary because sorted order keeps each value's run together, and it violates the official constant-extra-memory target. A fresh array can explain a baseline but is not an admissible final answer under this problem's explicit workspace requirement. Sorting first solves an input validation problem the official task does not have and silently changes our course invalid-input policy.

The compact test can be generalized carefully to a positive cap c by comparing against output[write-c] after write>=c. A zero cap needs its own handling; negative caps need a defined invalid-input policy. This page implements exactly two rather than claiming an untested general API.

## Independent checks and common mistakes

Tests cover 6188 nondecreasing arrays through length 12 over five values. The oracle independently counts retained occurrences, not a copy of the optimized condition. All three approaches are checked against both official examples, empty/singleton inputs, full-int extrema, long runs, 1000 seeded sorted arrays, invalid late descents and the official maximum length. Linear methods also handle 200000 course-extension positions. Null and unsorted inputs reject before writes.

Three ordinary-instance Solution adaptations execute both official examples locally, six example checks total. The complete implementation and helpers are included. These are not online accepted submissions. Run `mvn -pl 04-arrays -am test` from the repository root.

Do not keep only one per run, compare against overwritten physical read-2, increment write on every read, require suffix clearing, claim that validation is free or assume zero cannot be input. Do not use an all-distinct array alone to validate a bounded-copy method. It never exercises the reject branch.

Can I explain why output[write-2] contains enough history? Why is that argument tied to sorted order? Which example shows the in-place read-2 mistake? Why must deletion stay at the same index? What does the caller inspect after k? These questions test the reasoning without asking anyone to memorize a one-line condition.

[Original Remove Duplicates source note](../04-arrays/notes/08-remove-duplicates.md) | [One-copy sorted exercise](remove-duplicates-from-sorted-array.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
