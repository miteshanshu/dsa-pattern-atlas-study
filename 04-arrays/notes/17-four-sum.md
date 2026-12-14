# Four Sum

I start with four loops. Increasing indices make distinct positions explicit. The repeated work is the search for the last two values. Once I fix two positions, I have a Pair Sum problem left. Sorting lets me scan that suffix once instead of checking every remaining pair.

The source maps this row to Sorting + Nested Loops + Two Pointers. Sorting supplies order, two nested loops choose anchors, and pointers remove the final loop. Only source 04.17 is covered here. Read [Three Sum](16-three-sum.md), [Pair Sum](15-pair-sum.md), [Java values](../../01-programming-fundamentals/README.md) and [cost analysis](../../02-time-and-space-complexity/README.md) first.

## What does the answer mean?

Four distinct positions can hold equal values. Four zeros make a legal quadruplet. Five zeros make five position selections but only one unique value quadruplet. Returning all unique values, returning any original-index witness and counting position tuples are different tasks.

The exact methods return every unique value quadruplet summing to a long target. Each record is internally sorted; the list is lexicographically sorted and unmodifiable. Null is rejected. Fewer than four values give an empty list. Inputs remain unchanged. Full-range ints and arbitrary long targets are supported. Callers must not mutate inputs concurrently.

The index comparison method returns at most one increasing zero-based original-index witness. The four-array comparison counts tuples taking one position from each independent role. Neither silently replaces the unique-value contract.

