[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 13. Enumerate Submasks

## The problem in one line

Every submask of a mask is a subset of its set bits, and subtracting one from a submask and masking again walks all of them from the mask down to zero without ever leaving the mask.

## Why it works

A submask of m has no bit that m does not have. Subtracting one from a number borrows through the low zeros, and masking with m afterwards throws away any bit that m does not own. So the walk never visits a value outside the mask, never repeats one, and reaches zero after exactly two to the popcount steps, which is every submask there is.

The walk costs two to the popcount submasks and one subtraction and one and per step, which is the cheapest way to visit them. It also names each submask as a number, which is what a subset dynamic program indexes by.

## Two routes to the same list

- [Subtracting and masking](../explanations/sb-walk.md) walks the submasks in descending order.
- Taking or skipping each set bit builds the same list in ascending order.

The [comparison](../comparisons/sb-forms.md) puts them side by side, and the [worked ledger](../worked-examples/sb-ledger.md) walks thirteen.

## The code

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

- Stopping before zero, which drops the empty submask that many problems need.
- Looping while the submask is greater than zero without masking, which walks every number below the mask.
- Masking with the complement instead of the mask, which walks outside it.
- Assuming the walk visits the submasks in ascending order, when it descends.

![Diagram: subtract, mask, repeat](../diagrams/13-enumerate-submasks.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Mask thirteen] --> B[Take the mask as the first submask]
  B --> C[Subtract one]
  C --> D[And with the mask again]
  D --> E[Repeat until zero]
  E --> F[Every submask once]
```

</details>
