[Patterns](../README.md) | [Repository root](../README.md)

# Submask Iteration

## Central idea and why it works

A submask of m is a number whose set bits are all set in m, so the submasks of m are the subsets of its set bits. Subtracting one from a value borrows through its low zeros, and masking the result with m discards every bit m does not own, so the walk from m down to zero visits every submask exactly once and never leaves the mask. The count is two to the popcount of m, which is why a sparse mask is cheap to walk.

The rules:

- Start the submask at the mask itself.
- Step with `sub = (sub - 1) & mask`, never with a plain decrement.
- Use zero before stopping, because the empty submask is a submask.
- Predict the count as two to the popcount, not two to the width.

## Complexity and when to choose it

Two to the popcount steps, one subtraction and one and each, and one number of memory. Choose it when a dynamic program is indexed by a submask, which is what subset-of-a-mask problems need, and prefer it over building the list whenever the submasks are visited once.

## Template implementation

The row's engine: the walk from the mask to zero.

```java
    /** Every submask from the mask itself down to zero, in descending order. */
    public static List<Integer> submasks(int mask) {
        if (mask < 0) {
            throw new IllegalArgumentException("negative mask " + mask);
        }
        List<Integer> found = new ArrayList<>();
        int sub = mask;
        while (true) {
            found.add(sub);
            if (sub == 0) {
                break;
            }
            sub = (sub - 1) & mask;
        }
        return found;
    }
```

## Where it goes wrong

- Stepping with a plain decrement, which leaves the mask.
- Stopping before zero, which drops the empty submask.
- Counting two to the width instead of two to the popcount.
- Masking with the complement, which walks outside the mask.

![Diagram: from the mask to zero](diagrams/submask-iteration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Mask] --> B[Sub equals the mask]
  B --> C[Use the submask]
  C --> D[Sub equals sub minus one and the mask]
  D --> E[Repeat until zero]
  E --> F[Zero is used too]
```

</details>
