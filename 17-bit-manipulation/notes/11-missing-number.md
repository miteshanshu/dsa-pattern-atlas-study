[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 11. Missing Number

## The problem in one line

An array holds every value from zero up to its own length except one, and the absent value is the fold of the indices against the fold of the array, because every value that appears cancels itself.

## Why it works

The indices zero up to the length are exactly the values that should be there. Folding the indices and folding the array and then folding the two results together cancels every value that appears in both, because a value XOR-ed with itself is zero. The only value left is the one that appears once: the absent one.

The fold also keeps the problem's two promises. It reads the array once, so it is linear, and it keeps one number, so it is constant extra space. The arithmetic route reaches the same answer with a sum, which costs more room than an `int` when the length grows.

## Two routes to the same value

- [Folding the indices against the array](../explanations/ms-xor.md) reads everything once and keeps one number.
- Subtracting the array's sum from the sum of zero up to the length gives the same value with a wider accumulator.

The [comparison](../comparisons/ms-forms.md) puts them side by side, and the [worked ledger](../worked-examples/ms-ledger.md) finds two in three, zero, one.

## The code

```java
    /** The indices hold every value once, so folding them against the array leaves the absent one. */
    public static MissStats byXor(int[] values) {
        require(values);
        int fold = 0;
        for (int index = 0; index <= values.length; index++) {
            fold ^= index;
        }
        for (int value : values) {
            fold ^= value;
        }
        return new MissStats(values.length * 2 + 1, fold, fold);
    }
```

## Where it goes wrong

- Folding only the array, which leaves the XOR of every present value and not the absent one.
- Folding the indices from one instead of zero, which leaves the answer off by the absent value's own bit.
- Accepting a value outside zero up to the length, which breaks the cancellation the route depends on.
- Using the sum route on a long array with a narrow accumulator, where it can overflow.

![Diagram: fold the indices, fold the array, the absent value remains](../diagrams/11-missing-number.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values from zero up to the length] --> B[Fold the indices]
  B --> C[Fold the array]
  C --> D[The two folds cancel]
  D --> E[The absent value remains]
```

</details>
