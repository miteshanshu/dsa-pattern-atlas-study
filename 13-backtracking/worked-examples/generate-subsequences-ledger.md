# The ledger of the subsequence tree

[Backtracking](../README.md) | [Repository root](../../README.md)

## What this page records

Every number here comes from running the lesson classes and the three practice classes. The demo prints them, and the tests check them again.

![Diagram: the ledger of the subsequence tree](../diagrams/generate-subsequences-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["ab gives 4 answers"] --> B
 B["ab makes 7 calls"] --> C
 C["aba gives 8 answers"] --> D
 D["aba makes 15 calls"] --> E
 E["aba has 6 distinct"] --> F
 F["Empty text gives 1"]
```

</details>

## ab and aba

- ab: 4 answers, 7 calls, depth 2, and the answers in order are the empty string, b, a and ab.
- aba: 8 answers, 15 calls, depth 3.
- aba has 6 different non-empty answers: a, b, ba, aa, ab and aba.
- The count by endings gives 6 for aba, the same as the set.
- The empty text gives 1 answer, 1 call and a depth of 0.
- The formula for three characters is 15, which is the number of calls the tree made.

## The trace of ab

The trace has 7 lines. It shows the answer for the empty string, then the skip of b at position 1, then the answer b, then the skip of a at position 0, then the answer a, then the skip of b at position 1, then the answer ab. Reading it shows that the branch which leaves a character out comes first at every position.

## The practice answers

- 521 with aba and cdc: 3. With aaa and bbb: 3. With aaa and aaa: -1.
- 1930 with aabca: 3. With adc: 0. With bbcbaba: 4.
- 940 with abc: 7. With aba: 6. With aaa: 3.
