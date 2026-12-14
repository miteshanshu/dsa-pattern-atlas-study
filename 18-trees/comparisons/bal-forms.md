[Trees](../README.md) | [Repository root](../../README.md)

# Balance and search order side by side

| | Balance | Search order |
| --- | --- | --- |
| Fact up | height | lowest and highest |
| Sentinel | minus one | a failed range |
| Fails when | sides differ by two | a value is out of place |
| Cost | one pass | one pass |

## What stays the same

Both are bottom-up checks that return a fact and let a failure travel up, so neither ever rechecks a subtree. The [ledger](../worked-examples/bal-ledger.md) walks the lesson tree through both.

## What changes

The balance check needs one number per subtree, because a height is all the question asks. The search check needs two, because a range has two ends and only the pair can confirm that everything below a node sits on the correct side of it.

![Diagram: one shape, two facts](../diagrams/bal-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The height check counts levels] --> B[The bounds check compares values]
  B --> C[Both return a fact upward]
  C --> D[Both finish in one pass]
```

</details>
