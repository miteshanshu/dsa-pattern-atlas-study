[Trees](../README.md) | [Repository root](../../README.md)

# Three ways to build from traversals

## The forms

The same build is written three ways, and they differ in how the split is found.

| Form | Split found by, and its time |
| --- | --- |
| Map and recursion | One lookup, linear |
| Recursion with a scan | A scan per call, linear on a balanced tree and squared on a chain |
| Stack of pieces | One lookup without recursion, linear |

## Map and recursion

The map from value to position is built once, and every call looks its root up. The recursion carries the four bounds of each piece. It is the shortest form to read and the one the row teaches.

## Recursion with a scan

The same recursion without the map, scanning the inorder piece for the root. It is easy to write from the definition and fine on small inputs, but a chain of values turns every scan into a near-full pass, so the cost grows with the square of the values.

## Stack of pieces

A stack holds pieces to build instead of using the call stack, each piece carrying its own bounds and its parent. It avoids deep recursion on a chain, at the price of a stack of pieces that can itself grow to the number of values.

## Which to choose

Map and recursion is the default, because one lookup per node is the cheapest split and the code stays short. The scan form is worth writing only when the input is known to be small or already nearly balanced. The stack form is worth writing when a chain of thousands of values would overflow the language's call stack.

![Diagram: three forms](../diagrams/bld-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One lookup per node] --> B[Or scan each piece]
  B --> C[Or hold the pieces on a stack]
  C --> D[The map is the cheap split]
```

</details>
