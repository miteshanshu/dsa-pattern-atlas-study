# Two anchors and a pair frontier

Four arbitrary positions are required. I can choose two positions and leave an exact two-value problem. Sorting a copy gives enough order to search that suffix with one inward walk. That removes one factor of n compared with four nested choices.

This guide explains Sorting + Nested Loops + Two Pointers for original 04.17. It does not complete later source occurrences. Start with [Pair Sum](../04-arrays/notes/15-pair-sum.md), [fixed-anchor Three Sum](fixed-anchor-pair-search.md) and [Four Sum contracts](../04-arrays/notes/17-four-sum.md).

## Recognition and preconditions

The selection is not contiguous. Values can be ordered, and increasing a value cannot decrease the mathematical sum. Sorting a copy is acceptable. Cubic work fits the input. First decide whether the answer means unique values, all index combinations, a count or any witness. This template implements unique values, so its duplicate rules are part of the contract.

![Diagram: two anchors pair frontier](diagrams/two-anchors-pair-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four arbitrary positions in one array"] --> B["Sort a private copy"]
 B --> C["Choose first anchor a"]
 C --> D["Choose second anchor b after a"]
 D --> E["Pair search only after b"]
 E --> F["Advance b; skip equal values within this a"]
 F --> G["Advance a; skip equal outer values"]
```

</details>

[Editable diagram](diagrams/two-anchors-pair-frontier.mmd).

## Compiled template and invariant

[FourSums.bySortingAndPointers](../04-arrays/src/main/java/atlas/arrays/FourSums.java) is the complete compiled template, embedded in the [main note](../04-arrays/notes/17-four-sum.md). It rejects null, handles short input and impossible targets, then clones and sorts. The outer loop chooses a and skips later equal a values. The inner loop chooses b>a and skips later equal b values only within this a. The suffix starts at left=b+1,right=n-1.

The invariant a<b<left<right proves distinct positions. For fixed anchors, every unreported value pair remains inside [left,right]. Too small discards left because even the largest allowed partner cannot reach target. Too large discards right because even the smallest allowed partner overshoots. Equality emits one answer, then skips used endpoint value runs. Every operation shortens the suffix.

First eligible copies of equal anchors leave enough repeated values in the suffix. They therefore represent every legal value quadruplet. Later equal anchors would repeat available answers. This proves completeness together with suffix exclusion. Skipped anchors and endpoints prove uniqueness. Duplicate skipping by itself is not a proof.

This exact compiled method belongs inside FourSums with its Quadruple record and outsideFourIntSums helper. It is not a standalone class.

## Template implementation

```java
  public static List<Quadruple> bySortingAndPointers(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    if (values.length < 4 || outsideFourIntSums(target)) return List.of();
    int[] sorted = values.clone();
    Arrays.sort(sorted);
    List<Quadruple> answer = new ArrayList<>();
    for (int a = 0; a < sorted.length - 3; a++) {
      if (a > 0 && sorted[a] == sorted[a - 1]) continue;
      for (int b = a + 1; b < sorted.length - 2; b++) {
        if (b > a + 1 && sorted[b] == sorted[b - 1]) continue;
        int left = b + 1;
        int right = sorted.length - 1;
        while (left < right) {
          long sum = (long) sorted[a] + sorted[b] + sorted[left] + sorted[right];
          if (sum < target) {
            left++;
          } else if (sum > target) {
            right--;
          } else {
            answer.add(new Quadruple(sorted[a], sorted[b], sorted[left], sorted[right]));
            int usedLeft = sorted[left];
            int usedRight = sorted[right];
            while (left < right && sorted[left] == usedLeft) left++;
            while (left < right && sorted[right] == usedRight) right--;
          }
        }
      }
    }
    return List.copyOf(answer);
  }
```

## Worked example and dry run

For [-2,-1,0,0,1,2], target 0, anchors-2,-1 begin with endpoints 0,2. Total-1 is too small. Move left over both zeros until endpoints 1,2 give a match. Anchors-2,0 then use endpoints 0,2 and emit the second answer. The later equal 0 at b is skipped. Anchors-1,0 start with 0,2; total 1 moves right to 1, giving the third answer [-1,0,0,1].

Do not globally remove duplicate values. The second and third answers need both zeros. Do not test b duplicates using b>0: the first b for each a can legitimately equal a. The [main trace](../04-arrays/notes/17-four-sum.md#detailed-dry-run) lists indices and every scan decision.

## Costs and variants

There are O(n squared) anchor pairs and O(n) total pointer moves per suffix. Add O(n) copying, O(n log n) sorting and O(u) output copying. Total O(n cubed+n log n+u) time. Clone, Java 17 sorting workspace and output give O(n+u) resident storage, not constant total space. Short input or impossible target returns before copying.

One anchor gives Three Sum. No anchors gives Pair Sum. Recursive k-sum generalises fixed anchors but needs a base case, new duplicate rules and a separate cost proof; it does not make arbitrary k cheap. Min/max pruning can reduce actual scans, but its arithmetic and break/continue direction need proof. The retained implementation intentionally has no pruning.

## Compare contracts before changing patterns

|Need|Starting point|Reason|
|---|---|---|
|All unique value quadruplets|Two anchors plus frontier|Ordering and duplicate rules match output|
|Any original-index witness|Earlier-pair map|Expected quadratic work with temporal disjointness|
|Count one value per independent array|Pair-frequency map|Repeated pair sums contribute multiplicity|
|All original-index quadruples|Explicit output-sensitive enumeration|Value skipping erases valid positions|
|Contiguous sum range|Prefix sums or proven window|Sorting destroys adjacency|

A map is not automatically faster when every answer is required. Same-sum bucket cross-products can be quartic. One stored pair per sum may solve any witness while losing all-output completeness. Do not transfer a quadratic claim without checking the output obligation.

The [compiled comparison](../04-arrays/src/main/java/atlas/arrays/FourSums.java) queries all current (c,d) pairs before inserting pairs ending at c. Every stored pair is then strictly earlier and disjoint. For [1,1,1,1], pair (0,1) is inserted after queries at c=1; c=2,d=3 then finds it. Inserting before querying would permit index reuse. One representative is enough because any earlier pair with the needed sum is a valid witness, even if it is not the original pair considered in the completeness argument.

## Mistakes, failure conditions and revision

Starting left at b, allowing left==right, testing second-anchor duplicates globally, widening after int addition, mutating input unexpectedly and calling sorted positions original indices all change correctness or ownership. Negative values are fine under sorted order; overflow can destroy the comparison proof. Large n may make cubic work unsuitable. Contiguity and unique original-index output require different handling.

Explain why first equal anchors suffice, why each move removes an impossible block and why any-index lookup queries before insertion. If those answers are only intuitive, return to the [full proof](../04-arrays/notes/17-four-sum.md).

Practice: [4Sum](../problem-sets/four-sum-unique-values.md) for the mapped technique and [4Sum II](../problem-sets/four-array-zero-counts.md) for the counting comparison. Both are verified free Medium. Related [fixed-anchor search](fixed-anchor-pair-search.md), [Arrays](../04-arrays/README.md), [root](../README.md).
