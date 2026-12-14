# Subarray Sum Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

These are my own ordered practice notes, not a record of attempts. The statements, examples and limits come from the official pages read for this lesson: [1524](https://leetcode.com/problems/number-of-sub-arrays-with-odd-sum/) (Medium), [1546](https://leetcode.com/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/) (Medium) and [1477](https://leetcode.com/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/) (Medium). All three were free to read when I checked, and none of them was used in this repository before this row.

Subarray Sum Equals K (560) is the plain form of this row. It already has its own lesson in the earlier [Subarray Sum Equals K note of the Hashing chapter](../../08-hashing/notes/07-subarray-sum-equals-k.md) and its own problem page, so it is not repeated here. The same goes for Binary Subarrays With Sum (930) and Count Number of Nice Subarrays (1248), which appear in the Sliding Window chapter, and Number of Submatrices That Sum to Target (1074), which appears in the 2D subarray pages of the Arrays chapter.

Be aware of three limits. First, no Easy and no Hard problem is selected here, so the set is all Medium. Second, 1524 keeps no map at all, because only the parity of a prefix matters, so two counters replace it. Third, 1546 and 1477 keep earlier prefixes to choose among subarrays, not to count all of them. The saved official data also has no Java method template, so the method names are my own choice.

![Diagram: Subarray Sum Practice](../diagrams/subarray-sum-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1524: parity counters"] --> B
 B["1546: a set cleared after each pick"] --> C
 C["1477: latest index plus a best array"] --> D
 D["One idea: a prefix sum and earlier states"]
```

</details>

[Editable diagram](../diagrams/subarray-sum-practice.mmd).

## Easy

No Easy problem is selected in this lesson.

## Medium

### 1524 Number of Sub-arrays With Odd Sum (Medium)

Official 1524: given an array of integers `arr`, return the number of subarrays with an odd sum. Since the answer can be very large, return it modulo 10^9 + 7. Official limits: `1 <= arr.length <= 10^5` and `1 <= arr[i] <= 100`. Examples: `[1,3,5]` answers 4, `[2,4,6]` answers 0 and `[1,2,3,4,5,6,7]` answers 16.

<details>
<summary>Hint 1</summary>

Only the parity of a subarray sum matters. When is the difference of two prefix sums odd?
</details>

<details>
<summary>Hint 2</summary>

A subarray sum is odd exactly when its two prefix sums have different parity. Count even and odd prefixes seen so far.
</details>

<details>
<summary>Hint 3</summary>

Start the even counter at 1 for the empty prefix. At each step add the counter of the other parity, then raise the counter of the current parity. Keep a long count and take the modulus at the end.
</details>

### 1546 Maximum Number of Non-Overlapping Subarrays With Sum Equals Target (Medium)

Official 1546: given an array `nums` and an integer `target`, return the maximum number of non-empty non-overlapping subarrays such that the sum of values in each subarray is equal to target. Official limits: `1 <= nums.length <= 10^5`, `-10^4 <= nums[i] <= 10^4` and `0 <= target <= 10^6`. Examples: `[1,1,1,1,1]` with target 2 answers 2 and `[-1,3,5,1,4,2,-9]` with target 6 answers 2.

<details>
<summary>Hint 1</summary>

Which matching subarray should you take first, the one that ends earliest or the one that ends latest?
</details>

<details>
<summary>Hint 2</summary>

Taking a match as soon as it ends leaves the most room. A set of the prefixes seen since the last pick finds each match.
</details>

<details>
<summary>Hint 3</summary>

Seed the set with 0. When prefix minus target is in the set, count a pick, clear the set, and record the current prefix.
</details>

### 1477 Find Two Non-overlapping Sub-arrays Each With Target Sum (Medium)

Official 1477: given an array of integers `arr` and an integer `target`, find two non-overlapping sub-arrays of `arr` each with a sum equal to target; there can be multiple answers, so find one where the sum of the lengths of the two sub-arrays is minimum. Return the minimum sum of the lengths of the two required sub-arrays, or -1 if you cannot find such two sub-arrays. Official limits: `1 <= arr.length <= 10^5`, `1 <= arr[i] <= 1000` and `1 <= target <= 10^8`. Examples: `[3,2,2,4,3]` with target 3 answers 2, `[7,3,4,7]` with target 7 answers 2 and `[4,3,2,6,2,3,4]` with target 6 answers -1.

<details>
<summary>Hint 1</summary>

For a fixed end, the shortest matching subarray starts at the latest boundary with the right prefix. What tells you the best subarray that lies before it?
</details>

<details>
<summary>Hint 2</summary>

Keep the latest index of each prefix, and an array with the shortest match found inside each prefix length.
</details>

<details>
<summary>Hint 3</summary>

Map each prefix to its latest boundary. best[i] is the smaller of best[i-1] and the length of the match ending at i. Pair each match from j to i with best[j].
</details>

## Hard

No Hard problem is selected in this lesson.

## Order

Do 1524 first, where the map shrinks to two counters. Then 1546, where a set of prefixes is cleared after each pick. Do 1477 last: it keeps the latest index of each prefix and an array of best values, which is the fullest form of the pattern in this set.
