# Merge id-value streams by consuming equal ids together

## Verified task and recognition

[LeetCode 2570, Merge Two 2D Arrays by Summing Values](https://leetcode.com/problems/merge-two-2d-arrays-by-summing-values/) is free Easy. Its complete statement, Java signature, two examples and constraints were checked on 23 November 2026. Each input row is [id,value]. Each input contains unique ids in strictly ascending order. Output every id present in either input exactly once, with its combined value, ordered by id.

Official input lengths are 1..200 and ids/values 1..1000. Our helper extends to empty arrays, signed ids/values and checked int addition. A zero-sum id remains present because presence is not the same as a positive aggregate. Output rows are new arrays, not references to mutable input rows. This is a semantic change from ordinary multiset [merge](../04-arrays/notes/21-merge-sorted-arrays.md), where equal keys are retained twice.

## Increasing hints

First expose the smallest unread id in each stream. Next ask if the smaller id could appear anywhere later in the other strictly ordered stream. It cannot, so emit that row and advance only its stream. On equal ids, emit one sum and advance both. Finish the remaining one-sided suffix after the other input empties.

## Baseline and improved route

A map can collect id totals, then sorted keys generate output. This works even when the input is not ordered, but introduces map and sorting costs. Under the official tiny positive domain a counting array also works, scanning all allowed ids. It costs O(m+n+U) for domain size U and uses O(U) storage. Do not silently call U constant in an unbounded signed-id helper.

The ordered [two-pointer route](../patterns/two-pointer-ordered-merge.md) reads only the input rows and emits output directly. A smaller head cannot match any later opposite id. Equal heads account for their complete cross-input total because each id is unique inside a stream. Therefore the output prefix is exactly the final ascending set of consumed ids with correct totals. Each iteration consumes at least one row, so the process terminates. The result is a key-sum merge, not a database many-to-many join and not a union that discards weights.

![Diagram: merge id value streams](diagrams/merge-id-value-streams.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heads: id 1 with values 2 and 4"] --> B["Equal ids: output 1, 6; advance both"]
 B --> C["Heads 2 and 3: output 2, 3"]
 C --> D["Heads 4 and 3: output 3, 2"]
 D --> E["Heads id 4: sum 5 and 1"]
 E --> F["Output 4, 6; both streams end"]
 F --> G["Each id once, ascending"]
```

</details>

## Complete runnable helper

The [compiled helper](../04-arrays/src/main/java/atlas/arrays/IdValueMerge.java) validates row shape and unique increasing ids, copies unmatched rows and checks addition overflow. Original inputs remain unchanged, even if a later addition throws, because writes only affect local output that is not returned on failure. There is no partial caller-visible mutation to roll back.

```java
package atlas.arrays;

import java.util.ArrayList;
import java.util.Objects;

/** Merge unique ascending id rows, combining equal ids without mutating or aliasing input rows. */
public final class IdValueMerge {
  private IdValueMerge() {}

  public static int[][] combine(int[][] left, int[][] right) {
    validate(left);
    validate(right);
    ArrayList<int[]> output = new ArrayList<>();
    int i = 0, j = 0;
    while (i < left.length && j < right.length) {
      if (left[i][0] < right[j][0]) output.add(left[i++].clone());
      else if (left[i][0] > right[j][0]) output.add(right[j++].clone());
      else {
        output.add(new int[] {left[i][0], Math.addExact(left[i][1], right[j][1])});
        i++;
        j++;
      }
    }
    while (i < left.length) output.add(left[i++].clone());
    while (j < right.length) output.add(right[j++].clone());
    return output.toArray(int[][]::new);
  }

  private static void validate(int[][] rows) {
    Objects.requireNonNull(rows, "rows");
    for (int i = 0; i < rows.length; i++) {
      Objects.requireNonNull(rows[i], "row");
      if (rows[i].length != 2) throw new IllegalArgumentException("id/value pair required");
      if (i > 0 && rows[i - 1][0] >= rows[i][0]) {
        throw new IllegalArgumentException("unique ascending ids required");
      }
    }
  }
}
```

The ordinary-instance adapter has the actual official Java signature and an explicit helper dependency. Keep both classes when running locally. A single-file submission must move the helper logic into Solution and remove package declarations. No online submission is claimed.

```java
package atlas.arrays.adapters.mergeidvalues;

/** Ordinary-instance judge adapter. IdValueMerge is an explicit dependency. */
public class Solution {
  public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
    return atlas.arrays.IdValueMerge.combine(nums1, nums2);
  }
}
```

## Both official examples and dry run

Example 1, left=[[1,2],[2,3],[4,5]], right=[[1,4],[3,2],[4,1]]. Equal id 1 emits [1,6] and consumes both. Left id 2 is below right id 3, so emit [2,3]. Right id 3 is below left id 4, so emit [3,2]. Equal id 4 emits [4,6]. Both streams are exhausted. Output [[1,6],[2,3],[3,2],[4,6]].

Example 2, left=[[2,4],[3,6],[5,5]], right=[[1,3],[4,3]]. There are no shared ids. Emit right 1, left 2, left 3, right 4, then remaining left 5. Output [[1,3],[2,4],[3,6],[4,3],[5,5]]. The order follows ids, not payload values.

## Complexity, contracts and pitfalls

Every row is consumed once and at most m+n rows are emitted. Time is O(m+n) including validation. Output and local accumulated references use O(m+n) space. ArrayList growth is amortized, not worst-case constant per append, but total append work remains linear. All output rows are copied; modifying a returned unmatched row cannot mutate an input row. Math.addExact detects sum overflow. Official sums are at most 2000 because each stream has unique ids and values at most 1000.

Duplicate ids inside one input violate the helper contract. They would require grouping an entire run before summing, not merely the equality branch shown here. Null outer arrays or rows and non-two-cell rows are rejected. Signed id comparison uses < and >, not subtraction. Do not drop a present zero-sum id. Do not assume an arbitrary map returns sorted keys. Do not reuse an input row if output ownership promises independence.

## Checks and interview questions

Both official examples pass through the ordinary adapter. Seven hundred seeded pairs compare against an independent TreeMap aggregation oracle. Input deep-copy equality, output-row non-aliasing, signed extreme ids, empty extensions, malformed rows, duplicate/descending ids and checked overflow are tested. No online acceptance is claimed.

Why can the smaller id be emitted immediately? Why do equal ids consume both pointers? Which uniqueness condition makes that enough? What changes if inputs are unsorted or contain repeated ids? Return to [the main note](../04-arrays/notes/21-merge-sorted-arrays.md), [Arrays](../04-arrays/README.md) or the [root](../README.md).
