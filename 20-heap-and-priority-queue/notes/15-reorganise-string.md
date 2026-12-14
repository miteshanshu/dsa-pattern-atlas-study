[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 15. Reorganise String

## The problem in one line

No two neighbours may be equal, so the most frequent character is the one that decides everything: take it first, hold it back for one round, and the greedy placement never repeats a character.

## The two readings

| Reading | What it keeps | Work |
| --- | --- | --- |
| a max heap with a one round hold | the counts, with the most frequent at the front | the characters times the logarithm of the alphabet |
| even places, then odd places | the characters in order of count | the characters, once each |

The heap reading takes the most frequent character, appends it, and holds it so the next round must place something else. The slot reading needs no heap: it lays the characters out by count into the even places first and the odd places after, which separates every pair by construction.

## On the lesson runs

| Input | Heap | Slots |
| --- | --- | --- |
| aab | aba | aba |
| aaab | none | none |
| vvvlo | vlvov | vlvov |
| a | a | a |
| aaabbb | ababab | ababab |

| Input | Pops | Pushes | Holds |
| --- | --- | --- | --- |
| aab | 3 | 1 | 1 |
| vvvlo | 5 | 2 | 2 |
| aaabbb | 6 | 4 | 4 |
| a | 1 | 0 | 0 |

A pop is one character taken from the heap, a push is a held character going back in, and a hold is a character kept out of the next round. A string is refused when one character appears more often than the places that can separate it, which is when its count passes the ceiling of half the length.

## The code

```java
            if (held != null && held[0] > 0) {
                heap.add(held);
                pushes++;
            }
            if (top[0] > 0) {
                held = top;
                holds++;
            } else {
                held = null;
            }
```

The hold is the whole trick. Without it the heap would hand back the same character on the next round and the arrangement would repeat; with it, the character that was just placed is out of reach until something else has been placed.

## What it costs

The heap holds at most one entry per distinct character, so a round costs the logarithm of the alphabet and the whole arrangement costs the length times that. On a thousand characters over twenty-six letters the heap reading made 1000 pops, 974 pushes and 974 holds, and both readings produced a text with no two neighbours equal and the same counts as the input.

![Diagram: take the most frequent and hold it](../diagrams/15-reorganise-string.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[No two neighbours may be equal] --> B[Take the most frequent character]
  B --> C[Hold it back for one round]
  C --> D[Place the held character instead]
  D --> E[Every round separates the frequent one]
```

</details>

## Where to read next

- [Why the frequent character is held](../explanations/cr-hold.md)
- [The reading without a heap](../explanations/cr-slots.md)
- [Heap, slots or a sort](../comparisons/cr-forms.md)
- [The ledger of this row](../worked-examples/cr-ledger.md)
- [Practice route](../problem-sets/cr-practice.md)
- [The guide this row writes](../../patterns/max-heap-greedy-refill.md)
