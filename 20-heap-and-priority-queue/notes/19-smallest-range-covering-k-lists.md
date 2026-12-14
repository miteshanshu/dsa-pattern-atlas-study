[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 19. Smallest Range Covering K Lists

## The problem in one line

One number from every list has to fit in the narrowest range, so keep the smallest head of every list in a heap and remember the largest head seen: the range from the heap front to that largest head always holds one number from every list, and the narrowest of those ranges is the answer.

## The two readings

| Reading | Keeps | Work |
| --- | --- | --- |
| a heap of one head per list | every list head, and the largest seen | values times log of lists |
| a merged sort and a window | every number with its list, in order | values times log of values |

The heap reading measures its range every round and then advances the list whose head is the front, because that list is the one holding the range back. The merge reading pairs every number with the list it came from, sorts the merge, and slides a window over it while counting how many lists it covers.

## On the lesson runs

| Lists | Range |
| --- | --- |
| the three lesson lists | 20 to 24 |
| 1, 2, 3 three times | 1 to 1 |
| 10 and 11 | 10 to 11 |
| 5, 7, 9 | 5 to 5 |
| the overlapping lists | 1 to 3 |

| Lists | Pops | Windows |
| --- | --- | --- |
| the three lesson lists | 9 | 9 |
| the equal lists | 7 | 7 |
| 10 and 11 | 1 | 1 |
| 5, 7, 9 | 3 | 3 |

A pop is one head taken off the heap and a window is one range measured. The pops and the windows match because every head that comes off is measured before its list advances, and the pushes are one more than the pops minus one, plus one for every list.

## The code

```java
            if (first || largest - low < bestHigh - bestLow) {
                bestLow = low;
                bestHigh = largest;
                first = false;
            }
```

The running maximum is the whole reading. Without it a heap of heads gives the smallest head but not the top of the range, and the range is what the question asks for.

## What it costs

The heap holds one head per list, so each round costs the logarithm of the number of lists and the whole reading costs the total number of values times that, with the running maximum carried in one variable. The merge reading sorts every value once, which costs the values times the logarithm of the values, and then slides a window in one pass. On five lists of two hundred both readings gave a width of 2.

![Diagram: the front, the running maximum and the range](../diagrams/19-smallest-range-covering-k-lists.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One number from every list must fit] --> B[A heap holds one head per list]
  B[A heap holds one head per list] --> C[The largest head sets the top]
  C[The largest head sets the top] --> D[Measure, then advance the list of the front]
```

</details>

## Where to read next

- [Why the running maximum is needed](../explanations/srg-window.md)
- [The reading without a heap](../explanations/srg-sweep.md)
- [Heap and window or a merge](../comparisons/srg-forms.md)
- [The ledger of this row](../worked-examples/srg-ledger.md)
- [Practice route](../problem-sets/srg-practice.md)
- [The guide this row writes](../../patterns/min-heap-running-maximum.md)
