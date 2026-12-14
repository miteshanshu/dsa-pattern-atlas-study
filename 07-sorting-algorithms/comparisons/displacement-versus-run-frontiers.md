# A heap frontier needs a reason to be complete

[Sorting chapter](../README.md) | [Repository root](../../README.md)

## Sharing a heap does not make two problems the same

In displacement sorting, position bounds tell me which unread values cannot yet be next. In merging sorted runs, each run's own order tells me which values cannot beat its current head. In the stone warm-up, every live stone is eligible, so all live weights stay in the heap.

![Diagram: displacement-versus-run-frontiers](../diagrams/displacement-versus-run-frontiers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Different completeness proofs"]
 space
 B["Displaced array<br/>At most k + 1 contiguous candidates<br/>Position bound excludes later values"]
 space
 C["Sorted lists<br/>One current head per nonempty run<br/>Later nodes cannot beat their head"]
 space
 D["Stone simulation<br/>Every live weight remains eligible<br/>Max heap and reinsertion"]
```

</details>

## Contiguous lookahead versus one head per run

For a k-displaced array, hold at most k+1 read-but-unemitted values. A correct next value cannot originate beyond the read boundary. Input itself need not be divided into sorted runs. O(n log(h+1)) time and O(h) workspace, h=min(n,k+1).

For r sorted lists with N total nodes, hold one current head per nonempty list. Any later node in that list is at least its head. The global minimum must therefore be one of the current heads. After emitting it, advance only that list. O(r+N log(r+1)) is a safe bound including scanning empty heads. The heap has O(min(r,N)) live entries. The native solution here reuses existing list nodes and changes next links; it does not allocate a separate N-node result.

These r and k mean different things. r counts runs. Displacement k bounds distance. A run can contain a value very far from its final global index, so a displacement window based on run count is not justified. Conversely, a k-displaced array need not be prepartitioned into sorted lists.

## The largest-two stone simulation is different again

A max heap exposes the two heaviest live weights. A smash may create a new weight, which must be reinserted before the next choice. Initial sorting once is insufficient because priorities change. A repeated sort is a valid small-input oracle; the heap removes repeated whole-record sorts. O(n log(n+1)) time and O(n) heap storage, with at most n-1 smashes.

## Choosing and refusing a pattern

Use bounded lookahead only with a verified displacement contract. Use run heads only with individually sorted runs. Use dynamic priority storage when updates create new candidates. A heap does not validate any of those promises automatically. General sorting is a clear fallback for arbitrary static arrays, not a failure to recognize an optimization.

[Direct GFG solution](../solutions/nearly-gfg.md), [stone solution](../solutions/nearly-1046.md) and [list solution](../solutions/nearly-23.md) state separate contracts. The Hard list example previews k-way merging; it does not complete the following Merge K Sorted Arrays source row. [Main note](../notes/12-sort-nearly-sorted-array.md).
