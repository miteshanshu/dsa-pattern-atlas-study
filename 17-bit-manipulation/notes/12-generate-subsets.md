[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 12. Generate Subsets

## The problem in one line

An array of n values has two to the n subsets, and counting from zero to two to the n minus one gives one mask per subset, where a set bit means the subset takes the value at that index.

## Why it works

Every subset is a choice, per index, of take or skip, and a mask is exactly that choice written as bits. Counting the masks from zero upward therefore walks every choice once and only once, and the empty subset is the mask with no bits set. No recursion and no visited set are needed, because the counting is the enumeration.

The walk costs two to the n masks and n bit tests per mask, which is the exponential time any enumeration of subsets must spend, and it keeps only the subset it is building.

## Two routes to the same list

- [Counting masks](../explanations/mk-mask.md) tests each bit of each mask.
- Taking or skipping each value builds the list by doubling it, which is the recursion the masks replace.

The [comparison](../comparisons/mk-forms.md) puts them side by side, and the [worked ledger](../worked-examples/mk-ledger.md) walks three values.

## The code

```java
    /** One mask per subset: bit i set means the subset takes the value at index i. */
    public static List<List<Integer>> enumerate(int[] values) {
        require(values);
        int masks = 1 << values.length;
        List<List<Integer>> subsets = new ArrayList<>(masks);
        for (int mask = 0; mask < masks; mask++) {
            List<Integer> subset = new ArrayList<>();
            for (int index = 0; index < values.length; index++) {
                if ((mask & (1 << index)) != 0) {
                    subset.add(values[index]);
                }
            }
            subsets.add(subset);
        }
        return subsets;
    }
```

## Where it goes wrong

- Counting to two to the n instead of two to the n minus one, which adds one mask too many.
- Testing bits with a shift of the value instead of the index, which reads the wrong bit.
- Using a mask walk on more than about twenty values, where the count stops fitting an `int`.
- Forgetting the empty subset, which is mask zero and is a valid subset.

![Diagram: one mask per subset](../diagrams/12-generate-subsets.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values one two three] --> B[Count masks from zero to seven]
  B --> C[For each mask, read its set bits]
  C --> D[Each set bit takes one value]
  D --> E[One subset per mask]
```

</details>
