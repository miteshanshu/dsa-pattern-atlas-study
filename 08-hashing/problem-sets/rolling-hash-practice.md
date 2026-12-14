# Rolling hash practice

[Hashing](../README.md) | [Repository](../../README.md)

Work through one equality contract at a time. The first problem uses a lossy fingerprint with exact verification. The second retains a complete finite-domain encoding. The third composes an exact duplicate predicate with binary search. All official statements, difficulties and Java starters were checked. These local implementations do not claim online acceptance.

![Diagram: Rolling hash practice](../diagrams/rolling-hash-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["28: fixed-width text search"] --> B["Verify units before earliest return"]
 C["187: ten DNA letters"] --> D["Keep all 20 bits; emit once"]
 E["1044: longest duplicate"] --> F["Binary search exact existence"]
 B ~~~ C
 D ~~~ E
```

</details>

[Editable source](../diagrams/rolling-hash-practice.mmd).

## Easy 28, earliest verified match

[Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) asks for the first matching start. Fixed width suggests rolling state. Exactness and earliest order are independent requirements. Try direct comparison first, then remove repeated fingerprint recomputation.

<details>
<summary>Hint 1, choose the window</summary>

Every candidate has needle.length units. Slide that fixed width across the text in increasing start order. A longer needle has no candidate window.

</details>

<details>
<summary>Hint 2, preserve the polynomial</summary>

Remove the outgoing unit at its highest power, shift the remainder by the base and append the incoming unit. Normalize subtraction before continuing.

</details>

<details>
<summary>Hint 3, reject false agreement</summary>

Compare actual units whenever fingerprints agree. Return only after every unit matches. Force a small-modulus collision in tests. Verification affects time even when returned answers stay exact.

</details>

Read the [separate 28 solution](../solutions/rolling-first-28.md) after deriving the invariant. Compare KMP when a linear worst-case requirement is explicit.

## Medium 187, repeat a fixed DNA word

[Repeated DNA Sequences](https://leetcode.com/problems/repeated-dna-sequences/) asks for distinct ten-letter words appearing more than once. The alphabet has four symbols. Incremental state fits, but a complete 20 bit encoding can avoid fingerprint collisions entirely.

<details>
<summary>Hint 1, count possible words</summary>

There are four choices at each of ten positions. How many bits retain every possible word without compression?

</details>

<details>
<summary>Hint 2, discard only older letters</summary>

Use two bits per letter. Shift left by two, append the digit and keep the lowest twenty bits. Do not record anything before ten letters have been read.

</details>

<details>
<summary>Hint 3, emit each repeated word once</summary>

Keep unseen, seen-once and already-reported states. Append only when moving from seen-once to reported. Saturate the state instead of letting a byte counter wrap.

</details>

The [187 solution](../solutions/rolling-dna-187.md) proves injectivity and accounts for the fixed million-entry byte table. State why that proof does not apply to arbitrary-width strings.

## Hard 1044, longest actual duplicate

[Longest Duplicate Substring](https://leetcode.com/problems/longest-duplicate-substring/) allows overlapping occurrences and any longest answer. First derive an exact fixed-length existence predicate. Then prove its monotonicity before using binary search.

<details>
<summary>Hint 1, search the length</summary>

A duplicate of length L contains duplicates of every smaller length as prefixes. A failed exact existence test rules out all larger lengths.

</details>

<details>
<summary>Hint 2, retain collision candidates</summary>

Use prefix fingerprints to group starts for one tested length. Keep every earlier start in a bucket. One arbitrary representative can hide a real duplicate of a discarded colliding substring.

</details>

<details>
<summary>Hint 3, verify the predicate</summary>

Compare actual units against each earlier candidate until one matches. Save a valid start and length on success, then search larger lengths. On failure search smaller lengths. Count collision verification work instead of assuming the whole method is linear per test.

</details>

The [1044 solution](../solutions/rolling-duplicate-1044.md) includes complete native Java, correctness and candidate-sensitive complexity. Test returned optimum length and actual repetition rather than one chosen tie string.

## Revision exercise

Explain why hash 0 need not mean empty, why fixed double hashing is not proof of equality, why DNA leading zeros are safe only at fixed width and why overlap matters in banana. Use the [ledger](../worked-examples/rolling-banana-ledger.md), [main note](../notes/17-rolling-hash.md) and [comparison](../comparisons/fingerprints-versus-exact-encoding.md) to check your reasoning.
