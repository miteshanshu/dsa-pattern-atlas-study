# Product Except Self Versus Division

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three ways to get the other values

The task is a product of all values except one, for every position. Three forms exist as code in this repository. I did not time them. The costs below come from the loops.

![Diagram: Product Except Self Versus Division](../diagrams/product-self-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Product of the other values"] --> B
 B["Loop per position: O of n each"] --> C
 C["Total divided by the value: needs zero rules"] --> D
 D["Prefix and suffix: O of n, no division"]
```

</details>

[Editable diagram](../diagrams/product-self-methods.mmd).

## The forms side by side

| form | time for every position | extra space | zeros |
| --- | --- | --- | --- |
| loop per position | O(n squared) | O(1) | no case |
| total divided by the value | O(n) | O(1) | needs a count |
| two passes | O(n) | O(1) | no case |
| prefix and suffix cells | O(n) | O(n) | no case |

The loop per position lives in `ProductExceptSelfOracle`. The division form is `exceptSelfByDivision`, the two passes are `exceptSelf`, and the cells are `prefixProducts` and `suffixProducts`, all in `ProductExceptSelf`. The extra space does not count the answer array.

The loop per position is the easiest to get right and is the oracle in the tests. The division form is short but only works when each value divides the total, which is true for integers that are not 0, and it needs the three zero cases. The two-pass form has no cases and keeps one running number. The cell form is the same idea with both arrays kept, which is easier to explain and to print.

## What each practice problem uses

Problem 1822 only needs the sign of the product of the whole array. `SignOfProduct` counts negatives and stops at a zero. It uses neither cell array, and the practice page says that openly.

Problem 1352 keeps prefix products, and a query is one division of two cells. The cells restart after a zero, so the division route is safe, because no cell is ever 0.

Problem 2012 keeps a prefix aggregate and a suffix aggregate, but of a maximum and a minimum, not of a product. `BeautySum` stores the suffix minimum cells and keeps the prefix maximum as one running value.

## When to pick which

- If a value may be 0, or the operation cannot be undone, keep one aggregate from each side.
- If each value divides the product and none is 0, a total with division works, but the two-pass form is as short and has no cases.
- If the array is long and memory matters, use the two-pass form that reuses the answer array.
- If the array changes between questions, none of these is right.

## The relation to the earlier lessons

The sum lessons of this chapter built cells where the combine step was addition, which can be undone by subtraction. The product combine step can only be undone by division, and a zero breaks that. That is why this row keeps a prefix and a suffix and multiplies them, and does not subtract. For the sum case the running variable from the last lesson replaced the suffix array. Here it replaces the suffix array in the same way, and the left pass has to run first.

## A test that ties them together

`ProductExceptSelfTest` checks every position of 3000 random arrays with values from -4 to 4 against the loop oracle, for both the two-pass and the division form, and checks `pre[i] * suf[i + 1]` against the same oracle. So the loop, the division and the two passes agree on the same inputs, zeros included.
