[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the stock span row

## What the row already holds

The row's own question is the span of every day, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks both ask how far back a run reaches, one from a fixed pair of bounds and one from a pattern of turns.

## Pick one: 2444 Count Subarrays With Fixed Bounds, Hard

An integer array and two bounds, and the answer is how many subarrays have a smallest value exactly at the lower bound and a largest value exactly at the upper bound. The official examples are a six value array with bounds one and five answering two, and a four value array with both bounds one answering ten. The official statement is at https://leetcode.com/problems/count-subarrays-with-fixed-bounds/ and the method name countSubarrays follows the official template.

The lesson is the same run as the span. A value outside the two bounds ends every run, so it marks where the current run starts, and a subarray ending today is valid only if both bounds have appeared since that mark. The number of valid endings is therefore the distance from the mark to the later of the two sightings, and the pass adds that distance at each index.

## Pick two: 2375 Construct Smallest Number From DI String, Medium

A string of the letters I and D, and the answer is the smallest string of digits with no digit repeated that goes up at every I and down at every D. The official examples are the pattern of two I, then D, then I, then three D answering one two three five four nine eight seven six, and the pattern of three D answering four three two one. The official statement is at https://leetcode.com/problems/construct-smallest-number-from-di-string/ and the method name smallestNumber follows the official template.

The lesson is a waiting list, which is the row's stack again. Digits are pushed in increasing order, a run of D keeps them waiting, and the run is poured out only when an I arrives or the pattern ends, so the longest falling run gets the smallest digits in reverse. The stack is the same hold and release the span uses, with a pattern deciding when to release instead of a price.

## How the two fit the row

Both ask how far a run reaches, and both answer with a count or an order rather than a position.

- 2444 counts the subarrays ending at each index, which is a distance back to a boundary, the same distance the span measures.
- 2375 releases a held run in one go, which is the same one pop adding a whole run that the span relies on.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Walk 2444 on the first official example, writing the run start and the two sightings after each index.
2. Say what changes in 2444 when a value equals a bound, and why it does not end the run.
3. Walk 2375 on the first official example and mark where each run is poured out.
4. Say what 2375 would answer for a pattern of one I and one D, and check it against the search.

![Diagram: 2444 needs both bounds](../diagrams/ss-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2444 needs both bounds"]
 A --> B["2375 pours a run"]
 B --> C["Both count a run"]
```

</details>

