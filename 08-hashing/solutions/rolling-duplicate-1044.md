# 1044. Longest Duplicate Substring

[Hashing](../README.md) | [Repository](../../README.md)

[Official problem](https://leetcode.com/problems/longest-duplicate-substring/), Hard. Return any longest substring appearing at least twice, allowing overlap. If none exists, return the empty string. The official input has 2 through 30000 lowercase letters. The Java method is longestDupSubstring(String s).

## Start with the exact question

For each pair of starts, compare units until they differ or the later suffix ends. The largest common-prefix length gives a duplicate. Enumerating O(n^2) pairs and reading up to n units costs O(n^3) worst-case time with O(1) working state. A suffix structure is a stronger alternative when worst-case guarantees matter, but this row teaches a verified hashing predicate.

Define exists(L): there are two equal substrings of length L. If it is true for L, their prefixes prove it true for every smaller nonnegative length. If false, a longer duplicate cannot exist. This monotonicity supports binary search over length. It is the actual equality predicate that must be monotone, not an unverified heuristic that might lie on collisions.

![Diagram: 1044. Longest Duplicate Substring](../diagrams/rolling-duplicate-1044.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose middle length L"] --> B["Scan all length-L fingerprints"]
 B --> C["For each bucket: verify all earlier candidates"]
 C --> D{"Actual duplicate found?"}
 D -->|Yes| E["Save witness; search larger lengths"]
 D -->|No| F["Search smaller lengths"]
 E --> G["Stop when length interval is empty"]
 F --> G
```

</details>

[Editable source](../diagrams/rolling-duplicate-1044.mmd).

## Build one profile, then test a length

Precompute high-power-first prefix residues and powers once. For a chosen length L, scan every window start. Compute its fingerprint in O(1), then retrieve the bucket of earlier starts sharing that value. Compare actual units with each candidate. Return a start only when all L units agree. Otherwise retain the new start in the bucket.

Every colliding start must stay available. Keeping only the first representative loses a later duplicate of another colliding string. Replacing the first representative loses a later duplicate of the original. A list of all candidates preserves both possibilities. Overlap is allowed because a stored earlier start may be closer than L units.

The native class has a package-local parameterized helper so tests can force collisions with base 1/modulus 2. The public entry point uses the fixed production parameters. No random failure-probability claim is made.

## Ordinary judge class

The complete [native source](../judge/longest-duplicate-1044/Solution.java) compiles independently. Its exact package/class adapter supports collision tests. Null is rejected. Empty and single-unit extensions return an empty string, though the official domain starts at 2.

```java
class Solution {
    public String longestDupSubstring(String s) {
        return longest(s, 65_537L, 1_000_000_007L);
    }
    // Package-local parameters make deliberate fingerprint collisions testable.
    String longest(String s, long base, long mod) {
        java.util.Objects.requireNonNull(s, "s");
        if (base < 1 || base >= mod || mod > 1_000_000_009L) {
            throw new IllegalArgumentException("hash parameters");
        }
        int n = s.length();
        long[] prefix = new long[n + 1], power = new long[n + 1];
        power[0] = 1;
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = (prefix[i] * base + s.charAt(i) + 1L) % mod;
            power[i + 1] = power[i] * base % mod;
        }
        int low = 1, high = n - 1, bestStart = 0, bestLength = 0;
        while (low <= high) {
            int length = low + (high - low) / 2;
            int start = duplicate(s, length, prefix, power, mod);
            if (start == -1) high = length - 1;
            else {
                bestStart = start; bestLength = length;
                low = length + 1;
            }
        }
        return s.substring(bestStart, bestStart + bestLength);
    }
    private int duplicate(String s, int length, long[] prefix, long[] power, long mod) {
        java.util.HashMap<Long, java.util.ArrayList<Integer>> buckets = new java.util.HashMap<>();
        for (int start = 0; start <= s.length() - length; start++) {
            long key = (prefix[start + length] - prefix[start] * power[length] % mod + mod) % mod;
            java.util.ArrayList<Integer> earlier = buckets.get(key);
            if (earlier == null) {
                earlier = new java.util.ArrayList<>();
                buckets.put(key, earlier);
            } else {
                for (int other : earlier) {
                    int matched = 0;
                    while (matched < length && s.charAt(start + matched) == s.charAt(other + matched)) matched++;
                    if (matched == length) return start;
                }
            }
            // A rejected collision cannot replace or erase an earlier candidate.
            earlier.add(start);
        }
        return -1;
    }
}
```

## Dry run on banana

Binary search begins with low 1, high 5 and length 3. Starts 1 and 3 both contain `ana`, so the exact predicate succeeds. Save a length 3 answer and search lengths 4 through 5. Testing length 4 finds no duplicate, so high becomes 3 and the search ends. `ana` is returned. The two occurrences overlap at index 3, which is valid.

With `abcd`, every positive-length predicate tested is false and bestLength stays 0. The returned empty substring is correct. With all a letters, the result length is n-1 rather than n because a length-n window has only one possible start.

## Correctness of buckets

Before processing start i for fixed length L, each bucket contains every earlier start with that fingerprint, unless an actual duplicate has already ended the predicate. If the new window equals an earlier one, their hashes agree and that earlier start is still in the bucket. Exact comparison finds a real duplicate. If the predicate returns a start, its text was compared against an earlier start and matched at every unit. Thus no false duplicate is accepted and no real duplicate is missed.

Binary search maintains a saved valid answer and discards only lengths ruled out by monotonicity. A successful L allows searching larger lengths; a failed L rules out every larger one. Termination occurs because low rises or high falls. The saved answer has maximum feasible length.

## Runtime, including collision work

Preprocessing costs O(n). There are O(log n) length tests. For one tested L, let Q_L be the number of earlier candidates actually compared and let V_L be the total number of unit comparisons they perform. Prefix extraction costs O(n), candidate traversal costs O(Q_L), and exact verification costs O(V_L), with V_L <= L\*Q_L. Under ordinary amortized hash-map access, a test costs O(n+Q_L+V_L).

Without many fingerprint collisions, a length test often does near-linear work, plus successful verification. But fixed constants provide no universal probability guarantee. In the worst case Q_L can be O(n^2) and each comparison O(L), giving a conservative O(n^3 log n) upper bound over all length tests. HashMap access has its own distribution and implementation costs; that optimistic access model is not a deterministic string-algorithm bound.

The prefix and power arrays retain O(n) values. One predicate retains at most O(n) earlier indices and buckets. Tests run sequentially, so live working storage is O(n), not O(n log n), apart from allocator/GC behavior. The returned substring contains O(bestLength) copied units in the relevant Java 17 implementation; count output separately. No substring is copied for each rejected candidate.

A suffix array or suffix automaton avoids depending on a rolling fingerprint filter and can offer stronger bounds under its own construction/alphabet model. Those later source topics remain separate, not completed by this solution.

## Mistakes and revision

Do not return on fingerprint equality, retain only one candidate, forbid overlaps or reuse buckets across different lengths. Do not call the result unconditionally O(n log n). Binary search on length needs the exact monotone existence claim, not lexicographic ordering of substrings.

Local tests compare returned length with a brute optimum and verify the returned text occurs twice. They do not demand one arbitrary tie answer. Forced small-modulus tests exercise collision lists. The [hints](../problem-sets/rolling-hash-practice.md), [prefix proof](../patterns/polynomial-prefix-fingerprints.md) and [comparison](../comparisons/fingerprints-versus-exact-encoding.md) explain the pieces separately.
