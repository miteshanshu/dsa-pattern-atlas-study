# XOR frequencies, earliest boundaries and windows

[Hashing](../README.md) | [Subarray XOR](../notes/09-subarray-xor-equals-k.md) | [Repository](../../README.md)

![Diagram: XOR frequencies, earliest boundaries and windows](../diagrams/xor-frequency-earliest-and-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count ranges<br/>Store each key frequency"]
 B["Longest range<br/>Keep earliest boundary per key"]
 C["Existence only<br/>Presence is enough"]
 D["XOR has no numeric monotonicity<br/>No target-comparison shrinking rule"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
```

</details>

The data structure follows the question I need to answer. The same pair of prefix states can support existence, count, longest length or a supplied range query. Sharing an equation does not make the payloads interchangeable.

## Count versus longest

For an exact XOR target, the required earlier key is current XOR target. If the task counts ranges, every matching earlier boundary matters. Store its frequency. If it asks for the longest range, only the earliest matching boundary matters. Later equal states are dominated for that objective. If it only asks whether a range exists, presence is enough.

Consider prefixes `[0,7,0,7]`, target 7. At the last boundary there are two matching zero boundaries. Count adds two. Longest uses boundary zero and obtains length three. A set can answer yes but cannot recover either count or longest length without more state.

The [previous longest-sum row](../notes/08-longest-subarray-with-sum-k.md) uses earliest boundaries for a different objective and operation. Do not replace its map value with a frequency merely because both solutions use HashMap.

## XOR versus sum

Sum ranges subtract two prefixes. XOR ranges XOR two prefixes because each shared bit cancels itself. Both permit signed inputs when their representation and arithmetic contracts are respected. The sum library needs long prefixes to avoid int sum overflow. An int XOR key already represents the exact 32-bit result. Increasing the count type does not require changing that key type.

A count in either task can be quadratic in n, so use long for the result. For 100000 zero values there are 5000050000 nonempty ranges. A long method that accumulates into int still fails.

## Why a window cannot follow numeric XOR size

Nonnegative sums grow or stay equal when the right end extends. This monotonicity can justify certain sum windows. Nonnegative XOR has no such order. `[2,3]` has prefixes 2 then 1. Extending reduced the value, and removing the first item changes the state again to 3.

For target 1, a rule that shrinks whenever XOR exceeds target discards the initial 2 and misses the full range. For target 3, the singleton at index one matters instead. The algebraic prefix relation handles both without inventing an order that XOR does not have.

## Prefix array versus streaming map

A prefix array costs O(n) preprocessing and space, then answers a supplied range XOR in O(1). Enumerating every pair still costs O(n squared). A streaming frequency map avoids those pairs for one exact target by grouping equivalent earlier states. It uses expected O(n) time and O(n) auxiliary space.

A small bounded parity alphabet can replace HashMap with a direct array. That is suitable for the ten digits in [Hard 1542](../solutions/longest-awesome-1542.md), which needs 1024 earliest-position cells and eleven compatible keys per position. It is not a universal 1024-cell substitute for arbitrary int XOR states.

## Choose in this order

First prove which operation recovers the range from two prefixes. Then identify whether the output is existence, count, longest length or explicit ranges. Select presence, frequency, earliest position or position lists accordingly. Only choose a window if its legal pointer movement has a separate monotonicity proof.

If no inverse exists, stop. Prefix AND and prefix OR discard information, so the same cancellation recipe does not apply. Sorting also changes adjacency and cannot preserve the original contiguous ranges.

## Worked choice and revision

The [boundary ledger](../worked-examples/xor-boundary-frequency-ledger.md) needs frequencies because two equal earlier prefixes define different valid starts. [Decode XORed Array](../solutions/xor-decode-1720.md) needs no map at all because the previous value is already known. [Beautiful Subarrays](../solutions/xor-beautiful-2588.md) needs a proof about removable pairs before prefix counting. These are different reasons for using XOR, not a list of interchangeable tricks.

Be able to explain why target zero exposes insertion-order bugs, why negative values are valid in the general word library, and why expected hash-table time is not an unconditional worst-case bound.
