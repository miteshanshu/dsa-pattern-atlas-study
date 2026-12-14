[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap, slots or a sort

## The three ways to an arrangement

| Way | What it needs | Work |
| --- | --- | --- |
| sort the characters by count | the whole string | the alphabet times its logarithm, then one pass |
| even places then odd places | the whole string | the same, with no heap |
| a max heap with a hold | only the counts | the length times the logarithm of the alphabet |

All three refuse the same strings, because the condition is about the largest count and nothing else. What differs is what they need in hand and what they cost.

## When each reading is the right one

A sort is right when the characters are all available and nothing else is wanted. The slot reading is the sort with the placement attached, and it is the shortest of the three. The heap reading is right when the characters arrive over time, or when the same greedy is wanted for a problem where the items cannot be laid out in advance, such as scheduling with a cooldown.

| Question | Reading |
| --- | --- |
| one string, all in hand | even places then odd places |
| characters arriving one at a time | a max heap with a hold |
| the same greedy with a cooldown | a max heap with a waiting queue |
| no two neighbours equal in a stream | a max heap with a hold |

## The hold is the reusable idea

The hold is what makes the greedy safe, and it is the part that travels: a queue of items that may not be used yet is the same idea with a longer wait. That is the shape the next row takes, where the wait is a cooldown rather than a single round.

![Diagram: three ways to an arrangement](../diagrams/cr-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the characters by count] --> B[Max heap with a one round hold]
  B --> C[Even places then odd places]
  C --> D[Both refuse a count above the ceiling of half]
```

</details>

## Where to read next

- [Why the frequent character is held](../explanations/cr-hold.md)
- [The reading without a heap](../explanations/cr-slots.md)
- [The row that teaches the reading](../notes/15-reorganise-string.md)
