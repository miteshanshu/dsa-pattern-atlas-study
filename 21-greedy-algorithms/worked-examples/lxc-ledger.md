# The ledger

Every line below is what the demo prints, run against the row's own code. Nothing here is worked out by hand.

## The lesson

| Case | Length and value | String |
| --- | --- | --- |
| The lesson | 3, 27 | aay |
| All ones | 5, 5 | aaaaa |
| All zeds | 2, 52 | zz |
| One letter | 1, 26 | z |

The lesson prints `lesson aay feasibility aay brute aay`, so the right-to-left reading, the feasibility reading and the search agree. Length 3 with value 27 leaves 24 over three a's, and the last position takes all of it as y.

`all ones aaaaa feasibility aaaaa` is the smallest sum for its length, where nothing is left over. `all nines zz feasibility zz` is the largest, where both letters are at z. `one letter z feasibility z` is the single-position case.

## The two hundred cases

The demo builds two hundred random cases with lengths up to three and values from the minimum to the maximum for that length, from a fixed seed, and prints `two hundred cases agree 200`: the right-to-left reading, the feasibility reading and the search give the same string on every one.

## The row's own problem

`q1663 lesson aay brute aay` and `q1663 second aaszz feasibility aaszz` record the statement's two examples through the practice class. The second is length 5 with value 73, which leaves 68 over five a's: two z's at the end take 50, and the third position takes 18, which is s.

## The first practice problem

| Case | Array | Result |
| --- | --- | --- |
| First | 3, 2, 1 | 3, 1, 2 |
| Second | 1, 1, 1 | 1, 1, 1 |
| Third | 3, 1, 1, 3 | 1, 3, 1, 3 |

The demo prints `q1053 first [3, 1, 2] brute [3, 1, 2]`, `q1053 second [1, 1, 1] brute [1, 1, 1]` and `q1053 third [1, 3, 1, 3] brute [1, 3, 1, 3]`. The first swaps the last two values, the second has no swap that makes it smaller, and the third swaps its first value with the 1 next to it.

The first case is worth noting: the input 3, 2, 1 is the largest arrangement of its values, so the answer is the previous arrangement and not the input itself. A search that keeps the input as its best answer when nothing better turns up gets that case wrong, which is how the row's own first oracle failed.

## The second practice problem

| Case | String | Points | Score |
| --- | --- | --- | --- |
| First | cdbcbbaaabab | 4 for ab, 5 for ba | 19 |
| Second | aabbaaxybbaabb | 5 for ab, 4 for ba | 20 |

The demo prints `q1717 first 19 brute 19` and `q1717 second 20 brute 20`. The first string pays more for ba, so the reading removes ba pairs first and then ab pairs; the second pays more for ab, so the order flips.

## What the checks add

The ledger records what the demo prints. The tests and the harness record more: every length up to three with every reachable value, two hundred random longer cases, every array of length up to five over three values for the one-swap problem, and two hundred random pair-removal cases against a recursive search over every removal order.

![Diagram: the ledger](../diagrams/lxc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The lesson builds aay] --> B[All a's is the smallest sum]
    B --> C[All z's is the largest]
    C --> D[The previous arrangement is not the input]
    D --> E[The valuable pair goes first]
```

</details>
