# Practice route for Subsets With Duplicates

[Backtracking](../README.md) | [Repository root](../../README.md)

## One problem of each difficulty

- Easy 2506 Count Pairs Of Similar Strings. Two words are similar when they hold the same letters; count the similar pairs.
- Medium 954 Array Of Doubled Pairs. Decide whether the array can be split into pairs where one value is twice the other.
- Hard 1655 Distribute Repeating Integers. Decide whether every customer can be given its quantity of equal integers.

![Diagram: the practice route](../diagrams/subsets-with-duplicates-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Easy 2506 Similar Strings"] --> B
 B["Sort letters, drop repeats"] --> C
 C["Medium 954 Doubled Pairs"] --> D
 D["Count values, visit by size"] --> E
 E["Hard 1655 Distribute Integers"] --> F
 F["Serve largest first, skip equals"]
```

</details>

## The official contracts

- 2506 has 1 to 100 words of 1 to 100 lowercase letters.
- 954 has 2 to 30000 values from -100000 to 100000, and the length is even.
- 1655 has 1 to 100000 values from 1 to 1000, at most 50 distinct, and 1 to 10 customers with quantities up to 100000.

All three are free and none of them was used in the Handbook or in the Atlas before this row.

## How each problem fits

- 2506 is the technique exactly: sort the letters of a word, drop the repeats, and the key of the word is its set of letters.
- 954 sorts the values by absolute value and then uses the count of each value, so copies of a value are consumed in order. It is a matching problem and not a subset enumeration, and the page says so.
- 1655 is the skip inside a search: the customers are served largest first, and a value whose remaining count equals one already tried at the same step is skipped.

## What is checked and what is not

- 2506 is checked against a letter set comparison on 200 random word lists, and against the three official examples.
- 954 is checked against a search over every matching on 200 random arrays of up to 8 values, and against the three official examples.
- 1655 is checked against a search over every assignment of customers to values on 200 random cases, and against the three official examples.
- The full official sizes of 954 and 1655 are not checked against an oracle, since the oracles are exponential.
- No online judge verdict is claimed for any of the three, and the saved official data carries no Java method templates, so the method names follow the official problem names.

## The order of the work

1. Write the plain recursion for 1, 2 and 2 by hand and count 8 answers with two repeats.
2. Add the sort and the skip and count 6 answers.
3. Check the closed count of 2 times 3 against the answer.
4. Solve 2506 with the sorted key, then check it against letter sets.
5. Solve 954 with the counts, then check it against the matching search.
6. Solve 1655 with the descending order and the skip, then check it against the assignment search.

## The honest edges

- 954 is a matching problem: sorting and the counts of copies are the technique, but no subset is enumerated.
- 1655 needs the skip and the descending order to stay fast, and the oracle covers only small cases.
- The depth is small in all three, so no thread with a larger stack is needed.
