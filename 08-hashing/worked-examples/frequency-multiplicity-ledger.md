# Multiplicity, total and distinct move differently

The compiled demo uses values -2, 3, -2, 0, 3, -2. Sparse and dense counters receive the same operations. Dense declares keys -2 through 3 and emits positive entries in ascending key order.

[Hashing](../README.md) | [Main note](../notes/03-frequency-counting.md) | [Demo source](../src/main/java/atlas/hashing/FrequencyCountingDemo.java)

![Diagram: frequency-ledger-states](../diagrams/frequency-ledger-states.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["After six arrivals<br/>Counts -2:3, 0:1, 3:2"] --> B["Save detached snapshot<br/>Total 6, distinct 3"]
 B --> C["Remove two copies of -2<br/>Counts -2:1, 0:1, 3:2"]
 C --> D["Request four copies of 3<br/>Refuse: only two exist"]
 D --> E["Live total 4, distinct 3<br/>Old snapshot stays unchanged"]
```

</details>

## Replay the arrivals

Add -2. Its count is one, total one and distinct one. Add 3. Its count is one, total two and distinct two. Add -2 again. Its count is two, total three and distinct stays two.

Add 0. This creates a third distinct key and raises total to four. Add 3 again. Its count becomes two, total five, distinct three. Add -2 again. Its count becomes three, total six, distinct three. Summing 3+1+2 checks total six. The count of positive keys is three, not six.

## Remove copies rather than whole keys

Save a snapshot. Remove two copies of -2. One remains, so distinct stays three and total becomes four. Asking to remove four copies of 3 is refused because only two exist. Its count and the total stay unchanged. The saved detached snapshot still shows three copies of -2.

If the final copy of a key is removed, sparse deletes its entry and dense zeros its slot. Both decrement distinct once. A set cannot express this history because the first duplicate already lost information.

## Run the real ledger

Build with `mvn -pl 08-hashing -am clean verify` from the repository root. Then run `java -cp 08-hashing/target/classes atlas.hashing.FrequencyCountingDemo`.

```text
add -2 count=1 total=1 distinct=1
add 3 count=1 total=2 distinct=2
add -2 count=2 total=3 distinct=2
add 0 count=1 total=4 distinct=3
add 3 count=2 total=5 distinct=3
add -2 count=3 total=6 distinct=3
remove two -2: [Entry[key=-2, count=1], Entry[key=0, count=1], Entry[key=3, count=2]]
refuse four 3: false
retained before: [Entry[key=-2, count=3], Entry[key=0, count=1], Entry[key=3, count=2]]
current total=4 distinct=3
```

The output comes from the compiled demo. It does not rely on sparse bucket order. Dense snapshots scan all six slots, so their observation cost is separate from updates. Library tests also use a weighted Long.MAX_VALUE addition to exercise overflow refusal without allocating an impossible input sequence.
