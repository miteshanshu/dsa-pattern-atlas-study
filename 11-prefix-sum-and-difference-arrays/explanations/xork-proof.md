# Why the prefix XOR map answers every count

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

This page proves the claims the [lesson](../notes/11-subarray-xor-equals-k.md) makes: the lookup value, the seed, the order of counting and recording, and the two mask problems.

## The boundary identity

XOR is associative and commutative, every value is its own inverse (`x ^ x = 0`), and `0` is the identity (`x ^ 0 = x`). Write `pre[j]` for the XOR of the first `j` values, with `pre[0] = 0`. For any `l <= r`, the XOR of the run `l..r - 1` is `pre[r] ^ pre[l]`: both sides are the XOR of the run values, because the shared prefix `0..l - 1` appears in `pre[r]` and cancels when the two boundaries meet. The run XORs to `k` exactly when `pre[r] ^ pre[l] = k`, and XORing both sides with `pre[r]` gives `pre[l] = pre[r] ^ k`. The target is part of the lookup; that is the whole difference from the zero-XOR count.

## The invariant

The loop holds one claim true at every step: the map holds, for each prefix value, how many times it appeared among the boundaries `pre[0] .. pre[r - 1]`. It starts true with the seed `0: 1`, the one boundary before the array. Each step folds `arr[r - 1]` into the running value, asks for the count of `pre[r] ^ k`, and adds it. Every matching earlier boundary closes exactly one run that ends at `r - 1` and XORs to `k`, and no other run ends there with that right boundary uncounted, because a run is fixed by its two boundaries. Only then is `pre[r]` recorded, so the invariant holds for the next step and no boundary ever pairs with itself.

![Diagram: Prefix XOR map invariant](../diagrams/xork-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map holds the earlier prefix XORs"] --> B
 B["Boundary needed = pre ^ k"] --> C
 C["Each match closes one run with XOR k"] --> D
 D["No boundary pairs with itself"]
```

</details>


## Why the mask problems are the same shape

In problem 1915 the state is a ten-bit mask where bit `b` is the parity of letter `b`. Folding a letter XORs its bit into the mask, so the mask is a prefix XOR whose alphabet is bits. A run has every count even exactly when its two boundaries carry the same mask, and it has exactly one odd count exactly when the two masks differ in one bit, because one more occurrence of one letter flips exactly one parity. The count at each step is the frequency of the same mask plus the frequencies of the ten one-bit neighbours. The same invariant applies: the map holds earlier masks only, and the count comes before the record.

In problem 1371 the state is a five-bit mask over the vowels, and the question is the longest run with every vowel even, which is the longest run whose two boundaries carry the same mask. The longest run that ends at position `i` starts right after the earliest boundary with the same mask, so the map stores the first position of each mask, seeded with mask `0` at position `-1`, and a stored position is never overwritten. The best answer is `i - first` over all steps.

## Why the totals fit

The number of subarrays of an array of length `n` is `n(n + 1) / 2`, about five times ten to the ninth for the largest official string of problem 1915, so the counts are `long`. The masks and prefix values stay in `int`, because XOR never carries.

## Where this is checked

The class [SubarrayXorK](../src/main/java/atlas/xorequalsk/SubarrayXorK.java) is checked against direct walks on 3000 random inputs per method, on empty and null inputs, and on full-length inputs whose totals are computable by hand. The [ledger](../worked-examples/xork-ledger.md) traces the sample.
