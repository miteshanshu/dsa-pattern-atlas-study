# A boundary ledger for XOR counting

[Hashing](../README.md) | [Main note](../notes/09-subarray-xor-equals-k.md) | [Repository](../../README.md)

![Diagram: A boundary ledger for XOR counting](../diagrams/xor-boundary-frequency-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values are 7, 7, 7<br/>Target is 7; seed 0 occurs once"] --> B["End 1: prefix 7 needs 0<br/>Add 1; answer 1"]
 B --> C["End 2: prefix 0 needs 7<br/>Add 1; answer 2"]
 C --> D["End 3: prefix 7 needs 0<br/>Two earlier zeros: add 2"]
 D --> E["Answer is 4<br/>A set would lose one start"]
```

</details>

I use `[7,7,7]`, target 7, because a repeated prefix forces the map to retain a count. Prefixes by boundary are `[0,7,0,7]`. Every pair below uses the earlier boundary as start and the later boundary as end, with the end excluded.

## All ranges before optimization

The ranges beginning at zero have XOR 7,0,7, so two match. The ranges beginning at one have XOR 7,0, so one matches. The final singleton has XOR 7, so one matches. Total four. This is the direct extending-start baseline, independent of the map trace.

| Range | Values | XOR | Matches 7? |
| --- | --- | --- | --- |
| [0,1) | 7 | 7 | yes |
| [0,2) | 7,7 | 0 | no |
| [0,3) | 7,7,7 | 7 | yes |
| [1,2) | 7 | 7 | yes |
| [1,3) | 7,7 | 0 | no |
| [2,3) | 7 | 7 | yes |

## Streaming state, one boundary at a time

Start with map `{0:1}`, prefix zero and answer zero. The map counts earlier boundaries, not array elements whose value is zero.

At end one, prefix is 7. The needed earlier key is 7 XOR 7, which is zero. Its frequency is one, so add one for [0,1). Record prefix 7, giving `{0:1,7:1}`.

At end two, prefix is zero. The needed key is 7. Its frequency is one, so add one for [1,2). Record zero again, giving `{0:2,7:1}`. The answer is two.

At end three, prefix is 7. The needed key is zero. Its frequency is two, corresponding to starts zero and two. Add two for [0,3) and [2,3). Record prefix 7, giving `{0:2,7:2}`. The answer is four.

The map's iteration order has no role in the proof. I write keys in a stable order on paper for readability, but Java HashMap does not promise that order. The algorithm never iterates the map.

## Zero target catches the wrong update order

For `[0,0]`, target zero, the correct additions are one and two. The map starts with one boundary, then has two, then three. The answer is three nonempty ranges.

If I record first, additions become two and three. The answer becomes five. The two extra matches pair each current boundary with itself. Those are empty ranges and must not count.

A seeded map plus an extra prefix-equals-target test is also wrong. For `[7]`, target 7, the seed already provides the earlier zero boundary. A separate branch counts the same [0,1) again.

## Sign bits do not change the cancellation

For `[-1,-1]`, target zero, prefixes are `[0,-1,0]`. The first lookup finds no earlier -1. The second prefix is zero and pairs with the seeded zero boundary. There is exactly one matching range, the full array. The two singleton ranges have XOR -1 and do not match zero.

The unsigned decimal name of -1 is not needed for the method. Changing a key with absolute value would make unrelated word states collide. The compiled library preserves the original int bit patterns.

## Where the larger example's two matches come from

For `[4,2,2,6,4]`, target 6, prefixes are `[0,4,6,4,2,6]`. At end four, prefix 2 needs earlier 4, found at boundaries one and three. These produce [1,4) and [3,4), adding two. At ends two and five, prefix 6 needs the seeded zero and adds one each. Total four.

## Check against actual execution

Run the [compiled demo](../src/main/java/atlas/hashing/SubarrayXorCountsDemo.java) after building. It prints four from the extending-start baseline, four from prefix-pair enumeration and four from earlier frequencies for the larger example. It also prints six for three zero words with target zero and one for two negative words with target zero.

For revision, reconstruct the map immediately before the final lookup in `[7,7,7]`. Explain why a set loses one answer and why the final frequency is not itself the total number of matching ranges. Then compare the [payload choices](../comparisons/xor-frequency-earliest-and-window.md).
