# Cover multiplicities, then shrink, 76

[Hashing](../README.md) | [Repository root](../../README.md)

## Validity points in the other direction

[Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) is Hard. Given source s and target t, I need the shortest contiguous range containing every required copy. Both current inputs are nonempty uppercase/lowercase English strings of length at most 100000. No answer returns empty text. The statement guarantees a unique answer. The target AAB requires two As; AB does not cover it.

![Diagram: Cover multiplicities, then shrink, 76](../diagrams/unique-cover-76.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Need A A B<br/>two copies of A matter"] --> B["Window A B<br/>one A still missing"]
 B --> C["Append A<br/>window A B A now covers"]
 C --> D["Record length 3 then remove first A<br/>coverage breaks"]
 D --> E["Grow again before another shrink<br/>opposite repair objective to uniqueness"]
```

</details>

[Editable source](../diagrams/unique-cover-76.mmd).

The [existing native Solution](../native/count-window-76/Solution.java) and [compiled CountWindow76](../src/main/java/atlas/hashing/adapters/countwindow/CountWindow76.java) stay unchanged. Their verified method is ` minWindow(String s,String t)`. The earlier [full deficit solution](count-window-76.md) remains the primary original explanation. This contrast is about choosing the correct window objective, not duplicating its code or counting another source row.

Start with the required multiplicities. A positive deficit means a copy is still missing. On addition, decrease the deficit; decrease total missing only if the old deficit was positive. Extra copies may make deficits negative. Once missing reaches 0, the range covers t. Record its length, then remove from left. If removal makes a deficit positive, one required copy is missing and the loop must grow again.

For target AAB and source ABA, after AB one A is still missing. Adding final A creates a valid length 3 range. Removing the first A makes it invalid. A set-only test would wrongly call AB valid. For official ADOBECODEBANC and ABC, the selected answer is BANC. For source a and target aa, no range covers both copies, so return empty text.

A slow baseline enumerates O(m²) source ranges and recounts their contents and target needs. The deficit method takes O(m+n) time because source endpoints only advance and target setup scans once. The unchanged native code uses 128 slots for its English-character domain, so auxiliary storage is O(1) under that bounded-domain contract, plus returned substring bytes. For an arbitrary alphabet, replace the array with a map and state the different storage/lookup assumptions. An arbitrary Java char can exceed 127 and is outside this native source's official domain.

Uniqueness shrinks while invalid and compares after repair. Covering shrinks while valid and compares before the removal that may break coverage. Swapping these loops is not a harmless refactor. Empty-target behaviour in the existing implementation is defensive and outside the current official nonempty-target constraint. Local independent range/multiset oracles validate the native class; no online acceptance is claimed.

Read the [practice hints](../problem-sets/unique-range-practice.md),[live-frequency proof](../patterns/live-frequency-repair.md) and [Medium 3 contrast](unique-longest-3.md). For revision, explain what a negative deficit means and why repeated target copies cannot be collapsed into a set.
