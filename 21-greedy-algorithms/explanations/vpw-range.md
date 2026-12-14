# Why a range is enough

## The claim

After reading the first characters of the string, the set of counts of still-open brackets that some reading of the stars can leave behind is an unbroken run of whole numbers. So two numbers, the smallest and the largest, describe the whole set, and no reading has to be chosen.

## Why the set has no holes

Start with the set holding only zero, before any character is read.

An opening bracket moves every count up by one, so a run stays a run. A closing bracket moves every count down by one and throws away the counts that would go below zero, so a run loses its bottom end and stays a run. A wildcard can do all three things, so it keeps each count where it is, moves it up and moves it down, which widens a run into a wider run rather than breaking it.

Every step takes a run of counts to another run of counts, so the set is a run at every point in the string. That is the whole reason a range is enough.

## What the two ends mean

The large end is the count reached by reading every star as an opening bracket so far. If it drops below zero, the character just read was a closing bracket with nothing open even under the most generous reading, so no reading of the string can be valid and the answer is already no.

The small end is the count reached by reading every star as a closing bracket so far, floored at zero because a count cannot go negative. If it is above zero when the string ends, the last characters left more brackets open even under the most generous closing, so no reading balances.

The answer is yes exactly when the large end never drops below zero and the small end finishes at zero. The first condition is checked on every character, the second only at the end.

## What this argument is not

It is not an argument that a single greedy choice is best, which is what most rows in this chapter prove by exchange. Here the local step never chooses at all: a wildcard is carried as two possibilities at once, and the work of choosing is deferred to the two tests at the ends. That is why the row's technique is called min-max balance rather than a greedy pick.

The deferral is safe only because the possibilities form a run. If the reachable counts could be `0` and `2` without `1` between them, a range would claim `1` is reachable when it is not, and the answer could be wrong. The set reading exists to show that this never happens, and the row's tests compare the two readings on every short string rather than trusting the argument alone.

## A worked trace

For `(*))` the run after each character is:

| Character | Smallest | Largest |
| --- | --- | --- |
| `(` | 1 | 1 |
| `*` | 0 | 2 |
| `)` | 0 | 1 |
| `)` | 0 | 0 |

The large end never goes below zero, and the small end finishes at zero, so the string balances. The star was read as an opening bracket in the reading that works, and the range carried that reading without naming it.

For `((*` the run ends at 1 to 3, so the small end is above zero and the string fails: the one star cannot close two openings.

![Diagram: the range reading](../diagrams/vpw-range.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Start with zero open] --> B[An open raises both ends]
    B --> C[A close lowers both ends]
    C --> D[A star lowers one and raises the other]
    D --> E[The largest below zero fails]
    E --> F[The smallest at the end decides]
```

</details>
