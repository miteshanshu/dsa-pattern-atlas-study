# Subarray XOR Equals K

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one question

Take the array `4 2 2 6 4`. How many subarrays XOR to exactly `6`? A direct walk tries every start and end, keeps a running XOR, and counts a match whenever the run equals `6`. That walk looks at every pair of boundaries, so its cost grows with the square of the length. The previous lesson, [Prefix XOR](10-prefix-xor.md), kept the running XOR of the walk in a stored prefix so any range question falls out of two boundaries. This row asks a counting question, and a stored array alone does not answer it: for each right boundary you would still scan every earlier boundary.

The counting shape keeps a map instead. Write `pre[j]` for the XOR of the first `j` values, with `pre[0] = 0`. A run from `l` to `r - 1` has XOR `pre[r] ^ pre[l]`, because the shared prefix cancels. That run XORs to `k` exactly when `pre[l] = pre[r] ^ k`: XOR both sides by `pre[r]`. So at each new boundary the only question is how many earlier boundaries carry the value `pre ^ k`, and a frequency map answers it in one lookup. The map starts with prefix `0` seen once, so runs that begin at the start of the array are counted too. The sample answers `4`: the runs `4 2`, `2 2 6`, `6`, and the whole array.

## What the task asks

The PDF row is Subarray XOR Equals K, and it names the technique Prefix XOR + HashMap. The exact count form over integers already has an official home in the hashing chapter: [Subarray XOR Equals K](../../08-hashing/notes/09-subarray-xor-equals-k.md) counts zero-XOR runs in problem 2588 there, and its guide [earlier XOR frequency contract](../../08-hashing/patterns/earlier-xor-frequency-contract.md) is reviewed for that row. This lesson builds the same shape inside the prefix chapter with its own tested template, then turns the same idea on three fresh problems.

- Problem 1915 asks for the number of substrings in which at most one letter appears an odd number of times. A ten-bit mask is the XOR state: bit `b` flips each time letter `b` appears. Two boundaries with equal masks close a run with every count even, and two boundaries whose masks differ in exactly one bit close a run with exactly one odd count. The count is the frequency of the same mask plus the frequencies of the ten one-bit neighbours.
- Problem 1371 asks for the longest substring in which every vowel appears an even number of times. A five-bit mask tracks vowel parity, and the longest run ends as far back as possible, so the map keeps the first position of each mask and never updates it.
- Problem 1829 answers one query per removal: for the current array, find the value below `2^maximumBit` that maximizes the XOR of the array with that value. The best target is the full mask, the answer is `total ^ mask`, and removing the last value needs no rescan, because XOR is its own inverse: fold the removed value out of the running total.

![Diagram: Subarray XOR Equals K](../diagrams/11-subarray-xor-equals-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pre[0] = 0, map holds 0 once"] --> B
 B["Fold each value into the running XOR"] --> C
 C["Look up pre ^ k among earlier boundaries"] --> D
 D["Add how often it appeared"] --> E
 E["Count comes before the record"]
```

</details>


## Cost

The count of runs with XOR `k` is one pass, O(n) time and O(n) space for the map. Problem 1915 is one pass with ten neighbour lookups per step, O(n) time and O(1) extra space beyond the bounded mask map. Problem 1371 is one pass with a bounded map. Problem 1829 is one pass to build the total and one value of work per query. The direct walks against which the tests check the class are quadratic, and the practice page sets the two shapes next to each other.

## Mistakes worth naming

- Looking up `pre` instead of `pre ^ k`. Equal boundaries count zero-XOR runs; the target shifts the lookup.
- Recording the boundary before counting it. The count must come first, or a boundary pairs with itself and zero-length runs sneak in.
- Forgetting the seed `0: 1`. Without it, runs that start at the start of the array are never counted.
- In problem 1915, counting only equal masks. The ten one-bit neighbours are exactly the runs with one odd count, and they are most of the answer.
- In problem 1371, updating the stored position of a mask. The longest run needs the earliest position, so the first write wins.
- In problem 1829, rebuilding the total from scratch after every removal. That turns a linear answer into a quadratic one.
- Using `int` for the count. A string of length 100,000 has about five billion wonderful substrings, so the count is a `long`.

## Recognizing it in a problem

The count or best length of contiguous runs whose XOR hits a target is this idea. So is any parity question over a small alphabet: the parity mask is a prefix XOR in disguise, and "at most one odd" is a target set of eleven masks. When the operator is AND or OR, cancellation does not exist and this shape does not apply; problem 2871 asks for AND and answers differently.

## Habits that keep it correct

Write the boundary identity before the code: run XOR = `pre[r] ^ pre[l]`, so the needed boundary is `pre[r] ^ k`. Seed the map with prefix `0` at position 0 (or `-1` for lengths). Count before recording. Keep the first position when the question is longest, and how many when the question is a count. Test the class against a direct walk on small random inputs, and test the standalone classes against both.

## Questions to answer before moving on

1. Why is the needed boundary `pre ^ k` and not `pre - k`?
2. Why does the count come before the record?
3. In problem 1915, why do the ten one-bit neighbours cover exactly the runs with one odd count?
4. In problem 1371, why does the first write win?
5. In problem 1829, why is `total ^ mask` always the best answer?

## Where to go next

The [proof page](../explanations/xork-proof.md) turns these claims into an invariant. The [contract page](../explanations/xork-contract.md) fixes the input rules. The [comparison](../comparisons/xork-versus-walks.md) sets the map against direct walks. The [worked ledger](../worked-examples/xork-ledger.md) follows the sample step by step. The [practice set](../problem-sets/xork-practice.md) lists three problems, and the solutions are [1915](../solutions/wonderful-substrings-1915.md), [1371](../solutions/even-vowels-1371.md) and [1829](../solutions/max-xor-queries-1829.md). The reusable pattern is [Prefix XOR + HashMap](../../patterns/prefix-xor-hashmap.md).
