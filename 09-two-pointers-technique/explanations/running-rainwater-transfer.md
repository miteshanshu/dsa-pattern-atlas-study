# Directional summaries, what transfers and what does not

[Chapter](../README.md) | [Repository](../../README.md)

The shared question is what information from another part of the array can make one answer final. The retained information and update timing differ between the three exercises. Read the increasing [practice hints](../problem-sets/running-rainwater-practice.md) before this explanation.

## 1299 needs the strict suffix before overwrite

The direct method scans positions i+1 through the end for each i. A backward pass can retain that strict-right maximum. Save original height[i], write the previously retained maximum or the last-slot -1, then update the summary with the saved value. The new value in the slot is output, not an original input for the next maximum. This is O(n) time and O(1) auxiliary space, changing the caller array as the problem requests.

The [existing complete solution](../../problem-sets/replace-elements-with-greatest-element-on-right-side.md) derives that loop. Rainwater maxima instead include the current bar and leave terrain unchanged. Updating before subtraction is right for this lesson's inclusive water bounds but wrong for a strict suffix replacement if the original is included too early. Similar variable names do not settle the contract.

## 739 needs an index, not only a maximum

The direct baseline checks future days in order until the first strictly warmer one. A maximum loses how soon the first qualifying day occurs. A stack keeps unresolved day indices. A warmer current day pops cooler pending days, giving the exact first warmer distance because no intervening processed day resolved them. Equality does not pop under this strict-warmer rule. Each index enters once and leaves at most once, so the total is linear time with linear worst-case auxiliary storage.

The [existing combined solution guide](../../problem-sets/rainwater-and-warmer-days.md) contains the complete original Java and worked examples. A rainwater layer stack has different pop arithmetic and outputs area, not days. The pending-index idea transfers; the result formula does not.

## 42 certifies the lower inclusive wall

Rescanning inclusive prefix and suffix maxima proves each depth directly. The new [pattern](../patterns/certified-rain-columns.md) retains exact current endpoint-inclusive summaries. When leftMax <= rightMax, the whole suffix for left has a witnessed wall at least leftMax. The prefix bound is exact, so the smaller full bound is leftMax. Subtract the solid current bar, add once, then move. The right case is symmetric.

The [existing native code](../solutions/rain-42.md) initializes settled boundary bars and moves before processing the next bar. Its proof handles a new record height by adding zero. The new standalone template initializes every column unresolved and updates both bounds before the branch. Both solve the official problem, but merging their loop lines can skip a column or use the wrong range. The [ledger](../worked-examples/running-rainwater-ledger.md) follows the new template exactly.

## Checks that expose a mistaken transfer

[3,0,3] holds 3 water units, not the container rectangle 6. [5,4,1,2] holds only 1 because the right wall is low. Sorting either terrain changes its drainage. A profile with full-int walls and two interior zeros needs a long total. A dry monotone terrain still needs linear validation and settlement, even though the output sum is zero.

For 1299, a current record value must not appear in its own strict-right maximum. For 739, a large later maximum does not replace the first qualifying day's distance. For 42, a right running bound need not equal the full suffix maximum for left; it only needs to certify the limiting left level. State which of exact maximum, lower bound, pending index and output value each variable represents before reusing a pattern.

## Visual explanation

![Diagram: running-rainwater-transfer](../diagrams/running-rainwater-transfer.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph S[Strict suffix replacement]
 A["Read old original<br/>Write old right summary<br/>Then include saved original"]
 end
 subgraph T[First warmer distance]
 B["Retain unresolved indices<br/>Strictly warmer day resolves distance"]
 end
 subgraph W[Inclusive water bound]
 C["Include current endpoint in maximum<br/>Known opposite wall certifies depth<br/>Add once, then move"]
 end
 S ~~~ T
 T ~~~ W
```

</details>

[Editable diagram](../diagrams/running-rainwater-transfer.mmd).
