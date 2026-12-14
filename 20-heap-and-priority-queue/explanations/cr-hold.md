[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the frequent character is held

## The most frequent character is the only real constraint

Every other character has somewhere to go. The one that can block the arrangement is the character that appears most often, because it has to be separated from itself by characters that are not itself, and there may not be enough of them.

So the reading always places the most frequent character that is still available, and the only rule it needs is that the character placed in the previous round cannot be placed now. A max heap gives the most frequent in one read, and the hold takes the previous character out of the heap for exactly one round.

## What happens in a round

| Moment | What happens | What it costs |
| --- | --- | --- |
| the round starts | the largest count is taken | a walk down |
| the character is placed | one copy is used up | nothing |
| the previous character is released | it goes back into the heap | a walk up |
| this character is held | it waits for the next round | nothing |

Releasing the previous character before holding this one is what keeps the heap honest: the heap always holds every character that is allowed to be placed now.

## The lesson run by hand

For aab the heap holds two a's and one b. The first round takes an a and holds it, so the second round must take the b; that releases the a, which the third round takes. Three pops, one push and one hold give aba. For aaab the count of a is three, which is more than the two places that can separate it, so the arrangement is refused before a single character is placed.

![Diagram: hold the character just placed](../diagrams/cr-hold.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Pop the largest count] --> B[Append that character]
  B --> C[Hold it for one round]
  C --> D[Release the character held before]
  D --> E[So the same character never repeats]
```

</details>

## Where to read next

- [The reading without a heap](cr-slots.md)
- [Heap, slots or a sort](../comparisons/cr-forms.md)
- [The row that teaches the reading](../notes/15-reorganise-string.md)
