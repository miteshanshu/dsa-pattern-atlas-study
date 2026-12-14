# Follow the stale t in tmmzuxt

[Hashing](../README.md) | [Repository root](../../README.md)

## A repeat does not always force a new jump

The result for `tmmzuxt` is ` mzuxt`, length 5. The final t repeats index 0, but index 0 was discarded when the second m arrived. I need the map and the live boundary together to tell whether a historical repeat still matters.

![Diagram: Follow the stale t in tmmzuxt](../diagrams/unique-window-tmmzuxt.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["t m<br/>left 0, best 2"] --> B["Second m at 2<br/>left becomes 2"]
 B --> C["Append z u x<br/>live m z u x, length 4"]
 C --> D["Final t at 6<br/>previous t at 0 is stale"]
 D --> E["Keep left 2<br/>m z u x t has length 5"]
```

</details>

[Editable source](../diagrams/unique-window-tmmzuxt.mmd).

1. Index 0, t: absent in history. Left 0, live t, best t of length 1.
2. Index 1, m: absent in history. Left 0, live tm, best tm of length 2.
3. Index 2, m: previous 1. Left jumps to 2, live m, best stays tm.
4. Index 3, z: absent. Left 2, live mz, ties the earlier length 2.
5. Index 4, u: absent. Left 2, live mzu, new best length 3.
6. Index 5, x: absent. Left 2, live mzux, new best length 4.
7. Index 6, t: previous 0 is stale. Left stays 2, live mzuxt, new best length 5.

At right 2, all starts 0 and 1 include both m positions. Start 2 is the earliest valid start. At right 6, the old t is outside `[2,6)`, so it creates no new restriction. ` max(2,0+1)`keeps 2. An unconditional assignment would move left back to 1 and include both m positions again.

## Replay with a live frequency map

Before the second m, the map is t:1, m:1. Adding m makes m:2. Expire t completely, then expire the old m. The remaining map is m:1 and left 2. Appending z, u, x adds one key each. Appending final t is safe because the old t was deleted. The final map has five keys, all count 1.

The latest-position map did not need to delete old t. Its occurrence at 0 was ignored through the boundary comparison. This difference explains why copying expiry rules between the two implementations can break an invariant even when a few outputs still look right.

## Check ties and empty input separately

The range ` mz` at right 3 ties the earlier ` tm`. Strict improvement keeps ` tm` until a genuinely longer range arrives. For ` abba`, the final ` ba` also ties ` ab`; the answer offsets remain `[0,2)`. For empty input, no loop runs and offsets remain `[0,0)`. A single token returns `[0,1)`.

Run [UniqueRangesDemo](../src/main/java/atlas/hashing/UniqueRangesDemo.java) for the same equality pattern represented by integer tokens `[8,2,2,3,5,6,8]`; it returns `[2,7)`. Values need not be sorted, positive or small. The [main note](../notes/13-longest-unique-substring.md) states the contract and [latest-occurrence guide](../patterns/latest-occurrence-boundary.md) proves the general rule. Before looking at code, write down left and the previous position for every token in ` dvdf`. A stale or in-window repeat is a relation between indices, not a property of the character alone.
