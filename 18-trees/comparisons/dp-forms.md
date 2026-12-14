[Trees](../README.md) | [Repository root](../../README.md)

# Two shapes of tree answer

## The shapes

Both return something from every subtree and combine it at the parent, and they differ in how much the parent needs to know.

| Shape | What travels up | When it fits |
| --- | --- | --- |
| States | One of a few situations | The parent's choice depends on its children's |
| Aggregate | One number | The answer only needs a total |

## States

A subtree reports which situation it is in, and the parent decides from those. It costs a constant per node and is the only shape that can express a choice, which is why the camera problem needs it.

## Aggregate

A subtree reports one number, such as its sum, and the answer comes from combining it with something known at the top. It is cheaper to write and read, and it fits every question whose answer depends on a total rather than on a choice.

## Which to choose

Ask whether the parent has a decision to make. If it does, the states have to travel up. If it does not, one number is enough, and a table of states would be wasted work.

![Diagram: the two shapes](../diagrams/dp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Does the parent decide] --> B[Then send states]
  B --> C[Or send one number]
  C --> D[Cheaper and simpler]
```

</details>
