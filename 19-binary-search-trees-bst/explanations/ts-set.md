[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# A set of the values already read

## The question each node asks

The set form turns the pair question into a membership question at every node: the value that would complete the pair is the target minus this value, and the set answers whether that value has already been read. If it has, the pair is complete; if it has not, the current value is stored and the walk continues.

The order of the walk does not matter, because the question is about membership and not about position. A preorder walk, a level walk and an in-order walk all answer it, and the count of nodes read is the same for the same tree and target.

## The counts on the lesson tree

| Target | Found at | Reads | Lookups |
| --- | --- | --- | --- |
| 60 | the fortieth value | 4 | 4 |
| 90 | the fortieth value | 4 | 4 |
| 100 | the sixtieth value | 5 | 5 |
| 95 | never | 7 | 7 |

The walk reads fifty, thirty, twenty and forty before the pair of sixty completes, because forty's complement is twenty, which is already in the set. The pair of one hundred completes at sixty, whose complement is forty.

## Why it stops early and the ordered form does not

The set learns the answer as soon as the second value of a pair arrives, and the second value can arrive anywhere in the walk. The ordered form has to build the whole order before the pointers can start, so its reads never depend on the target.

The price is the set itself: it holds every value read so far, which is the size of the tree in the worst case, exactly like the ordered form's list. Neither form is cheaper in space; they differ in when they can stop.

## Where the set wins and where it loses

The set wins when the pair is found early and the tree is large, because it stops at the second value. It wins outright on a tree that is not a search tree, where no order exists. It loses when the pair is absent or when the pair sits at the far end of the walk, because then it reads every node and keeps every value, and the ordered form does the same with the same space.

A caller that wants the pair's values rather than a yes or no gets them from the ordered form directly, and from the set form by remembering which value completed the pair.

![Diagram: the set](../diagrams/ts-set.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read a value] --> B[Ask for the target minus it]
  B --> C[In the set: the pair is complete]
  C --> D[Not in the set: store it and go on]
```

</details>

## Where to read next

[The two pointers](ts-pointers.md) answer the same question from the order, and [the forms](../comparisons/ts-forms.md) compares the three readings.
