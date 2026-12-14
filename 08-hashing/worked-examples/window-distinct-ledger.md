# A fixed window ledger through four outputs

[Hashing](../README.md) | [Repository root](../../README.md)

## Trace positions before map entries

The input is `[1,2,1,3,4,2,3]`, width 4. Windows are half-open: first `[0,4)`, then `[1,5)`, `[2,6)`, `[3,7)`. The result index is the window's start. Array length 7 and width 4 give four complete windows.

![Diagram: A fixed window ledger through four outputs](../diagrams/window-distinct-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Start 0<br/>1 2 1 3<br/>3 distinct"]
 A -->|"expire 1, add 4"| B["Start 1<br/>2 1 3 4<br/>4 distinct"]
 B -->|"expire 2, add 2"| C["Start 2<br/>1 3 4 2<br/>4 distinct"]
 C -->|"expire 1, add 3"| D["Start 3<br/>3 4 2 3<br/>3 distinct"]
```

</details>

[Editable source](../diagrams/window-distinct-ledger.mmd).

Build the initial map by reading positions 0 through 3. After 1 the map is 1:1. After 2 it is 1:1,2:1. The second 1 makes 1:2,2:1. Reading 3 gives 1:2,2:1,3:1. Map size 3 is result[0]. Key order in this written trace is only for readability; no output depends on HashMap iteration order.

| New right | Expiry and entry | New interval and answer |
| --- | --- | --- |
| 4 | Position 0 leaves with value 1; add 4 | [1,5), answer 4 |
| 5 | Position 1 leaves with value 2; add 2 | [2,6), answer 4 |
| 6 | Position 2 leaves with value 1; add 3 | [3,7), answer 3 |

After the first expiry, counts are 1:1, 2:1, 3:1. After the second expiry, they are 1:1, 3:1, 4:1. After the third expiry, they are 2:1, 3:1, 4:1. Entry then completes the next window before any result is recorded.

At incoming index 5 the outgoing and incoming values match. The key 2 temporarily disappears, then returns with count 1. Only the state after both updates is observed. Emitting after expiry alone would report 3 instead of 4 for that transition.

## What the wrong set does

Start with set `{1,2,3}` for `[1,2,1,3]`. Removing outgoing 1 and adding 4 gives `{2,3,4}`. It reports 3, but the new window `[2,1,3,4]` contains four different values. The error is not hashing. The set discarded the second live 1 because it never stored how many copies existed.

## What stale zero keys do

Start with `[4,5]`, width 2. If outgoing 4 is changed to count 0 but not removed, then adding 6 leaves keys 4,5,6. Map size 3 cannot be a valid distinct count for two positions. The positive-key invariant makes this impossible in the real implementation.

## A case where the result stays the same

For `[7,7,7]`, width 2, the initial count is 7:2. Expiry reduces it to 1 and entry raises it to 2. Both outputs are 1. For `[1,2,1,2]`, width 2, every window has two distinct values even though each value leaves and returns. These test transitions are useful because a program that tracks only changes to a separate distinct counter can drift if it updates on the wrong count boundary.

## Run the Java demonstration

[WindowDistinctDemo.java](../src/main/java/atlas/hashing/WindowDistinctDemo.java) calls the exact hash and ordered-map methods, then a repeated-value case and a no-full-window case. From the repository root:

```bash
mvn -pl 08-hashing test
java -cp 08-hashing/target/classes atlas.hashing.WindowDistinctDemo
```

Expected output, checked against the Java 17 run during validation:

```text
[3, 4, 4, 3]
[3, 4, 4, 3]
[1, 1]
[]
```

Both map choices agree. The empty array means no full window for the requested positive width, not a window with zero distinct values. The [main note](../notes/12-distinct-elements-in-window.md) defines this contract and proves the transition. [The practice set](../problem-sets/window-distinct-practice.md) changes one part of that contract at a time.
