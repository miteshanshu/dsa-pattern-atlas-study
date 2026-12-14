# Why prefix XORs answer every range query

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

This page proves the claims of the [lesson](../notes/10-prefix-xor.md): one stored array of running XORs answers any range query in one cancellation, and the triplet count follows from equal boundaries.

## The algebra that drives it

XOR is associative and commutative, every value is its own inverse (`x ^ x = 0`), and 0 is the identity (`x ^ 0 = x`). Write `pre[j]` for the XOR of the first `j` values, with `pre[0] = 0`. Then for any `l <= r`:

`pre[r + 1] = arr[l] ^ arr[l + 1] ^ ... ^ arr[r] ^ pre[l]`

because both sides are the XOR of the first `r + 1` values, grouped differently. XOR-ing both sides with `pre[l]` cancels it on the right and gives:

`arr[l] ^ ... ^ arr[r] = pre[r + 1] ^ pre[l]`.

One lookup per boundary and one XOR answer the query. Unlike the additive prefix sums of the earlier lessons, the inverse operator is XOR itself: there is no subtraction, no sign, and no overflow, because XOR works bit by bit and never carries.

## The invariant

The build loop keeps one claim true at every step:

> After folding in `arr[i]`, the running value is the XOR of the first `i + 1` values.

It starts true with the empty prefix 0, and each step XORs one more value into a value that already covered all the earlier ones. The stored array writes that running value after each step, so `pre[j]` holds the XOR of the first `j` values for every `j`.

## Equal halves become equal boundaries

Problem 1442 asks for triplets `i < j <= k` with `a = arr[i..j-1]` and `b = arr[j..k]` equal in XOR. The claim:

`a == b` if and only if `a ^ b == 0` if and only if the XOR of `arr[i..k]` is 0 if and only if `pre[i] == pre[k + 1]`.

The first step is `x ^ x = 0`. The second is associativity: `a ^ b` is the XOR of the whole run. The third is the range formula above. So the good triplets are exactly the splits of runs whose two boundaries carry equal prefix XORs.

## Why the count is a sum over boundaries

Fix a run `i..k` whose boundaries match. The split `j` can sit anywhere in `i + 1 .. k`, giving `k - i` choices, one short of the run length. The walk keeps, for each prefix value, how many boundaries carried it and the sum of their positions. At boundary `r`, every earlier equal boundary `l` closes a run of length `r - l`, contributing `r - l - 1` triplets. Summed over the `c` earlier boundaries with position sum `S`, that is `c * (r - 1) - S`, which the loop adds in one step. The count comes before the record, so no boundary pairs with itself.

## Why nothing is missed and nothing is double counted

Every good triplet has exactly one outer run `i..k`, and that run is counted exactly once, at the step of its right boundary, with its split counted among the `k - i` choices. Every counted pair of boundaries closes a zero-XOR run, and each counted split of it is a good triplet by the equivalence above. The total fits an `int` for the official constraints, and the code keeps it in a `long` until the cast.

![Diagram: the invariant](../diagrams/prefixxor-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Running XOR covers values 0..j-1"] --> B
 B["Fold one more value"] --> C
 C["pre[r+1] ^ pre[l] = run XOR"] --> D
 D["Equal halves mean run XOR 0"] --> E
 E["Equal boundaries, count before record"]
```

</details>

[Editable diagram](../diagrams/prefixxor-invariant.mmd).

## Where this is checked

The class [PrefixXor](../src/main/java/atlas/prefixxor/PrefixXor.java) is checked against direct oracles on 3000 random query batches and 3000 random arrays, on empty and null inputs, on values at 10^9, and on all-equal arrays up to the official limit of 300. The [ledger](../worked-examples/prefixxor-ledger.md) walks the sample by hand.
