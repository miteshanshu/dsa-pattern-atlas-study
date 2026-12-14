[Backtracking](../README.md) | [Repository root](../../README.md)

# Optimised Backtracking

## The row and what it asks

The row of the PDF is Optimised Backtracking and its techniques are Branch and Bound, Early Pruning and Choice Ordering. All three are about spending less on a search that already works. The search keeps the best answer it has found, cuts a branch as soon as the best that branch could still reach is no better than the answer in hand, and takes the choices in an order that finds a good answer early so the cut has something strong to compare against.

The lesson uses one question: a bag of fixed capacity and a list of items with a weight and a value each. Choose items to carry the largest total value without passing the capacity. It is small enough to count by hand, it has an exact table answer to check against, and the same three ideas run on it without the complications of a real problem.

## The three walks of the lesson

The plain walk decides one item at a time, trying the skip branch and then the take branch, and records the value at every leaf. It has no idea which branches are worth walking, so it visits every node of the tree.

The bounded walk keeps the best value found so far and stops a branch when the value in hand plus a loose fill of the items still to come cannot beat it. The loose fill is the fractional bound: fill the remaining room with whole items while they fit, then take a fraction of the next one. That number is never smaller than the best a branch can really reach, which is what makes it safe to cut on.

The ordered walk sorts the items by value per unit of weight, largest first, and then runs the bounded walk. The order does not change the answer. It changes how soon a good answer is found, and so it changes what the bound is worth.

## The four lesson runs

The first run is three items of weight ten, twenty and thirty with values sixty, one hundred, and one hundred and twenty, capacity fifty. All three walks answer two hundred and twenty, which is the twenty and the thirty. The plain walk spends fourteen calls and makes six placements; the bounded walk spends twelve calls, makes five placements and cuts one branch, at the moment the value in hand plus everything left is one hundred and eighty against a best of two hundred and twenty. The ordered walk on this list spends the same twelve calls, because the given order is already the ratio order and the sort changes nothing.

The second run is nine items with capacity twenty five. All three walks answer forty seven. The plain walk spends six hundred and twenty nine calls and makes two hundred and twenty five placements. The bounded walk spends four hundred and seventy six calls, makes one hundred and fifty six placements and cuts fifty two branches. The ordered walk spends one hundred and fifty one calls, makes fifty six placements and cuts thirty seven branches.

The third run is ten items with capacity thirty. All three answer thirty seven. The plain walk spends one thousand five hundred and fifty one calls and makes six hundred and twenty nine placements. The bounded walk spends one thousand and twenty three calls with one hundred and fifty six cuts. The ordered walk spends eighty one calls with twenty nine cuts, and it reaches all ten items, because the ratio order puts the light and valuable items first.

The fourth run is six items with capacity sixty. All three answer one hundred and six. Here the bounded walk spends fifty four calls and the ordered walk spends sixty two, so the order that helps most on the nine item run costs more on this one. The row prints that rather than hiding it.

![Diagram: The three levers](../diagrams/20-optimised-backtracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain walk: every branch"] --> B["Keep the best answer"] --> C["Bound the branch"] --> D["Cut what cannot win"] --> E["Order the choices"] --> F["Good answer early"] --> G["Fewer calls, same answer"]
```

</details>

## What the bound is

At a call the walk has taken some items, spent some of the capacity and carried some value. What is left to decide is the items from the next one onward and the room that remains. The bound fills that room greedily by value per unit of weight, taking whole items while they fit and a fraction of the item that does not fit.

The number it returns is the best that branch could reach if items could be cut, so it is at least the best that branch can reach with whole items. Cutting a branch whose bound is no better than the best value already carried therefore throws away nothing that could have improved the answer. That is the whole argument, and it is why the answer does not change when the cut is added.

## Why ordering changes the count

The bound is only useful when the best value in hand is already good. On the nine item run the ratio order finds a strong answer in the first few calls, so most later branches are cut at once: one hundred and fifty one calls against four hundred and seventy six. On the six item run the ratio order reaches a weaker answer first and the cut fires less, so it spends sixty two calls against fifty four.

Ordering is a choice about the order of the work, not a proof about the answer. It can pay, it can cost, and the row measures both.

## What the row does not promise

The search stays exponential. A bound and an order make the tree smaller on these lists and they claim nothing about the worst case. The three walks answer the same question, and only the bounded and the ordered one are allowed to skip work.

The row also does not claim the fractional bound is the only bound. It is the one that fits a bag, and the practice problems use different ones: a distance that can only grow, a count of columns that are still available, and a quality that can only shrink.

## Where the numbers come from

Every count on this page is printed by the demo class of the lesson against the four lists. Two references answer the same question without any cut: a table over the capacity, filled one item at a time, and an enumeration of every subset of the items. Both agree with all three walks on two hundred random lists in the demo and three hundred more in the tests.

## What to read next

- [Why a cut cannot hide a better answer](../explanations/branch-and-bound-invariant.md) argues the property the bound depends on.
- [What the lesson code promises](../explanations/branch-and-bound-contract.md) lists the calls, the refused inputs and the counters.
- [Five readings of one bag](../comparisons/branch-and-bound-forms.md) puts the three walks and the two references side by side.
- [The ledger of one bag](../worked-examples/branch-and-bound-ledger.md) walks the three item case call by call, in both orders.
- [The practice route](../problem-sets/branch-and-bound-practice.md) has three problems that cut a search with three different bounds.
