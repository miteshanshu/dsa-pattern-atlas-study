[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

# Branch and Bound and Ordering

## What it is

A search that keeps the best answer it has found, stops a branch as soon as the best that branch could still reach is no better than the answer in hand, and takes its choices in an order that finds a good answer early. The three parts work together: the cut needs a good answer to compare against, and the order is what supplies one.

## When to use it

Use it when the answer is a best value rather than a yes or no, when a partial assignment has a cheap optimistic bound, and when that bound is at least as large as anything the branch can really reach. Do not use it when no bound is cheap to compute, when every best answer has to be listed rather than one of them found, or when the state space is small enough for a table over the capacity or over subsets.

[Editable diagram](diagrams/branch-and-bound-and-ordering.svg)

![Diagram: The pattern](diagrams/branch-and-bound-and-ordering.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Best answer so far"] --> B["Bound the branch"] --> C["Bound below best: cut"] --> D["Order the choices"] --> E["Fewer branches, same answer"]
```

</details>

## Template implementation

The template is a standalone class for a bag of fixed capacity: items with a weight and a value each, and the largest value that fits. It holds three walks on the same tree. The plain walk has no bound. The bounded walk keeps the best value found and cuts a branch whose fractional fill of the remaining room cannot beat it. The ordered walk sorts the items by value per unit of weight first and then runs the same bounded walk. Each walk keeps its counters, so a reader can see what the cut and the order were worth on a given list. A reader swaps the bound for another one and keeps the walk, the best-so-far field and the counters.

```java
/**
 * The largest value a bag of fixed capacity can carry, chosen item by item. The plain walk tries the take branch and
 * the skip branch with no bound. The bounded walk stops a branch when even a fractional fill of the items left cannot
 * beat the best value already found. The ordered walk sorts the items by value per unit of weight first, so the best
 * value is found early and the bound then cuts more branches. The counters of the last run are kept.
 */
public final class BoundedKnapsack {
    private int calls;
    private int takes;
    private int pruned;
    private int deepest;
    private int best;
    private int[] weight;
    private int[] value;
    private int capacity;

    public int plain(int[] weights, int[] values, int limit) {
        reset();
        if (weights == null || values == null || weights.length != values.length || weights.length == 0 || limit < 0) {
            return 0;
        }
        weight = weights.clone();
        value = values.clone();
        capacity = limit;
        walk(0, 0, 0);
        return best;
    }

    public int bounded(int[] weights, int[] values, int limit) {
        reset();
        if (weights == null || values == null || weights.length != values.length || weights.length == 0 || limit < 0) {
            return 0;
        }
        weight = weights.clone();
        value = values.clone();
        capacity = limit;
        walkLoose(0, 0, 0);
        return best;
    }

    public int ordered(int[] weights, int[] values, int limit) {
        reset();
        if (weights == null || values == null || weights.length != values.length || weights.length == 0 || limit < 0) {
            return 0;
        }
        int n = weights.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        java.util.Arrays.sort(order, (a, b) -> {
            long left = (long) values[b] * weights[a];
            long right = (long) values[a] * weights[b];
            return left < right ? -1 : (left > right ? 1 : Integer.compare(a, b));
        });
        weight = new int[n];
        value = new int[n];
        for (int i = 0; i < n; i++) {
            weight[i] = weights[order[i]];
            value[i] = values[order[i]];
        }
        capacity = limit;
        walkBounded(0, 0, 0);
        return best;
    }

    public int calls() { return calls; }

    public int takes() { return takes; }

    public int pruned() { return pruned; }

    public int deepest() { return deepest; }

    private void reset() {
        calls = 0;
        takes = 0;
        pruned = 0;
        deepest = 0;
        best = 0;
    }

    private void walk(int index, int used, int carried) {
        calls++;
        if (index == weight.length) {
            best = Math.max(best, carried);
            return;
        }
        walk(index + 1, used, carried);
        if (used + weight[index] <= capacity) {
            takes++;
            deepest = Math.max(deepest, index + 1);
            walk(index + 1, used + weight[index], carried + value[index]);
        }
    }

    private void walkLoose(int index, int used, int carried) {
        calls++;
        if (carried > best) {
            best = carried;
        }
        if (index == weight.length) {
            return;
        }
        if (carried + rest(index) <= best) {
            pruned++;
            return;
        }
        walkLoose(index + 1, used, carried);
        if (used + weight[index] <= capacity) {
            takes++;
            deepest = Math.max(deepest, index + 1);
            walkLoose(index + 1, used + weight[index], carried + value[index]);
        }
    }

    private int rest(int index) {
        int sum = 0;
        for (int i = index; i < weight.length; i++) {
            sum += value[i];
        }
        return sum;
    }

    private void walkBounded(int index, int used, int carried) {
        calls++;
        if (carried > best) {
            best = carried;
        }
        if (index == weight.length) {
            return;
        }
        if (bound(index, used, carried) <= best) {
            pruned++;
            return;
        }
        walkBounded(index + 1, used, carried);
        if (used + weight[index] <= capacity) {
            takes++;
            deepest = Math.max(deepest, index + 1);
            walkBounded(index + 1, used + weight[index], carried + value[index]);
        }
    }

    private int bound(int index, int used, int carried) {
        int room = capacity - used;
        int reach = carried;
        for (int i = index; i < weight.length && room > 0; i++) {
            if (weight[i] <= room) {
                room -= weight[i];
                reach += value[i];
            } else {
                reach += (int) ((long) value[i] * room / weight[i]);
                room = 0;
            }
        }
        return reach;
    }
}
```

## The three questions to answer before writing the code

What is the best answer in hand, and is it a value some branch really reached. The cut compares against that number, so it has to be achievable and never optimistic.

What is an optimistic bound for a partial assignment, and is it cheap. A bound that costs a full pass over the remaining items at every call can be worse than walking the branch, and the row measures the calls rather than promising a saving.

What order finds a good answer early. The cut is worth what the answer in hand is worth, and the order decides how soon a strong answer arrives. It can also cost, and the six item run of the lesson is the case where the ratio order spends more calls than the plain order.

## What it does not promise

It does not promise a running time, and it does not promise that the cut or the order pays on every input. It does not change the answer: the plain walk, the bounded walk and the ordered walk return the same value on every list the lesson and the tests use.

## Where it is used

- The twentieth lesson of the chapter, [Optimised Backtracking](../13-backtracking/notes/20-optimised-backtracking.md), walks the bag three ways and prints the counters of four lists.
- [Why a cut cannot hide a better answer](../13-backtracking/explanations/branch-and-bound-invariant.md) argues the property the cut depends on.
- [What the lesson code promises](../13-backtracking/explanations/branch-and-bound-contract.md) lists the calls, the refused inputs and the counters.
- [Five readings of one bag](../13-backtracking/comparisons/branch-and-bound-forms.md) puts the three walks and the two references side by side.
- The practice route uses three different bounds: [1981](../13-backtracking/solutions/minimize-the-difference-between-target-and-chosen-elements-1981.md), [2397](../13-backtracking/solutions/maximum-rows-covered-by-columns-2397.md) and [2065](../13-backtracking/solutions/maximum-path-quality-of-a-graph-2065.md).
