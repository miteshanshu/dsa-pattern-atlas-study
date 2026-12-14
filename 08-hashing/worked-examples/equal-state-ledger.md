# Seven ranges from six boundaries

[Hashing](../README.md) | [Repository](../../README.md)

I label a boundary by how many elements have already been read. This avoids switching between element index -1 and prefix index 0 in the same explanation. Every pair below defines [left boundary,right boundary).


![Diagram: exact boundary-state reasoning](../diagrams/equal-state-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Boundary states
0,2,0,0,2,0"] --> B["State 0 occurs at
0,2,3,5: six pairs"]
 B --> C["State 2 occurs at
1,4: one pair"]
 C --> D["Six plus one
seven valid ranges"]
```

</details>

[Editable source](../diagrams/equal-state-ledger.mmd).


At boundary 1, the state is 2. There is no earlier matching position, so the added count and running total are both 0.

At boundary 2, the state is 0. Earlier position 0 adds one range, giving total 1.

At boundary 3, the state is 0. Earlier positions 0 and 2 add two ranges, giving total 3.

At boundary 4, the state is 2. Earlier position 1 adds one range, giving total 4.

At boundary 5, the state is 0. Earlier positions 0,2,3 add three ranges, giving total 7.

The seven boundary pairs are (0,2),(0,3),(0,5),(2,3),(2,5),(3,5),(1,4). They include the single zero at [2,3), and overlaps are allowed. At boundary 3 the old state 0 frequency is 2. Updating it to 3 before querying would invent [3,3), an empty range.

For [0,1,0,1], binary balances at boundaries are 0,-1,0,-1,0. State 0 appears 3 times and state -1 appears 2 times, so 3+1=4 balanced ranges. The longest one has length 4. Four ranges and length 4 happen to share a number here, but they are different units. For [0,1,0,1,0,1], there are 9 balanced ranges and the longest has length 6.

For [0,1,2,0,1,2], ternary difference states are (0,0),(-1,-1),(0,-1),(0,0),(-1,-1),(0,-1),(0,0). Their bucket sizes 3,2,2 give 3+1+1=5. Keeping only count 1-count 0 would falsely include [0,1], which contains no 2.

## Actual compiled output

Run `mvn -pl 08-hashing -am clean verify`, then `java -cp 08-hashing/target/classes atlas.hashing.EqualPrefixStatesDemo`. The [demo source](../src/main/java/atlas/hashing/EqualPrefixStatesDemo.java) prints the lines below.

```text
quadratic zero-sum count = 7
hash-frequency count = 7
ordered-frequency count = 7
binary balanced count = 4
ternary balanced count = 5
1221 disjoint pieces = 4
525 longest balanced span = 4
1542 longest awesome span = 5
```

The first three implementations agree by independent code paths. The test oracle recomputes each selected range using BigInteger, so it does not accidentally inherit a long/int arithmetic bug from the map implementation. Large all-zero input checks answer overflow beyond int. Other tests compare direct symbol counts with the binary and ternary state reductions. [Main lesson](../notes/19-count-equal-prefix-states.md) | [History choices](../comparisons/count-longest-and-cuts.md).
