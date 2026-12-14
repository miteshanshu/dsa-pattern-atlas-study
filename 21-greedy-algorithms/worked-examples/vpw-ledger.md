# The ledger

Every line below is what the demo prints, run against the row's own code. Nothing here is worked out by hand.

## The lesson

| Case | String | Answer |
| --- | --- | --- |
| The lesson | `(*)` | balances |
| Star as close | `(*))` | balances |
| Star as open | `(*` | balances |
| Close first | `)` | fails |
| Open never closed | `((*` | fails |
| Only stars | `**` | balances |

The lesson prints `lesson (*) range true reachable true brute true`, so all three readings agree on it. The star can close, which is the reading that works.

`(*))` prints `star as close (*)) range true brute true`. `(*` prints `star as open (* range true brute true`. Together they show a star doing both jobs in two different strings.

`)` prints `close first ) range false brute false`, and the range fails on the first character because the large end goes to minus one.

`((*` prints `open never closed ((* range false brute false`, and here the failure comes at the end: the small end is still one, so one star cannot close two openings.

`**` prints `only stars ** range true brute true`, since both stars can be read as nothing.

## The two hundred strings

The demo builds two hundred random strings over brackets and stars, each of length up to eight, from a fixed seed. Two counters are printed for them.

- `two hundred strings agree 200`: the range reading and the search give the same answer on all two hundred.
- `two passes agree 200`: the two-pass counter reading and the range reading give the same answer on all two hundred.

## The row's own problem

`q678 examples true true true false` records the four examples from the statement: `()` balances, `(*)` balances, `(*))` balances, and `(` does not.

## The first practice problem

| Case | String | Result | Removals |
| --- | --- | --- | --- |
| First | `lee(t(c)o)de)` | `lee(t(c)o)de` | 1 |
| Second | `a)b(c)d` | `ab(c)d` | 1 |
| Third | `))((` | empty | 4 |

The demo prints `q1249 first lee(t(c)o)de removals 1`, `q1249 second ab(c)d removals 1` and `q1249 third  removals 4`, where the empty result is what the third string leaves.

`q1249 fewest by search 3` records that the first string has three different answers that each remove one bracket: the last closing bracket can go, and so can either of the two closing brackets whose removal lets the openings pair with the ones further right. The row's code returns the first of those, and the checks compare the number removed rather than the string, since the statement accepts any answer.

## The second practice problem

| Case | String | Longest | Search |
| --- | --- | --- | --- |
| First | `(()` | 2 | 2 |
| Second | `)()())` | 4 | 4 |
| Third | empty | 0 | 0 |

The demo prints `q32 first 2 brute 2`, `q32 second 4 brute 4` and `q32 third 0 brute 0`. The second string is the one that needs both passes: read from the left, the run after the leading closing bracket measures four, and the trailing closing bracket does not extend it.

## What the checks add

The ledger records what the demo prints. The tests and the harness record more: every string of brackets and stars up to length six compared across the three readings and the search, every string of brackets and letters up to length five compared for the fewest removals, and every bracket string up to length nine compared for the longest run.

![Diagram: the ledger](../diagrams/vpw-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The lesson balances] --> B[A star can close or open]
    B --> C[An early close fails]
    C --> D[An open left over fails]
    D --> E[Two hundred strings agree]
```

</details>
