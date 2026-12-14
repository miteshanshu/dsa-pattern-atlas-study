[Backtracking](../README.md) | [Repository root](../../README.md)

# The ledger of one bag

## The bag

Three items, capacity fifty.

- Item zero: weight ten, value sixty.
- Item one: weight twenty, value one hundred.
- Item two: weight thirty, value one hundred and twenty.

The best the bag can carry is two hundred and twenty, which is item one and item two at weight fifty.

## The plain walk, call by call

The walk tries the skip branch first and the take branch second, so the calls arrive in the order below. Each line names the item being decided, the weight already used and the value already carried.

- Call 1: item zero, used 0, value 0.
- Call 2: item one, used 0, value 0, after skipping item zero.
- Call 3: item two, used 0, value 0, after skipping items zero and one.
- Call 4: item three, used 0, value 0. Every item was skipped, so the leaf records 0.
- Call 5: item three, used 30, value 120, after skipping zero and one and taking two. The leaf records 120.
- Call 6: item two, used 20, value 100, after skipping zero and taking one.
- Call 7: item three, used 20, value 100, after taking one and skipping two. The leaf keeps 120.
- Call 8: item three, used 50, value 220, after taking one and two. The leaf records 220.
- Call 9: item one, used 10, value 60, after taking zero.
- Call 10: item two, used 10, value 60, after taking zero and skipping one.
- Call 11: item three, used 10, value 60, after taking zero, skipping one and skipping two. The leaf keeps 220.
- Call 12: item three, used 40, value 180, after taking zero and two. The leaf keeps 220.
- Call 13: item two, used 30, value 160, after taking zero and one.
- Call 14: item three, used 30, value 160, after taking zero and one and skipping two. The leaf keeps 220.

That is fourteen calls, six placements, and a deepest item of three. The best value is two hundred and twenty.

## The bounded walk on the same bag

It makes the same calls in the same order until call nine, because the bound cannot fire while the best value is still low. The best value becomes two hundred and twenty at call eight, and only then does the bound have something to compare against.

- Call 9: item one, used 10, value 60. The value plus everything left is two hundred and eighty, which is above two hundred and twenty, so the walk continues.
- Call 10: item two, used 10, value 60. The value plus everything left is one hundred and eighty, which is not above two hundred and twenty, so the walk cuts here and tries neither branch below it.

That cut removes the branch that would have taken item two on top of item zero, at weight forty and value one hundred and eighty, and the branch below it. The walk finishes at twelve calls with five placements and one cut, and it still answers two hundred and twenty.

## What the two runs say

On this bag the cut saves two calls out of fourteen, because the best value arrives late and little of the tree is left to cut. The nine item run of the lesson is the other end of the same scale, where the bound fires fifty two times, and the ten item run with the ratio order fires twenty nine times while spending eighty one calls.

The ledger shows why the counters move together: a cut only happens after a good answer exists, so a walk that finds its answer late spends most of its calls before the bound is worth anything.

![Diagram: The ledger](../diagrams/branch-and-bound-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Call on an item"] --> B["Bound against best"] --> C["Cut or continue"] --> D["Leaf updates best"] --> E["Counters printed"]
```

</details>
