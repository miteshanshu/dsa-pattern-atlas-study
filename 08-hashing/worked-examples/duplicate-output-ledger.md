# One input, several duplicate reports

[Main note](../notes/04-find-duplicates.md) | [Hashing chapter](../README.md) | [Repository](../../README.md)

Use [8, 3, 3, 8, 3,-1,-1]. I keep the same input while changing the requested report. This makes information loss and ordering visible.

![Diagram: Second arrivals and final counts answer different questions](../diagrams/duplicate-output-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input<br/>8,3,3,8,3,-1,-1"] ~~~ B["Second-arrival report<br/>3 then 8 then -1"]
 B ~~~ C["First-arrival final counts<br/>8:2 then 3:3 then -1:2"]
 C ~~~ D["Earliest repeated arrival<br/>3 at index 2; first at 1"]
```

</details>

At index 0, value 8 is new. seen={8}; counts 8:1; output is empty.

At index 1, value 3 is new. seen={8, 3}; counts 8:1, 3:1. No repeated arrival exists yet.

At index 2, value 3 already exists. Its count changes 1 to 2. This is the first repeated arrival, with earlier position 1. The distinct duplicate output becomes [3].

At index 3, value 8 already exists. Its count becomes 2. Append 8, to get [3, 8]. The insertion order of the count map remains 8 then 3.

At index 4, value 3 repeats again. Its count becomes 3. Do not append it again. The two-set version rejects 3 from reported; the count version sees next!=2.

At index 5, value-1 is new. At index 6, it repeats. Append -1 once. The second-arrival output is [3, 8,-1]. Final counts in first-arrival order are 8:2, 3:3,-1:2.

The existence method could have stopped at index 2. The complete count method cannot: it still needs the third 3 and both -1 arrivals. The first-match scan also stops at index 2 because right is the outer loop. If left were the outer loop, it could return 8's later repeat instead.

For 3 copies of 3, there are 3 equal index pairs. Together with 8's pair and -1's pair, the input has 5 equal pairs. That is neither the 3 distinct repeated values nor the 4 extra occurrences. Changing the counting unit changes the answer.

Run [FindDuplicatesDemo](../src/main/java/atlas/hashing/FindDuplicatesDemo.java) to see the implementation's exact output. Tests compare both set and count reports against scans that inspect earlier positions and full-array multiplicity independently.

## Executed demo output

```text
first repeat: Optional[Repeat[value=3, firstIndex=1, repeatedIndex=2]]
any repeat: true
second-arrival order: [3, 8, -1]
first-arrival counts: [Count[value=8, copies=2], Count[value=3, copies=3], Count[value=-1, copies=2]]
```
