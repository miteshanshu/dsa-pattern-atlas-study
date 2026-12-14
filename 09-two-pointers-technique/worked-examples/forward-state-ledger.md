# Follow what is final, not only where the cursors stand

[Two pointers chapter](../README.md) | [Repository](../../README.md)

## Stable filter ledger

Remove 3 from[3, 0, 3, 2, 2, 3,-1]. Before every row, the committed prefix is the retained original input before read. The next write never lands in the unread suffix.

| R | Value | Action | W | Prefix |
| --- | --- | --- | --- | --- |
|0|3|Skip|0|[]|
|1|0|Copy|1|[0]|
|2|3|Skip|1|[0]|
|3|2|Copy|2|[0, 2]|
|4|2|Copy|3|[0, 2, 2]|
|5|3|Skip|3|[0, 2, 2]|
|6|-1|Copy|4|[0, 2, 2,-1]|

At completion only the first four cells count. A second invocation over the entire physical array would process its stale tail too. Pass or copy only the logical prefix when chaining a length-returning API. The demo compares this result with detached-copy filtering.

## Capped sorted runs

For[-2,-2,-2, 0, 0, 5, 5, 5], allow 2. The first two-2 values fit. The third equals the value two committed slots back and is dropped. Both 0 values fit. The first two 5 values fit, and the last 5 is dropped. Return 6 with[-2,-2, 0, 0, 5, 5]. The test is against output history, not an untouched original array cell. k=0 returns 0 after validation; negative k rejects.

## Whole-run compression

The input abbbbbbbbbbbbcc has length 15. Read consumes a at[0, 1), then commits a at[0, 1). Read consumes twelve b values at[1, 13), then commits b12 at[1, 4). Read consumes cc at[13, 15), then commits c2 at[4, 6). The final prefix is ab12c2, length 6. At run boundaries write/read pairs are(0, 0),(1, 1),(4, 13),(6, 15).

During the twelve-b encoding, emit b, then decimal remainders 2, 1, then reverse only those two digit cells to 1, 2. The unread cc remains at indices 13, 14 until its scan. Nonexpansion holds per complete run; it is not a promise that writing an arbitrary transform one character at a time is safe.

## Orbit ledger

For next=[1, 2, 3, 4, 2], head 0, the detection pairs after positive iterations are(1, 2),(2, 4),(3, 3). The meeting ID 3 is not the entry. Reset slow to 0; recovery pairs become(0, 3),(1, 4),(2, 2). Entry is 2. If code returned the first meeting, it would fail this example. The successor array is unchanged.

## Actual compiled demo

```text
Copy: [0, 2, 2, -1]
Stable prefix: [0, 2, 2, -1]
At most two: [-2, -2, 0, 0, 5, 5]
Compressed prefix: ab12c2
Cycle entry ID: 2
Successors unchanged: [1, 2, 3, 4, 2]
```

Run `mvn -pl 09-two-pointers-technique -am clean verify`, then `java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ForwardPointersDemo`. These are actual compiled local outputs, not a platform verdict. The [main note](../notes/02-same-direction-two-pointers.md) states contracts and complete costs. The [practice route](../problem-sets/forward-practice.md) tests whether the same reasoning survives a new input.

## Check without implementation

Predict removal when every value matches, and when none does. Encode a singleton, a run of 10 and a digit-only input. Explain why the returned compression format can be ambiguous as a general codec. Trace a self-loop and a terminating one-node orbit. In every case, name what the next read may still need before allowing any write.

## Visual contract

![Diagram: forward-state-ledger](../diagrams/forward-state-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph F[Filter trace]
 F1[Read 3: skip, write 0] --> F2[Read 0: commit, write 1]
 F2 --> F3[Read 3: skip, write 1]
 F3 --> F4[Later prefix: 0, 2, 2, -1]
 end
 subgraph R[Separate run trace]
 R1[Consume twelve b cells] --> R2[Emit b then digits 1 and 2]
 R2 --> R3[Write 4, read 13]
 end
 subgraph O[Separate orbit trace]
 O1[Meet at ID 3] --> O2[Reset then move together]
 O2 --> O3[Entry ID 2]
 end
 F4 ~~~ R1
 R3 ~~~ O1
```

</details>

[Editable diagram file](../diagrams/forward-state-ledger.mmd)
