# Maximum Subarray

[Official problem](https://leetcode.com/problems/maximum-subarray/description/), Medium, public/internal 53. The full statement, all three examples, constraints and exact Java entry were checked from the official response. Java expects an ordinary instance method `int maxSubArray(int[] nums)`.

## Restating the contract

Choose a nonempty contiguous part of nums and return its greatest possible sum. You cannot sort first, skip inconvenient positions or return an empty zero result for all-negative input. Official length is one through 100,000, with values between -10,000 and 10,000. Those bounds keep every possible answer inside int. The general range helper instead returns long so it can safely accept arbitrary int-valued arrays.

The official examples return six for `[-2,1,-3,4,-1,2,1,-5,4]`, one for `[1]`, and twenty-three for `[5,4,-1,7,8]`. The last example keeps -1 inside its winning contiguous range. This is a useful check against accidentally solving a subsequence question.

![Diagram: max subarray negative inside](diagrams/max-subarray-negative-inside.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Official example: 5, 4, -1, 7, 8"] --> B["Ending sums: 5,9,8,15,23"]
 B --> C["The negative -1 stays inside the best range"]
 C --> D["Dropping every negative would break contiguity"]
 D --> E["Best range is 0..5, sum 23"]
```

</details>

[Editable diagram source](diagrams/max-subarray-negative-inside.mmd).

## Recognition and increasing hints

A greatest-sum contiguous range can be classified by its final position. Signed values do not give an automatic sliding-window shrink condition. The useful question is what state can summarize all earlier choices without excluding a possible winner.

1. Fix a start, then move the end right while keeping the current range sum. This gives a correct quadratic baseline without rereading every whole range.
2. Fix an end instead. A range ending here either starts here or extends a range ending immediately before it. Which previous sum is enough to keep?
3. Keep the largest nonempty ending sum separately from the largest result anywhere. Start with an actual element, not zero, and decide whether a negative previous sum should be carried.
4. For a second linear approach, write a range sum as the current boundary total minus an earlier total. Keep the smallest eligible earlier total, but evaluate the candidate before inserting the current boundary. For the follow-up, split ranges into left-only, right-only and crossing cases.

Try each hint before reading the corresponding method. Explaining why a discarded state cannot help later is more useful than memorizing a one-line recurrence.

## Rolling endpoint enumeration

For each start, set a long running sum to zero. Advance the end through every legal following position, add that item once and compare the candidate with the best seen. Every nonempty range appears exactly once. This proves correctness directly, with Theta(n squared) time and O(1) peak auxiliary state. The wrapper uses MaximumSegments.byRunningSums and checked int conversion.

A third inner summation would make the direct version cubic. A prefix table can make each candidate sum constant-time, but still leaves quadratic many endpoint pairs and adds O(n) storage. The source note implements both for comparison. They are not suitable maximum-bound submissions merely because their examples are short.

## Kadane's linear scan

Let ending be the largest sum of a nonempty range ending at the previous position. For a new value, the only forms are a singleton or an extension. The strongest extension comes from the greatest previous ending sum because every candidate receives the same new value. A negative ending sum hurts the extension, so restart. Otherwise extend. Compare that new ending sum with the best result anywhere in the processed prefix.

For the first example, ending takes `-2,1,-2,4,3,5,6,1,5`. Best takes `-2,1,1,4,4,5,6,6,6`. The winning helper tuple is `[3,7)` with sum six. The judge returns only six. The final ending value five is not the answer, and best cannot be substituted for ending because its range may finish before the current item.

The loop invariant is that ending represents every range with the current final position up to domination by a greater sum; best represents the strongest range at any processed endpoint. Initialization from the first item excludes empty ranges. Advancing the endpoint covers all possibilities. Time is Theta(n), peak auxiliary state O(1). The range helper's deterministic tie policy preserves earlier starts by extending a zero sum, though this sum-only judge does not request a particular range.

## Minimum earlier prefix

Define P[b] as the sum before exclusive boundary b. Then `[a,b)` has sum P[b]-P[a]. At a fixed b, the greatest difference subtracts the smallest P[a] with a less than b. Keep that minimum and compare the candidate before adding P[b] to the set of eligible earlier totals. On `[-7]`, reversing the order would subtract the current total from itself and invent zero.

The same first example returns six. Signed values are valid because the proof uses exact addition and subtraction, not a monotone window. This scan also takes Theta(n) time and O(1) peak auxiliary space. The complete source note and dedicated prefix guide retain range indices and tie details; the wrapper returns its checked sum.

## Divide-and-conquer follow-up

The official follow-up explicitly asks for another solution based on divide and conquer. Split the nonempty range into two nonempty halves. Every possible answer lies entirely left, entirely right, or crosses the split. Recursively solve the first two cases. A crossing range consists of a nonempty suffix of the left half and a nonempty prefix of the right half, so independently maximize those two pieces and add them.

For `[-2,3,-1 | 4,-5,2]`, the left best is three and right best four. The strongest left suffix is `[3,-1]`, sum two; the strongest right prefix is `[4]`, sum four. Crossing gives six, which beats both internal results. Empty suffixes are not silently admitted into this nonempty crossing calculation.

![Diagram: max subarray crossing](diagrams/max-subarray-crossing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values -2, 3, -1 | 4, -5, 2"] --> B["Left-only best is 3; right-only best is 4"]
 B --> C["Crossing must use a nonempty suffix ending at the left side of the split"]
 C --> D["Best left suffix is 3 plus -1, sum 2"]
 D --> E["Best right prefix is 4; crossing sum is 2 plus 4, or 6"]
 E --> F["Maximum of 3, 4 and 6 is 6, from range 1..4"]
```

</details>

[Editable diagram source](diagrams/max-subarray-crossing.mmd).

A one-element segment returns that element. Each recursive call halves the range and never receives an empty half. At each level the suffix/prefix scans inspect O(n) elements across that level, and there are O(log n) levels. Time is O(n log n), stack O(log n), with no copied subarrays. The two long crossing sums describe disjoint parts of one int array, so their sum stays within the general long bound. This is a different proof structure, not an asymptotic improvement over the linear scans.

## Complete Java and dependencies

```java
package atlas.arrays;

/** Official 53 result shape. Math.toIntExact exposes wider helper results. */
public final class MaximumSubarrayPractice {
  private MaximumSubarrayPractice() {}

  public static int byRunningSums(int[] nums) {
    return Math.toIntExact(MaximumSegments.byRunningSums(nums).sum());
  }

  public static int byKadane(int[] nums) {
    return Math.toIntExact(MaximumSegments.byKadane(nums).sum());
  }

  public static int byMinimumPrefix(int[] nums) {
    return Math.toIntExact(MaximumSegments.byMinimumPrefix(nums).sum());
  }

  public static int byDivideAndConquer(int[] nums) {
    MaximumSegments.requireNonempty(nums);
    return Math.toIntExact(divide(nums, 0, nums.length));
  }

  private static long divide(int[] nums, int from, int to) {
    if (to - from == 1) return nums[from];
    int middle = from + (to - from) / 2;
    long left = divide(nums, from, middle);
    long right = divide(nums, middle, to);
    long sum = 0;
    long suffix = Long.MIN_VALUE;
    for (int i = middle - 1; i >= from; i--) {
      sum += nums[i];
      suffix = Math.max(suffix, sum);
    }
    sum = 0;
    long prefix = Long.MIN_VALUE;
    for (int i = middle; i < to; i++) {
      sum += nums[i];
      prefix = Math.max(prefix, sum);
    }
    return Math.max(Math.max(left, right), suffix + prefix);
  }
}
```

This complete compiled class calls [MaximumSegments](../04-arrays/src/main/java/atlas/arrays/MaximumSegments.java), whose whole implementation appears in the [source note](../04-arrays/notes/12-maximum-subarray-sum.md). Keep that helper dependency with this class. The local ordinary-instance Solution wrappers retain these compiled dependencies explicitly; this page does not claim that the wrapper alone is standalone online submission code.

Math.toIntExact converts only after a long result is obtained. Official bounds fit int. Arbitrary wider helper results throw ArithmeticException rather than truncate when requested through this official-result wrapper. Null and empty arrays are rejected by the helper. The official input already excludes both. None of these algorithms changes the input.

## Edge cases and common mistakes

A singleton is already a legal complete answer. All-negative arrays return the largest element. All-zero arrays still have nonempty answers. A negative number can belong inside the best range, as the third official example shows. A locally weak prefix can be discarded only through the relevant ending-state or prefix-minimum proof, not because its individual current value is negative.

Do not initialize a nonempty best to zero, return ending after the loop, sort values, accumulate int before widening, or treat the divide-and-conquer crossing suffix/prefix as optional empty ranges. Do not call prefix enumeration linear because each difference is constant-time. Those errors change the contract or its cost, even when the first official example happens to pass.

## Checks and revision

Four ordinary-instance dependency-explicit approaches pass all three official examples, twelve local example checks. Independent copied-range BigInteger reduction verifies the practice approaches on 3,279 exhaustive three-value arrays through length seven and 1,000 seeded official-domain arrays. The separate general-helper tests cover 21,844 four-value arrays and 1,200 full-int seeded arrays. Large official shapes exercise Kadane, prefix minimum and divide-and-conquer; intentionally quadratic/cubic baselines are kept to bounded inputs. Narrowing, null/empty and signed extremes are checked. No online submission or acceptance is claimed.

Explain why the best extension can ignore every smaller previous ending sum. Then derive the minimum-prefix view without copying variable names. For the follow-up, prove that left, right and crossing exhaust the possibilities and explain why a crossing maximum is a suffix plus a prefix.

**Why not sum only positives?** That may skip positions, producing a subsequence rather than a subarray.

**Why is the official int result safe but the helper long?** The official numeric bounds cap a possible sum at one billion. The general helper accepts arbitrary int values and can return more than int can hold.

[Source note](../04-arrays/notes/12-maximum-subarray-sum.md) | [Kadane](../patterns/kadane.md) | [Prefix Sum](../patterns/prefix-sum.md) | [Circular practice](maximum-sum-circular-subarray.md)

## Sources

- https://leetcode.com/problems/maximum-subarray/description/
- https://ics.uci.edu/~goodrich/teach/cs161/notes/MaxSubarray.pdf
- https://dl.acm.org/doi/pdf/10.1145/358234.381162
- https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html
