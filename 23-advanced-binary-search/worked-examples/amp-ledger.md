# The ledger of cases

![Diagram: how the ledger is read](../diagrams/amp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One shelf, one demo run"] --> B["Two students, then three"]
 B --> C["The count at the answer"]
 C --> D["Both practice answers"]
 D --> E["Every cell read from the run"]
```

</details>

## Why a ledger

The search, the test and the two practice problems all return numbers, and a page that carries a number the program never printed drifts away from the code without anyone noticing. So every cell below is a value the demo printed, and a case the demo does not run is left out rather than worked out by hand.

## The row's own search

The shelf is twelve, thirty-four, sixty-seven, ninety, and the demo asks it for two students and then for three.

| Case | Answer |
| --- | --- |
| Two students | 113 |
| Three students | 90 |

The second answer is the largest book, which is the floor of the search: three students can each take one book, so no limit below ninety can work.

## The count at the answer

The demo prints the number of students the greedy pass needs at the limit the search returned.

| Case | Answer |
| --- | --- |
| Students needed at 113 | 2 |

That is the check the search is built on. At one hundred and twelve the same pass needs three, which is more than allowed, and that is why one hundred and thirteen is the smallest limit that works.

## The two practice problems

| Case | Answer |
| --- | --- |
| Bag of nine, two operations | 3 |
| Shelf two, four, eight, two, four operations | 2 |
| Houses two, three, five, nine, two to rob | 5 |
| Houses two, seven, nine, three, one, two to rob | 2 |

The first two are the official examples of the bag problem and the last two are the official examples of the house problem, so the row's code is checked against the statements as well as against the harness.

## Where to read next

- [The three minimising tests side by side](../comparisons/amp-forms.md)
- [The practice route](../problem-sets/amp-practice.md)
- [Allocate minimum pages](../notes/04-allocate-minimum-pages.md)
- [Chapter 23](../README.md)
