[Patterns](../README.md) | [Repository root](../README.md)

# Bitmask Enumeration

## Central idea and why it works

Choosing a subset is a sequence of take-or-skip decisions, one per element, and a binary number of n bits is exactly that sequence written down. Counting the masks from zero to two to the n minus one therefore walks every subset once, with no recursion and no visited set. A set bit at index i means the subset takes the element at index i, and testing the bit costs one and and one shift.

The rules:

- Count masks from zero, so the empty subset is included.
- Stop before two to the n, so no mask is repeated and none is skipped.
- Test the bit at the index, not the value.
- Keep the mask count in a type wide enough for two to the n.

## Complexity and when to choose it

Two to the n masks and n bit tests per mask, so exponential time, which any subset enumeration must spend, and space for the subset being built. Choose it when the elements can be indexed and the count fits a word, and when a subset needs to be named by a number, which is what subset dynamic programming and many bitmask problems exploit.

## Template implementation

The row's engine: count the masks and read each one.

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

- Counting to two to the n inclusive, which adds one mask too many.
- Starting at one, which loses the empty subset.
- Shifting the value instead of the index, which reads the wrong bit.
- Running the walk past about twenty elements, where the mask count stops fitting an `int`.

![Diagram: one mask per subset](diagrams/bitmask-enumeration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Count masks up to two to the length]
  B --> C[Read each mask's set bits]
  C --> D[Set bit takes that value]
  D --> E[Every mask is one subset]
  E --> F[No recursion needed]
```

</details>
