[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Three forms of one question

## The descent, the paths and the report

The same question has three answers, and the tree decides which one is available.

| Form | What it reads | Cost | Needs the rule |
| --- | --- | --- | --- |
| One descent | one node per level | the depth of the answer | yes |
| Two paths | both paths whole | the two depths added | no |
| Postorder report | every node once | the size of the tree | no |

The descent is the row's subject: the rule names one side per step, so the walk never branches and the answer is the first node that does not send both values the same way. The paths route writes both searches down and compares them, which needs no rule and costs both paths. The postorder report is the general tree's answer: a node reports itself when it is one of the two values, collects the reports of its children, and the first node that hears from both sides is the answer.

## Why the rule buys so much

Without the rule a node cannot decide anything, because both values may be below it in the same subtree and still part far down. The report therefore has to visit every node, and it returns a value up the recursion. With the rule a node decides in two comparisons, and everything on the wrong side is discarded without being read.

The difference is the difference between the depth of the tree and its size. A balanced tree of a million values answers in twenty comparisons by descent and in a million visits by report.

## Choosing between the descent and the paths

The descent is the right default on a search tree. The paths route is the right choice when the question asks for the paths themselves, when the tree is not a search tree, or when the answer has to be explained rather than computed, because the shared prefix is the definition made visible.

The one case where the paths route costs less is a pair that parts near the root of a deep tree: the descent stops at the root, and so do the two paths. Even then the paths route reads the root twice, so it is never cheaper than the descent.

## What each form reports for a value that is absent

The descent answers nothing when both values run out on the same side, and it answers the split node when only one of them is missing. The paths route refuses when both searches end at the same leaf without finding their value, and reports the shared prefix otherwise. The report answers nothing when a value is missing, because no node ever reports it, and it passes up the one value it did find, which is why the judge guarantees that both values exist.

![Diagram: three forms](../diagrams/lca-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One descent: the rule names the side] --> B[Two paths: compare the prefixes]
  B --> C[Postorder: both sides report up]
  C --> D[Only the descent uses the rule]
```

</details>

## Where to read next

[The three cases](../explanations/lca-cases.md) states the decision each node makes, and [the ledger](../worked-examples/lca-ledger.md) holds the counts of all three forms.
