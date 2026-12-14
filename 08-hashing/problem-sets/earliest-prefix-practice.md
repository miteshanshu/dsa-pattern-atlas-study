# Earliest-prefix practice

[Hashing](../README.md) | [Repository](../../README.md) | Source coverage

![Diagram: Earliest-prefix practice](../diagrams/earliest-prefix-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["724 Pivot Index<br/>Strict sides from prepared total"]
 B["525 Contiguous Array<br/>First boundary for each balance"]
 C["1542 Awesome Substring<br/>First boundary for each parity mask"]
 A ~~~ B
 B ~~~ C
```

</details>

These exercises separate a boundary equation from the information remembered for each state. Easy 724 is a prefix-sum warm-up, not an earliest-map problem. Medium 525 uses the same-state earliest-boundary rule. Hard 1542 keeps that rule while changing compatibility to a finite family of parity states. Their complete statements, difficulty, free access and ordinary Java starters were checked on 26 November 2026.

## Easy, Find Pivot Index, 724

[Official statement](https://leetcode.com/problems/find-pivot-index/). Return the leftmost index whose strictly-left and strictly-right sums agree. Length is 1 through 10000 and values are-1000 through 1000. The candidate itself belongs to neither side.

First write both strict ranges. Next prepare the total and keep the current left sum. Finally derive right=total-left-current and compare before extending left. Forward scan order supplies the leftmost answer. No map is required. The [preserved original guide](../../problem-sets/find-pivot-index.md) proves the baseline and optimized method, traces all states and supplies checked Java.

The new [native 724](../native/earliest-pivot-724/Solution.java) makes the packaging self-contained with public int pivotIndex(int [] nums). It uses long arithmetic for arbitrary-int helper inputs. Empty returns-1, null is rejected and input stays unchanged. Official examples return 3,-1, 0. This is prefix accounting, not a longest-range answer.

## Medium, Contiguous Array, 525

[Official statement](https://leetcode.com/problems/contiguous-array/). Given 1 through 100000 binary values, return the maximum length with equal zero and one counts. The official examples return 2 for [0, 1], 2 for [0, 1, 0] and 6 for [0, 1, 1, 1, 1, 1, 0, 0, 0].

First ask for a quantity that is zero exactly when the two counts agree. Then interpret zero as-1 and one as+1 without changing input. Finally remember the earliest boundary for each balance. Equal boundary balances cancel to a zero-sum interior; earliest gives the longest such interior.

The [preserved complete solution](../../problem-sets/contiguous-array.md) already explains direct enumeration, the transformed-state proof, trace, costs and compiled class. The new [native 525](../native/earliest-balance-525/Solution.java) independently compiles with public int findMaxLength(int [] nums). Null and nonbinary values are rejected. Empty returns 0 as an explicit helper extension. Query before putIfAbsent and never replace an earlier balance.

The map scan is expected O(n) with suitable hash dispersion and O(n) extra storage. The binary validation adds another linear pass. A dense balance table is possible with a proved allocation bound, but the native implementation here uses a HashMap.

## Hard, Find Longest Awesome Substring, 1542

[Official statement](https://leetcode.com/problems/find-longest-awesome-substring/). Given 1 through 100000 digits, return the longest nonempty substring whose characters can be rearranged into a palindrome. The original positions must remain a contiguous substring. Only rearrangement within the selected substring is allowed.

First ask what parity of character counts permits a palindrome. Next represent the ten digit parities by ten bits. Finally compare each current prefix mask with the same mask and masks differing at one bit. Retain the earliest boundary for each of the 1024 possible masks.

The [new full solution](../solutions/longest-awesome-1542.md) derives the condition, proves earliest-state dominance, compares direct counting with the finite table, gives a trace and includes the complete self-contained Java. This exercise changes the state algebra; it does not complete the later XOR source row. Official examples return 5 for 3242415, 1 for 12345678 and 6 for 213123.

## Verification and selection

New JUnit tests compare 724 against direct BigInteger side sums, 525 against separately counted zero/one ranges and 1542 against direct digit-frequency ranges. Large official boundaries, validation failures, input preservation and repeated states are included. Native classes are compiled separately too; no online submission is claimed.

Use the [comparison](../comparisons/prefix-first-last-and-frequency.md) when the question changes from length to count. Use the [main exact-sum note](../notes/08-longest-subarray-with-sum-k.md) when values are arbitrary signed integers. Do not select a ten-bit table for unrestricted sum keys or claim the pivot warm-up needs a map.