![Diagram: four sum answer contracts](../diagrams/four-sum-answer-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five zeros in one array; target 0"] --> B["Five distinct-position selections"]
 B --> C["One unique value answer: 0,0,0,0"]
 C --> D["Any-index task returns just one position witness"]
 D --> E["Different input: four independent two-zero arrays"]
 E --> F["Two choices per role give 16 tuples"]
```

</details>

[Editable diagram](../diagrams/four-sum-answer-contracts.mmd).

## The exhaustive baseline

Choose a<b<c<d in the original array. Widen the first value before adding the rest. For each match, sort its four values and insert a record into a TreeSet. Sorting four entries is constant work. The tree removes equal value quadruplets and orders the output.

There are n (n-1)(n-2)(n-3)/24 candidates. Let h count matching position selections, including repeated values, and u count unique value answers. Candidate scanning is Theta(n to the fourth) for n>=4. Tree insertion adds O(h log (u+1)), and final list copying adds O(u). The total is O(n to the fourth+h log (u+1)+u), not an unexplained quartic label that ignores ordered deduplication. With no matches the scan is still quartic. Tree storage is O(u) even if returned output is excluded, and tree/list references may coexist during copying.

Use this baseline for small trusted comparisons, not as the selected 200-entry practice solution.

## Sort, choose two anchors, search a suffix

Clone and sort. Choose a from 0 through n-4. For each a, choose b from a+1 through n-3. Start left=b+1 and right=n-1. The invariant a<b<left<right proves four different sorted-copy positions are used. It does not identify original indices.

Compute the complete sum in long and compare directly with target. If the sum is too small, every eligible partner for this left is no larger than current right. Even the largest partner is too small, so discard left. If the sum is too large, every eligible partner for this right is no smaller than current left. Even the smallest partner is too large, so discard right. Negative values do not break this argument. Sorted order is the condition that matters.

![Diagram: four sum frontier proof](../diagrams/four-sum-frontier-proof.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two anchors fixed; left before right"] --> B["Compare long total with target"]
 B --> C["Too small? Even largest partner fails"]
 C --> D["If so, discard left and repeat"]
 D --> E["Too large? Even smallest partner overshoots"]
 E --> F["If so, discard right and repeat"]
 F --> G["Otherwise equal: emit and skip used values"]
```

</details>

[Editable diagram](../diagrams/four-sum-frontier-proof.mmd).

## Duplicate rules and correctness

Skip a when a>0 and its value equals the previous a value. For each fixed a, skip b only when b>a+1 and its value equals the previous b value. The relative condition permits the first b to equal a. Testing b duplicates globally would lose answers like [2,2,2,2].

After equality, emit once, remember both endpoint values, then skip their complete used runs while left<right. With fixed anchors, another copy of either endpoint can only repeat the same complementary value answer. Do not remove duplicate values globally: required multiplicities would disappear.

At each suffix iteration, every not-yet-reported pair value choice for these anchors is represented inside [left,right]. Strict comparisons discard only impossible pairs. Equality reports the only partner value for each used endpoint and removes duplicates of that answer. The interval strictly shrinks, so it terminates.

For any legal value quadruplet, consider the first eligible copies of its smallest and second-smallest values as anchors. Earlier equal copies leave at least as many required copies in the suffix as later ones. The suffix proof finds the final pair unless an equal answer was already emitted. This proves completeness. Equal anchors and used endpoints are skipped, proving uniqueness. Increasing a, then b, then emitted left values gives lexicographic output without another sort.

![Diagram: 17 four sum](../diagrams/17-four-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted copy: -2,-1,0,0,1,2"] --> B["Anchors -2,-1; endpoints 0,2; total-1"]
 B --> C["Move left over both zeros"]
 C --> D["Endpoints 1,2 give 0: emit -2,-1,1,2"]
 D --> E["Next anchors -2,0; endpoints 0,2 give 0"]
 E --> F["Emit -2,0,0,2; skip repeated second anchor"]
```

</details>

[Editable diagram](../diagrams/17-four-sum.mmd).

## Detailed dry run

Input [1,0,-1,0,-2,2], target 0 becomes [-2,-1,0,0,1,2] in the private copy.

|a/b indices|left/right indices|Total|Action|
|---|---|---|---|
|0/1|2/5|-1|left 3|
|0/1|3/5|-1|left 4|
|0/1|4/5|0|emit [-2,-1,1,2], meet|
|0/2|3/5|0|emit [-2,0,0,2], left 4/right 4|
|0/3|not started|not probed|skip repeated b value 0|
|1/2|3/5|1|right 4|
|1/2|3/4|0|emit [-1,0,0,1], meet|
|1/3|not started|not probed|skip repeated b value 0|
|2/3|4/5|3|right 4, finish|

The three answers retain repeated zeros where needed. Input order remains unchanged. There is no min/max pruning in this implementation; ordinary comparisons already prove correctness for any target.

## Complete compiled Java

```java
package atlas.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeSet;

/** Four distinct positions, unique sorted value outputs, and explicit index/count variants. */
public final class FourSums {
  private FourSums() {}

  public record Quadruple(int first, int second, int third, int fourth)
      implements Comparable<Quadruple> {
    public Quadruple {
      if (first > second || second > third || third > fourth) {
        throw new IllegalArgumentException("quadruple values must be nondecreasing");
      }
    }

    public long sum() {
      return (long) first + second + third + fourth;
    }

    @Override
    public int compareTo(Quadruple other) {
      int c = Integer.compare(first, other.first);
      if (c == 0) c = Integer.compare(second, other.second);
      if (c == 0) c = Integer.compare(third, other.third);
      if (c == 0) c = Integer.compare(fourth, other.fourth);
      return c;
    }
  }

  /** Strictly increasing zero-based original positions, not sorted-copy indices. */
  public record Indices(int first, int second, int third, int fourth) {
    public Indices {
      if (first < 0 || first >= second || second >= third || third >= fourth) {
        throw new IllegalArgumentException("four increasing nonnegative positions required");
      }
    }
  }

  private record Pair(int first, int second) {}

  /** All n-choose-four position combinations, canonicalised and deduplicated by values. */
  public static List<Quadruple> byQuarticEnumeration(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    TreeSet<Quadruple> answer = new TreeSet<>();
    for (int a = 0; a < values.length; a++) {
      for (int b = a + 1; b < values.length; b++) {
        for (int c = b + 1; c < values.length; c++) {
          for (int d = c + 1; d < values.length; d++) {
            if ((long) values[a] + values[b] + values[c] + values[d] == target) {
              int[] q = {values[a], values[b], values[c], values[d]};
              Arrays.sort(q);
              answer.add(new Quadruple(q[0], q[1], q[2], q[3]));
            }
          }
        }
      }
    }
    return List.copyOf(answer);
  }

  /** Sorts a copy; two anchors leave an ordered pair frontier. Input stays unchanged. */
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

  /** Expected quadratic lookup for ANY witness. Never an all-unique-quadruplets method. */
  public static Optional<Indices> anyIndicesByEarlierPairs(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    if (values.length < 4 || outsideFourIntSums(target)) return Optional.empty();
    Map<Long, Pair> earlier = new HashMap<>();
    for (int third = 1; third < values.length - 1; third++) {
      // Query before insertion: every stored pair ends strictly before third.
      for (int fourth = third + 1; fourth < values.length; fourth++) {
        long needed = target - (long) values[third] - values[fourth];
        Pair pair = earlier.get(needed);
        if (pair != null) {
          return Optional.of(new Indices(pair.first(), pair.second(), third, fourth));
        }
      }
      for (int first = 0; first < third; first++) {
        earlier.putIfAbsent((long) values[first] + values[third], new Pair(first, third));
      }
    }
    return Optional.empty();
  }

  /**
   * Four independent arrays. Counts position tuples, including repeated equal values. Arbitrary
   * lengths are allowed; throws ArithmeticException if the exact count exceeds long.
   */
  public static long countAcrossFourArrays(int[] a, int[] b, int[] c, int[] d, long target) {
    Objects.requireNonNull(a, "a");
    Objects.requireNonNull(b, "b");
    Objects.requireNonNull(c, "c");
    Objects.requireNonNull(d, "d");
    if (outsideFourIntSums(target)) return 0;
    Map<Long, Long> frequency = new HashMap<>();
    for (int first : a) {
      for (int second : b) {
        frequency.merge((long) first + second, 1L, Math::addExact);
      }
    }
    long count = 0;
    for (int third : c) {
      for (int fourth : d) {
        long needed = target - (long) third - fourth;
        count = Math.addExact(count, frequency.getOrDefault(needed, 0L));
      }
    }
    return count;
  }

  private static boolean outsideFourIntSums(long target) {
    return target < 4L * Integer.MIN_VALUE || target > 4L * Integer.MAX_VALUE;
  }
}
```

## Any original-index witness uses temporal separation

Sorting values alone loses index provenance. anyIndicesByEarlierPairs avoids sorting and stores original positions. At current third index c, every stored pair ends strictly before c. Query every d>c before inserting pairs ending at c. A match therefore has a<b<c<d without an overlap filter.

For completeness, take any valid increasing positions a<b<c<d. At iteration c, some earlier pair with sum values [a]+values [b] is already stored. Even if its representative positions differ from a,b, they still end before c and make a valid witness with c,d. One representative per sum is enough for any witness. It cannot enumerate all unique values, because different value pairs can have the same sum.

For [1,1,1,1], queries at c=1 see no pair, then pair (0,1) is inserted. At c=2,d=3 finds it and returns (0,1,2,3). Inserting before querying would allow c in both pairs. Storing all pairs and crossing large equal-sum buckets can instead cause quartic collision work. A quadratic witness claim does not transfer to all-output enumeration.

## Four independent arrays count multiplicity

Choose one position from each role. Equal numerical indices across roles do not reuse a single-array position. Store frequencies of A+B sums. For each C+D position pair, add the frequency of target-C-D. Every first-pair choice supplies a distinct tuple for that second pair. Different second position pairs partition all tuples, proving no omission or double count.

Two zeros per array give 16 tuples, not one unique-value answer. The method uses checked long addition for the count and throws if the mathematical answer exceeds long. Empty arrays give zero. All four null checks precede the impossible-target return. Passing the same array object in multiple roles still means independent roles, not four distinct selections from one array.

## Numeric safety and ownership

Four ints sum within [-8589934592,8589934588], which fits long. Cast the first operand, not the already-computed int sum. Four 1000000000 values total 4000000000, not-294967296. Rejecting targets outside the four-int interval also makes later long complement subtraction safe. Arbitrary Long.MIN_VALUE is never blindly reduced by two ints.

The sorted method edits a clone. The baseline only sorts its private four-value candidate. Records contain primitive fields; list copying prevents structural edits. Both retained instance adapters explicitly depend on atlas.arrays.FourSums and are not self-contained judge submissions.

## Costs and choosing another pattern

The sorted method copies in Theta(n), sorts in Java 17 documented O(n log n), and scans O(n squared) anchor pairs with O(n) pointer moves each. Total O(n log n+n cubed+u), including final output copying. Distinct no-answer inputs can still require cubic work. Duplicates improve some inputs, not every input. Short input or impossible target returns before cloning.

The clone is O(n). Sorting workspace is implementation-dependent, not a portable constant-space promise. Counting clone, sorting workspace and output gives a conservative O(n+u) resident bound for this Java 17 implementation. Mutable answer references may coexist with List.copyOf. Unique output itself can be cubic, so constant output storage is impossible in general.

Any-index lookup uses expected O(n squared) time under ordinary hash dispersion and O(n squared) stored sums. It can stop on the first witness. Four-array counting uses expected O(A × B + C × D) time and O(s) entries for distinct first-pair sums s<=A × B. Neither hash bound is an unconditional worst-case guarantee. The official count adapter narrows with Math.toIntExact because 200^4 fits int; broader library inputs may not.

Use sorting and two anchors for all unique values when cubic work fits. Use an earlier-pair map for any original-index witness when quadratic space fits. Use pair frequencies for independent-array counts. Keep enumeration as an oracle. A contiguous subarray task is different: sorting destroys adjacency. A target alone does not say whether positions or values are counted.

## Edge cases and mistakes

- Empty, length 1..3 and null have explicit different outcomes.
- Five equal values produce one value answer. Four equal values are legal.
- Reset b duplicate handling for each a; start left after b and require left<right.
- Widen before addition. Record comparison uses Integer.compare, not overflowing subtraction.
- Do not confuse sorted-copy positions with original indices.
- A set loses pair multiplicity; an unrestricted pair map may reuse indices.
- Count clone, tree and output costs instead of copying an in-place tutorial's space label.

## Run, test and practise

```sh
mvn -pl 04-arrays -am test
java -cp 04-arrays/target/classes atlas.arrays.FourSumDemo
```

[Tests](../src/test/java/atlas/arrays/FourSumsTest.java) compare 1287 five-value multisets through length 8 across 17 targets with an independent oracle, plus 1400 seeded unsorted full-int cases. Another 1200 cases compare independent-array counts with role loops. Tests cover official examples/maxima, duplicate anchors, extreme targets, overflow traps, nulls, immutable output, unchanged inputs and checked adapter narrowing. These are local tests, not online acceptance claims.

Both selected official problems are free Medium. [18. 4Sum](../../problem-sets/four-sum-unique-values.md) directly exercises the mapped technique. [454. 4Sum II](../../problem-sets/four-array-zero-counts.md) contrasts tuple counting. [CSES Sum of Four Values](https://cses.fi/problemset/task/1642/) needs any original-index witness, n<=1000 and a 1 second limit. The quadratic comparison is the suitable direction, not a guarantee that cubic all-output search meets that limit. CSES gives no difficulty label here.

## Revision and interview questions

State the answer contract, a<b<left<right, exclusion inequalities, duplicate rules, cast location and ownership costs before coding.

1. Why can left move with negative values? Sorted order bounds every remaining partner, regardless of sign.
2. Why b>a+1? The first b may need to equal a; only later equal b values repeat work.
3. Why one earlier pair per sum? Every stored representative is disjoint from c,d and supplies the same sum.
4. Why not all answers from that representative? Equal sums can hide different value pairs.
5. Why may all four role indices be 0? Independent arrays are different input roles.
6. Where can pair hashing become quartic? In cross-products of large equal-sum buckets.

[Pattern guide](../../patterns/two-anchors-pair-frontier.md) | [Arrays](../README.md) | [root](../../README.md) | source ledger
