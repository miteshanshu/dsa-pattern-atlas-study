[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two ways to enumerate submasks

| Route | Steps | Order | Extra memory | When to use it |
| --- | --- | --- | --- | --- |
| Subtract and mask | Two to the popcount | Descending | One number | The walk this row teaches |
| Take or skip each set bit | Two to the popcount | Ascending | The list itself | When the list is wanted in ascending order |

## What separates them

The walk keeps one number and needs no list, so it fits a dynamic program that reads each submask and moves on. Building the list costs the list but gives the submasks in ascending order and is easier to read.

## What they share

Both visit every submask exactly once, which is what the tests check on five hundred random masks and on every mask up to a width of ten. Both include zero.

## Where it goes wrong

- Comparing the two by their order rather than by their contents.
- Using the list when a dynamic program only needs to visit each submask once.
- Assuming the walk is slower, when it is the cheaper of the two.

![Diagram: two routes, the same submasks](../diagrams/sb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Mask] --> B[Subtract and mask again]
  B --> C[Take or skip each set bit]
  C --> D[Both give the same submasks]
```

</details>
