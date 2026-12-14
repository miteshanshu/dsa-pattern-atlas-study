[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 09. Find Single Number

## The problem in one line

Every value in an array appears twice except one, and one pass of XOR leaves that one standing, because a value XOR-ed with itself is zero and zero XOR-ed with anything is that thing.

## Why it works

XOR answers one where the two sides differ and zero where they agree. So `v ^ v` is zero for every value, and `0 ^ v` is `v`. Fold the whole array and every pair cancels itself in some order, whatever the order is, because XOR is commutative and associative. What is left is the value that had no partner.

The fold needs no memory beyond one running value, and it reads each element once, which is the linear time and constant space the problem asks for.

## Two routes to the same value

- [Cancelling by XOR](../explanations/xr-fold.md) reads each value once and keeps one running number.
- Counting keeps a map of how often each value appears and names the one seen once.

The [comparison](../comparisons/xr-forms.md) puts them side by side, and the [worked ledger](../worked-examples/xr-ledger.md) folds four, one, two, one, two step by step.

## The code

```java
    /** Every pair cancels itself, so one pass leaves the single value standing. */
    public static XorStats cancel(int[] values) {
        require(values);
        int running = 0;
        for (int value : values) {
            running ^= value;
        }
        return new XorStats(values.length, (values.length - 1) / 2, running);
    }
```

## Where it goes wrong

- Starting the running value at the first element and folding from the second, which is the same answer but easier to get wrong on a single-element array.
- Using a subtraction or a sum instead of XOR, which does not cancel pairs of unequal values.
- Reading the pair count as the number of values, when a pair costs two values.
- Assuming the single value is positive, when a fold cancels negative values just as well.

![Diagram: pairs cancel, the single remains](../diagrams/09-find-single-number.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Array of pairs and one single] --> B[XOR every value]
  B --> C[Each pair cancels itself]
  C --> D[The single remains]
```

</details>
