# The readings side by side

Four readings answer the same question about a string of brackets and stars. They differ in what they carry and in what they prove.

| Reading | Carries |
| --- | --- |
| Range of counts | two numbers |
| Set of counts | the reachable counts |
| Two-pass counter | two counters |
| Every reading | nothing |

| Reading | Time | Proves |
| --- | --- | --- |
| Range of counts | linear | by the run argument |
| Set of counts | linear times counts | by construction |
| Two-pass counter | linear, two passes | by the two failure rules |
| Every reading | three to the stars | by exhaustion |

## When each one is the right one

The range is the reading to reach for first, because it is the cheapest and its argument is short: the reachable counts never have holes, so the smallest and the largest carry everything.

The set is the reading to reach for when the argument is in doubt. If a wildcard could change the count by two, or a bracket could close two openings, the counts could stop being a run, and the set would show it while the range would answer wrongly.

The two-pass counter is the reading to reach for when the string is long and only the yes or no is wanted. It is the smallest in memory and needs no argument about reachability, only the two failure rules.

The search is the reading the checks use. It is too slow for a long string and it is the only one that cannot be wrong about this question, because it tries everything.

## What they share

All four agree on the lesson, on the statement examples and on every short string the checks try. They also share one shape: each is a single pass, or two, over the characters, and each decides at the end. None of them looks back, which is the property that makes a balance question a greedy question at all.

The difference between them is what a wildcard means. To the range it is a widening, to the set it is three moves, to the two-pass counter it is a plus one in both directions, and to the search it is three separate strings. The same character, four ways of saying the same thing.

## What they cost on a long string

A string of fifty stars balances under every reading that can be asked, and the tests include a run of fifty stars, a single opening bracket followed by forty nine stars, and a closing bracket followed by fifty stars, which must fail. The search cannot be asked about fifty stars at all, since three to the fifty is out of reach, which is exactly why the other three exist.

![Diagram: the readings side by side](../diagrams/vpw-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Four readings of one question] --> B[Range of counts]
    B --> C[Set of counts]
    C --> D[Counter from both ends]
    D --> E[Every reading, by search]
```

</details>
