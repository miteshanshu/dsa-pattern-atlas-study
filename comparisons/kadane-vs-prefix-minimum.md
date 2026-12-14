# Kadane vs minimum earlier prefix

Both methods find a greatest-sum nonempty contiguous range in original order. Both accept signed values and scan once with constant peak auxiliary storage. Neither needs sorting, a dense value domain or a monotone sliding-window rule. Under the helper's sum/earlier-start/earlier-end order, they return the same complete tuple, not only the same value.

## What their state means

Kadane asks which nonempty range ending at the previous position is worth extending. A negative carried sum loses to a fresh singleton. A zero carried sum ties in value, so extending preserves the earlier start. The global best may end anywhere in the processed prefix and must be kept separately.

The prefix scan asks which earlier boundary has the least total. Subtracting it from the current boundary total gives the strongest legal range ending here. Equal minima keep the earlier boundary. The candidate is evaluated before the current total can become an eligible earlier prefix for the next endpoint.

![Diagram: kadane vs prefix](diagrams/kadane-vs-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["At exclusive end b, eligible starts a are earlier than b"] --> B["Prefix view: least P[a] gives largest P[b] minus P[a]"]
 B --> C["Check candidate BEFORE inserting current prefix as a future start"]
 C --> D["Ending view: singleton now versus previous best ending plus value"]
 D --> E["Restart only when previous ending sum is negative; zero keeps earlier start"]
 E --> F["Both views return the same sum and tie-selected range"]
 F --> G["Neither sorts values or assumes a monotone window"]
```

</details>

[Editable diagram source](diagrams/kadane-vs-prefix.mmd).

The two summaries are related. The best ending sum at b is P[b] minus the least P[a] for a less than b. When the previous ending sum is negative, the current boundary creates a smaller prefix for future subtraction. That is the same restart decision seen from cumulative totals. The shared mathematics does not mean the update order can be copied without understanding each state's time boundary.

## One trace in two coordinate systems

On `[4,-9,7,-1,7]`, Kadane's ending sums are `4,-5,7,6,13`. It restarts at position two because the previous ending sum -5 is negative. The prefix scan sees boundary totals `0,4,-5,2,1,8`. It retains the minimum -5 at boundary two, then subtracts it from two, one and eight. These produce the same final three ending sums seven, six and thirteen.

Both choose `[2,5)` with sum thirteen. A global minimum picked without endpoint eligibility would be wrong for earlier endpoints. A global best used in place of Kadane's ending state would allow a disjoint jump. Each method discards exactly the information its proof says cannot improve a future legal answer.

## Preconditions, costs and tradeoffs

Kadane retains the best nonempty ending sum/start and the global result. Minimum prefix retains the current total, least eligible earlier total/boundary and global result. Both complete searches take Theta(n) time with O(1) peak auxiliary storage.

Stored-prefix endpoint enumeration retains O(n) long totals and still takes Theta(n squared) time for all pairs. Rolling sums retain only one current candidate and the global tuple, so they take Theta(n squared) time with O(1) peak storage. They are clear baselines, not linear methods.

Divide and conquer compares recursive left/right results with a crossing suffix-plus-prefix result. It takes O(n log n) time and O(log n) call stack. It fits official 53's follow-up and teaches another proof structure, rather than improving on the linear scans.

Kadane's recurrence is short and directly describes a range ending here. Minimum prefix makes boundary eligibility and range-query connections explicit. Neither is universally faster from asymptotics alone; both perform a linear pass. No timing claim is made without measurement. The implementation returns bounded records, so peak space is constant even though improving tuples can allocate objects over time.

All production sums begin in long, including crossing sums and circular totals. Official practice wrappers use Math.toIntExact to expose values outside the int result shape rather than silently truncate. Official bounds keep their actual answers within int; arbitrary full-int helper inputs can exceed it.

## Choosing by the question, not the name

For one ordinary maximum range, either linear method fits. If the explanation is about restarting a weak prefix, use the ending-here view and state exactly why only a negative sum can be dropped under the tie policy. If the explanation starts from range differences or needs original boundary indices, use the least eligible prefix view.

For many specified static sum queries, store a table. The streaming minimum forgets most prefix totals and cannot answer arbitrary past queries later. For a circular greatest sum, compare the ordinary maximum with a valid complement of an ordinary minimum. For fixed length, only starts at the required distance are eligible, so this unrestricted prefix minimum is not the same method.

For an exact target, retaining only one smallest prefix loses other potentially needed values. For maximum product, the largest sum state says nothing about sign-flipped products. For longest qualifying signed ranges, a sum-maximizing summary may discard the earliest useful boundary. Those later source questions remain separate rather than being counted through this guide.

## Counterexamples that settle the choice

`[-7]` rejects zero-initialized nonempty implementations. `[0,2]` distinguishes restarting at zero from preserving the earlier start. `[0,0]` distinguishes earlier-end selection from replacing ties. `[5,4,-1,7,8]` rejects summing positive values as a contiguous-range solution. `[4,-9,7,-1,7]` shows why dropping every negative item or never restarting both fail.

With circular `[-3,-2,-3]`, total-minus-minimum is zero only because the removed minimum uses the whole array. It is an empty complement, not a legal victory over -2. The circular practice explains the guard rather than hiding it behind a familiar formula.

## Revision and practice

Try [Maximum Subarray](../problem-sets/maximum-subarray.md) with both scans before reading the follow-up. For [Maximum Sum Circular Subarray](../problem-sets/maximum-sum-circular-subarray.md), first enumerate valid start/length pairs and then derive the complement. The local tests compare independently derived implementations with BigInteger range-reduction oracles, not one optimized method against another as its only evidence.

[Kadane guide](../patterns/kadane.md) | [Prefix Sum guide](../patterns/prefix-sum.md) | [Source note](../04-arrays/notes/12-maximum-subarray-sum.md) | [Recognition guide](../PATTERN-RECOGNITION.md)

## Sources

- https://leetcode.com/problems/maximum-subarray/description/
- https://leetcode.com/problems/maximum-sum-circular-subarray/
- https://ics.uci.edu/~goodrich/teach/cs161/notes/MaxSubarray.pdf
- https://dl.acm.org/doi/pdf/10.1145/358234.381162
- https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html
