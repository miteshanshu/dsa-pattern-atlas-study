# Naming a Company 2306

[Hashing](../README.md) | [Repository](../../README.md)

## Official contract and recognition

[Official statement](https://leetcode.com/problems/naming-a-company/) | [Ordinary native source](../judge/naming-company-2306/Solution.java)

This Hard problem gives 2..50000 unique lowercase strings, each length 1..10. Pick two distinct ideas and swap their first letters. Both resulting strings must be absent from the original list. Count ordered valid company names. One-character ideas are legal, so the suffix after the first character can be empty.

The useful intersection is not between the full strings. Group by first letter and store suffixes. Two different first-letter groups can swap a suffix only when that suffix is absent from the other group. Shared suffixes are exactly the disallowed choices on each side.

![Diagram: naming company 2306](../diagrams/naming-company-2306.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Buckets by first letter<br/>c:offee d:onuts<br/>t:ime,offee"] --> B["Compare c and t<br/>shared suffix offee"]
 B --> C["Eligible counts<br/>c:1-1=0 t:2-1=1<br/>contribution 0"]
 C --> D["Compare c and d<br/>intersection 0<br/>2*1*1=2"]
 D --> E["Compare d and t<br/>intersection 0<br/>2*1*2=4"]
 E --> F["Total 6 ordered choices"]
```

</details>

[Editable source](../diagrams/naming-company-2306.mmd).

## Baseline and derivation

A baseline checks every ordered pair of original ideas, constructs both swapped strings and tests original membership. Under hashing, it takes expected O(n squared times L) for maximum length L, including string construction, hashing and equality costs. It is too much at 50000 ideas.

For first letters a and b, let their suffix sets be A and B. An idea a+x can swap with b+y exactly when x is not in B and y is not in A. There are |A|-|A intersection B| eligible x choices and |B|-|A intersection B| eligible y choices. The choices are independent, so multiply them. Process each unordered letter pair once, then multiply by 2 for both idea orderings.

Same-first-letter pairs never work because swapping changes nothing. Shared suffixes cannot be used on either side because one swapped name would already exist. Unique input strings ensure each suffix appears at most once in a given first-letter bucket. Different idea pairs produce different ordered names, so this product does not hide a duplicate-count correction.

## Exact native Java

```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
class Solution {
    public long distinctNames(String[] ideas) {
        List<Set<String>> suffixes = new ArrayList<>();
        for (int i = 0; i < 26; i++) suffixes.add(new HashSet<>());
        for (String idea : ideas) suffixes.get(idea.charAt(0) - 'a').add(idea.substring(1));
        long result = 0;
        for (int a = 0; a < 26; a++) {
            for (int b = a + 1; b < 26; b++) {
                Set<String> left = suffixes.get(a), right = suffixes.get(b);
                Set<String> small = left.size() <= right.size() ? left : right;
                Set<String> large = left.size() <= right.size() ? right : left;
                int common = 0;
                for (String suffix : small) if (large.contains(suffix)) common++;
                result += 2L * (left.size() - common) * (right.size() - common);
            }
        }
        return result;
    }
}
```

## Worked example

Ideas coffee, donuts, time, toffee produce c={offee}, d={onuts}, t={ime, offee}. For c, t the intersection is {offee}, leaving 0 and 1 choices, contribution 0. For c, d there is no shared suffix, giving 2\*1\*1=2. For d, t there is no shared suffix, giving 2\*1\*2=4. Total 6. Other letter buckets are empty and contribute 0.

Use `2L` before multiplication. The answer can exceed signed int. The independent 50000 idea stress has disjoint globally unique suffixes across all 26 first-letter groups and a result above Integer.MAX_VALUE. Promoting an already-overflowed int product afterward would be too late.

## Complexity and representation

Let alphabet size be sigma=26, n count ideas and L bound string length. Building detached suffix strings and hashing them costs O(nL) time and storage in a variable-length model. Each bucket's HashSet is freshly built, without deletion or excessive preallocation, so capacity is proportional to its inserted entries plus a small constant.

For each letter pair we scan the smaller bucket and probe the larger. Across all pairs the number of candidate scans is at most O(sigma\*n), with string hashing/equality up to O(L) each under suitable hash dispersion. A conservative expected bound is O(nL + sigma\*nL + sigma squared), with O(nL+n+sigma) storage. With fixed 26 and official L<=10, this is commonly written expected O(n) time/O(n) space. State the bounded-alphabet and bounded-string assumptions rather than erasing them. No result-name strings are enumerated.

## Edge cases, mistakes and validation

Check identical suffixes across different initials, disjoint buckets, several ideas sharing one initial, empty suffixes, and empty or singleton buckets. Do not intersect full ideas, count same-initial pairs, forget one order, multiply into int, or mutate a bucket while counting intersections.

The independent pair-swap oracle checks all 4096 subsets of a 12 idea universe, including one-character strings, and the official 6-name example. A 50000 idea test checks long-count arithmetic. Native source compiles and runs separately. These local checks do not claim online acceptance or a personal solve.

Explain why subtracting the same common count from both groups is valid. Why is each ordered result counted once? Why is a shared suffix invalid even when the complete idea strings differ? Compare [unique intersection 349](intersection-349.md), [prefix intersection 2657](prefix-common-2657.md), [the practice route](../problem-sets/common-elements-practice.md) and [capacity costs](../comparisons/intersection-order-and-capacity.md).
