# Find Longest Awesome Substring, 1542

[Hashing](../README.md) | [Repository](../../README.md) | Source coverage

![Diagram: Find Longest Awesome Substring, 1542](../diagrams/longest-awesome-1542.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input digits 2, 1, 3, 1, 2, 3<br/>Start with empty parity at boundary 0"] --> B["At boundary 4, odd digits are 2 and 3<br/>Earlier state 2 was at boundary 1"]
 B --> C["One-bit difference gives length 3<br/>Substring 1, 3, 1 can be rearranged"]
 C --> D["At boundary 5, only digit 3 is odd<br/>Empty earlier state gives length 5"]
 D --> E["At boundary 6, all counts are even<br/>Equal empty mask gives full length 6"]
```

</details>

[Official statement](https://leetcode.com/problems/find-longest-awesome-substring/), Hard. The input is a digit string of length 1 through 100000. Return the maximum length of a nonempty contiguous substring whose characters can be rearranged into a palindrome. The substring need not already read the same in both directions. The ordinary Java entry is public int longestAwesome(String s).

## Derive the condition before the state

In a palindrome, mirrored positions use pairs of the same character. At most one character may have an unpaired center occurrence. Therefore a multiset can be rearranged into a palindrome exactly when at most one character count is odd. This is sufficient too: place each pair at mirrored positions and put the sole odd leftover, if any, in the center.

A direct baseline chooses every start, extends every end and maintains ten digit counts. After each extension, count how many frequencies are odd and compare length when at most one is odd. Every nonempty substring is checked, proving correctness. There are Theta(n squared) extensions and ten inspected counters per extension, so time is Theta(n squared) for this fixed alphabet. Ten counters use O(1) extra storage.

## Prefix parity and compatible earlier masks

Use one bit per digit, zero through nine. Toggle bit d on reading digit d. The prefix mask tells which digit counts in the prefix are odd. XOR of two boundary masks gives the parities inside their intervening substring, because an even number of toggles cancels.

An acceptable substring therefore connects prefix masks that are equal, or differ in exactly one bit. At each end r, check the current mask and each of its ten one-bit neighbors. These eleven lookups are alternatives for the same end, not successive stages of one substring. Among earlier boundaries for one compatible mask, keep the first. It maximizes distance to every future end.

The key domain has exactly 2^10=1024 values. A direct-address int array avoids a HashMap here. This relies on the fixed ten-digit alphabet. Arbitrary signed prefix sums cannot be treated as 1024 states.

## Online invariant and termination

Before reading item i, parity describes the first i digits. For every previously observed mask, first holds its earliest boundary; unseen states contain -1. Best covers all valid substrings ending no later than i. Seed first [0]=0 because the empty prefix has even counts for every digit.

Read the next digit and toggle its bit. Query all eleven compatible earlier masks. Every accepted substring ending here has one of those starts by the parity condition. For each mask, its earliest boundary is at least as good as later equal-mask starts. Taking the greatest candidate therefore finds the best substring ending here. Compare with prior best, then record the current mask only if new. This restores the invariant. The end advances on every iteration, so after n reads the answer covers every end.

The sentinel-1 is not the empty-prefix boundary. Boundary 0 is a real observed state. Filling every array cell with zero would falsely claim that every parity pattern occurred before input. Do not mix this boundary convention with an element-index seed at -1.

## A complete dry run

For 213123, start mask 0 at boundary 0. Masks are shown as sets of odd-count digits. After 2, state {2}, length 1 comes from the one-bit neighbor empty at 0. After 1, state {1, 2}, the best remains 1. After 3, state {1, 2, 3}, still 1. After 1, state {2, 3}; it differs by digit 3 from the earlier {2} at boundary 1, giving substring 131 of length 3. After 2, state {3}; it differs by digit 3 from empty at 0, giving prefix 21312 of length 5. After 3, state empty matches boundary 0, giving length 6. Every digit occurs twice in 213123, so all six can be rearranged into a palindrome.

For 3242415, the middle 24241 has only digit 1 odd, so length 5 is valid. The entire string has three odd-count digits and is not valid. For 12345678, every multi-character substring has at least two odd counts, so the answer is 1.

## Complete Java 17 native class

```java
import java.util.Arrays;
import java.util.Objects;

class Solution {
    public int longestAwesome(String s) {
        Objects.requireNonNull(s, "s");
        for (int i = 0; i < s.length(); i++) {
            char digit = s.charAt(i);
            if (digit < '0' || digit > '9') throw new IllegalArgumentException("ASCII digits required");
        }
        int[] first = new int[1 << 10];
        Arrays.fill(first, -1);
        first[0] = 0;
        int parity = 0;
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            parity ^= 1 << (s.charAt(i) - '0');
            int end = i + 1;
            if (first[parity] >= 0) best = Math.max(best, end - first[parity]);
            for (int digit = 0; digit < 10; digit++) {
                int start = first[parity ^ (1 << digit)];
                if (start >= 0) best = Math.max(best, end - start);
            }
            if (first[parity] < 0) first[parity] = end;
        }
        return best;
    }
}
```

The [native file](../native/earliest-awesome-1542/Solution.java) compiles independently. The [packaged adapter](../src/main/java/atlas/hashing/nativeadapters/EarliestAwesome1542.java) differs only by package/class naming. Null is rejected. The full string is validated as ASCII digits before processing. Empty returns 0 as a helper extension outside the official nonempty domain. Input strings are never modified.

## Complexity and edge cases

Validation takes O(n). Each character then performs one toggle, eleven constant-time table probes and at most one insertion. Time is Theta(10 n+1024), which is Theta(n) for the fixed alphabet. Auxiliary storage is 1024 ints, O(1) with respect to n. If the alphabet size d varied, the direct table would have 2^d entries and each item would make d+1 probes; that is not a constant independent of d.

The mask always lies 0 through 1023. Boundary distances and best fit int for a Java string length. Any nonempty valid digit string has at least a one-character answer. Repeated digits can give the full length. Ten distinct digits give length 1, but repeating the entire ten-digit block twice gives length 20 because all counts are even.

## Tests, failures and revision

The independent oracle stores actual digit counts for every candidate substring, not prefix masks. Exhaustive ternary-digit strings through length 8, seeded full ten-digit strings and 100000-character boundary inputs test the table result. Tests include every official example, empty, null and invalid trailing characters, including a non-ASCII numeral.

Checking only equal masks loses odd-length answers such as 24241. Recording the latest mask loses longer ranges. Accepting at most one distinct character instead of one odd frequency solves the wrong problem. Sorting the whole input destroys contiguity. A rolling sum cannot express ten separate count parities.

Why eleven states? One equal mask gives zero odd counts; ten one-bit differences give exactly one odd count. Why not two-bit differences? Two odd frequencies cannot both occupy the single center. Why does earliest still apply? For a fixed compatible mask and end, an earlier boundary always gives a longer interval.

[Practice](../problem-sets/earliest-prefix-practice.md) | [First-occurrence proof](../patterns/first-occurrence-dominance.md) | [Exact-sum note](../notes/08-longest-subarray-with-sum-k.md)
