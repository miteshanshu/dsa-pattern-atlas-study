# The ledger of cases

## Why a ledger

The search, the scan and the two practice problems all return numbers, and a page that carries a number the program never printed drifts away from the code without anyone noticing. Every cell below is a value the demo printed, and a case the demo does not run is left out rather than worked out by hand.

## The row's own search

The books are ten, twenty, thirty, forty and fifty, and the demo asks for three readers and then for two.

| Case | Answer |
| --- | --- |
| Three readers | 60 |
| Two readers | 90 |

The second answer is ninety because the shelf totals one hundred and fifty and two readers cannot do better than ninety each, which the split after the third book achieves.

## The count at the answer

The demo prints the number of readers the scan needs at a limit of sixty.

| Case | Answer |
| --- | --- |
| Readers at 60 | 3 |

That is the check the search is built on: at a limit of sixty the shelf needs three readers, and one step below it needs four, which is what makes sixty the smallest feasible limit for three readers.

## The two practice problems

| Case | Answer |
| --- | --- |
| Values three, seven, one, six | 5 |
| Values ten, one | 10 |
| Pairs from ten, one, two, seven, one, three with two pairs | 1 |
| Pairs from four, two, one, two with one pair | 0 |

The first two are the official examples of the array problem and the last two are the official examples of the pair problem. The last row is the case that makes a gap of zero a real answer: two equal values differ by zero, and a search that started its range at one would answer one.

![Diagram: the ledger](../diagrams/ba-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One shelf of books] --> B[Three readers, then two]
    B --> C[The count at a limit]
    C --> D[Both practice answers]
    D --> E[Every cell read from the run]
```

</details>

## Where to read next

- [Three readings of one monotone test](../comparisons/ba-forms.md)
- [The practice route](../problem-sets/ba-practice.md)
- [Book allocation](../notes/06-book-allocation.md)
- [Chapter 23](../README.md)
