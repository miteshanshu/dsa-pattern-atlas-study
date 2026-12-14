# Forward merge versus backward merge

## The shared decision

Both routes exploit sorted input runs and consume an exposed head or tail. Each comparison decides which value is safe for the next output slot. Each occurrence is accounted for exactly once. What changes is the relationship between output storage and unread input. [The main note](../04-arrays/notes/21-merge-sorted-arrays.md) gives the complete checked Java and source contract.

## Choose by ownership, not by the number of variables

Fresh output makes forward merge natural. The smallest head belongs in the next prefix slot. When the first array already owns the output and has spare cells at its end, backward merge protects its unread prefix by placing the largest tail. Both use two read positions and a write position. Three variable names do not make the same proof.

![Diagram: forward merge vs backward merge](diagrams/forward-merge-vs-backward-merge.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two sorted input runs"] --> B["Fresh output contract: forward merge"]
 B --> C["Read heads forward; emit smaller"]
 C --> D["Equal keys: take left first"]
 D --- E["Reserved-tail contract: backward merge"]
 E --> F["Read tails backward; emit larger"]
 F --> G["Equal keys: take right first"]
 G --- H["No spare tail: reverse proof does not apply"]
```

</details>

Suppose first live values are [2,4] and second is [1,3]. Fresh output emits 1,2,3,4 without touching either input. Writing 1 directly into first [0] would destroy 2 before reading it. Backward shared output [2,4,_,_] puts 4 at 3, then 3 at 2, then 2 at 1, then 1 at 0. Each write stays beyond the remaining first read index until that prefix empties.

## The equality branch follows output direction

To preserve conceptual first-then-second record order, forward takes first on equal keys. Backward takes second on equal keys because it fills the later slot. Both can be stable. Reversing the comparison without reasoning about direction can make one unstable. Tagged tests compare object identity and exact order, since equal ints hide this distinction.

Equal-id aggregation is a different output contract. [2570](../problem-sets/merge-id-value-streams.md) emits one summed row and advances both streams on equal ids. A normal multiset merge must keep both equal occurrences. A set union would need its own duplicate policy. Decide which result the problem requests before choosing a template.

## Cost and concrete tradeoffs

Fresh merge writes all m+n output values. Its time and returned storage are Theta(m+n). Backward core writes between n and m+n values and can leave the first prefix untouched. Worst-case time is linear and auxiliary storage constant. Public checked validation still scans both live prefixes, so its best case is not the unchecked core's zero-work case when n=0. The backward destination's supplied capacity is not newly allocated scratch space, but it is still required storage.

A copied-prefix forward merge may use O(m) auxiliary space and write back into a caller array. That is distinct from both fresh output and no-buffer backward merge. Without spare tail, do not claim this simple reverse loop solves arbitrary adjacent merging in O(1) space. Sorting the concatenation is more general but discards existing order and adds comparison work. Shifting each inserted element is simple but can be quadratic. Highly unequal lengths can make binary-search-based comparison reduction useful, although output writes remain.

## Common mistakes and source distinctions

Do not confuse array capacity with live length. Do not treat zero as an empty marker. Do not mutate the second array while describing it as read-only. Reject unsupported aliasing before writing. State whether validation scans count in instrumented work. Cornell's proof note uses a copied left buffer; a printed leftover assignment in it reads the wrong array. The source ledger retains the exact reference and independently executed counterexample. Princeton's reverse-copy exercise is a different, explicitly unstable merge, not our spare-tail route.

## Practice and revision

For Easy [88](../problem-sets/merge-sorted-array-spare-tail.md), find reserved cells, prove write>i and use right-first equality. For Easy [2570](../problem-sets/merge-id-value-streams.md), use sorted ids and consume equality from both inputs. Could the output overlap unread input? Is the result a multiset or a sum by id? Is stability requested or observable? What is counted as extra memory? These answers choose the implementation.

Return to [forward pattern](../patterns/two-pointer-ordered-merge.md), [backward pattern](../patterns/reverse-merge-spare-tail.md), [Arrays](../04-arrays/README.md) or the [root](../README.md).
