# The ledger of cases

![Diagram: how the ledger is read](../diagrams/ac-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One row of stalls"] --> B["Three cows, then four"]
 B --> C["The count at the answer"]
 C --> D["Both practice answers"]
 D --> E["Every cell read from the run"]
```

</details>

## Why a ledger

The search, the pass and the two practice problems all return numbers, and a page that carries a number the program never printed drifts away from the code without anyone noticing. Every cell below is a value the demo printed, and a case the demo does not run is left out rather than worked out by hand.

## The row's own search

The stalls are one, two, four, eight, nine, and the demo asks them for three cows and then for four.

| Case | Answer |
| --- | --- |
| Three cows | 3 |
| Four cows | 1 |

The second answer is one, the smallest distance that still separates four cows in that row, which is why the search's floor is zero rather than one.

## The count at the answer

The demo prints the number of cows the pass places at a distance of three.

| Case | Answer |
| --- | --- |
| Cows placed at 3 | 3 |

That is the check the search is built on: three cows fit at a distance of three, and four do not, which is what makes three the largest feasible distance for three cows.

## The two practice problems

| Case | Answer |
| --- | --- |
| Baskets one, two, three, four, seven, three balls | 3 |
| Baskets five, four, three, two, one, a thousand million, two balls | 999999999 |
| Prices thirteen, five, one, eight, twenty one, two, basket of three | 8 |
| Prices one, three, one, basket of two | 2 |
| Prices seven, seven, seven, seven, basket of two | 0 |

The first two are the official examples of the magnetic-force problem and the last three are the official examples of the candy problem. The last row is the case that makes zero a real candidate: when every price is the same, the best basket has a tastiness of zero, and a search that starts at one answers one.

## Where to read next

- [The two readings of one boundary](../comparisons/ac-forms.md)
- [The practice route](../problem-sets/ac-practice.md)
- [Aggressive cows](../notes/05-aggressive-cows.md)
- [Chapter 23](../README.md)
