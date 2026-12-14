[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 10. Candy Distribution

## The problem in one line

Every child needs one sweet and a child rated higher than a neighbour needs more than that neighbour, so read the ratings once from each side, take the larger of the two bounds at every child, and the two neighbours are satisfied at once.

## The readings

| Reading | What it holds | Work |
| --- | --- | --- |
| two passes | one bound per child | the children, twice |
| the second pass in place | the same array, raised where needed | the children, twice |
| a search | every assignment the rules allow | the children, cubed |

The first two are the row's reading and give the same answer: a left pass fixes the bound the left neighbour demands, and a right pass fixes the bound the right neighbour demands. The third tries every assignment of sweets that satisfies the rules and keeps the smallest total, and it exists to check the other two rather than to be used.

## On the lesson runs

| Case | Sweets | Each child gets |
| --- | --- | --- |
| ratings 1, 0, 2 | 5 | 2, 1, 2 |
| ratings 1, 2, 2 | 4 | 1, 2, 1 |
| ratings 1, 3, 4, 5, 2 | 11 | 1, 2, 3, 4, 1 |
| one child | 1 | 1 |
| a thousand children | 2019 | - |

| Case | Steps |
| --- | --- |
| ratings 1, 0, 2 | 4 |
| sixty children | 118 |
| a thousand children | 1998 |

A step is one child a pass looked at. The lesson takes four because two passes over three children look at two children each, and the thousand takes 1998 for the same reason.

The peak is the case the row turns on. From the left its bounds are 1, 2, 3, 4, 1 and from the right they are 1, 1, 1, 2, 1, so the answer is 1, 2, 3, 4, 1: the rising side is pushed up by the left pass and the falling side by the right pass, and the child at the top is pushed by both.

## Why neither pass is enough

A left pass alone gives the last child of a falling run one sweet, however steep the fall, because it only looks leftwards. A right pass alone gives the first child of a rising run one sweet for the same reason. The row's lesson ratings 1, 0, 2 shows it in three children: from the left the bounds are 1, 1, 2 and the first child is underpaid, and the answer needs 2, 1, 2.

## The code

```java
    /** Reads the ratings from the left and then from the right, and takes the larger bound. */
    public static Run minimum(int[] ratings) {
        int size = ratings.length;
        int[] sweets = new int[size];
        Arrays.fill(sweets, 1);
        int steps = 0;
        for (int at = 1; at < size; at++) {
            steps++;
            if (ratings[at] > ratings[at - 1]) {
                sweets[at] = sweets[at - 1] + 1;
            }
        }
        int total = sweets[size - 1];
        for (int at = size - 2; at >= 0; at--) {
            steps++;
            if (ratings[at] > ratings[at + 1] && sweets[at] <= sweets[at + 1]) {
                sweets[at] = sweets[at + 1] + 1;
            }
            total += sweets[at];
        }
        return new Run(total, steps, sweets);
    }
```

## What it costs

Two passes and one array of bounds, so the children twice and one sweet count per child. The search costs the children cubed because it carries a state per sweet count per child, which is why it is only run on tiny inputs.

![Diagram: Read from both sides and keep the larger bound](../diagrams/10-candy-distribution.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Give every child one sweet] --> B[Read the ratings from the left]
  B[Read the ratings from the left] --> C[Read them from the right]
  C[Read them from the right] --> D[Keep the larger of the two bounds]
  D[Keep the larger of the two bounds] --> E[Both neighbours are satisfied]
```

</details>

## Where to read next

- [Why one pass cannot do it](../explanations/cdy-left-right.md)
- [Why the larger bound is the fewest](../explanations/cdy-bounds.md)
- [Three readings of the same total](../comparisons/cdy-forms.md)
- [The ledger of this row](../worked-examples/cdy-ledger.md)
- [Practice route: a mountain and a wiggle](../problem-sets/cdy-practice.md)
- [Two-Pass Greedy](../../patterns/two-pass-greedy.md)
