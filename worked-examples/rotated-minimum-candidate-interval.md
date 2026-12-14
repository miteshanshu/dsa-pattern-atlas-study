# Follow every surviving minimum interval

[Minimum lesson](../06-searching-algorithms/notes/10-find-minimum-in-rotated-array.md) · [Pattern](../patterns/pivot-based-minimum-search.md) · [Repository](../README.md)

The array stays unchanged during these traces. Only the closed candidate interval moves. I check which minimum survives after each assignment, rather than checking the final answer alone.

![Diagram: Follow every surviving minimum interval](diagrams/rotated-minimum-candidate-interval.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Start: indices 0 to 6"] --> N1
 N1["7 exceeds 2: keep 4 to 6"] --> N2
 N2["1 is less than 2: keep 4 to 5"] --> N3
 N3["0 is less than 1: keep 4 to 4"] --> N4
 N4["Stop at one candidate; return 0"] --> N5
 N5["No array value was changed"]
```

</details>

## Distinct input with both useful branches

Use `[4,5,6,7,0,1,2]`. Initially low 0, high 6. Mid 3 holds 7 and right 6 holds 2. Since 7>2, the cut lies after 3. Set low 4. The retained values are `[0,1,2]`; value 7 and everything before it cannot be the minimum.

Now low 4, high 6, mid 5. Value 1 is less than right value 2. Mid itself is still a candidate, so high becomes 5. The retained values are `[0,1]`.

Now low 4, high 5, mid 4. Value 0 is less than value 1. Set high 4. The interval has one position. Index 4 and value 0 are returned. Three loop iterations used constant ordinary search storage.

```text
old interval   mid   comparison   next interval
[0,6]          3     7 > 2        [4,6]
[4,6]          5     1 < 2        [4,5]
[4,5]          4     0 < 1        [4,4]
```

If high were set to mid-1 in the last step, the interval would become empty. The algorithm is not eliminating a target after comparing it; mid can itself be the desired minimum.

## No rotation is ordinary input

For `[11,13,15,17]`, `[0,3]` has mid 1, value 13, right 17. Keep `[0,1]`. Its mid 0 has 11<13, so keep `[0,0]`. Return index 0, value 11. There is no need to insist that the initial endpoints form a descending pair.

A singleton `[9]` starts with equal endpoints and executes no iteration. `[2,1]` advances low to 1; `[1,2]` reduces high to 0. These cases check loop progress more clearly than a long array.

## Duplicate equality first hides the side

Use `[1,1,1,0,1]`. At `[0,4]`, mid 2 and high 4 both hold 1. Remove only high, leaving `[0,3]`. Now mid 1 holds 1 and high 3 holds 0. The strict greater comparison moves low 2. At `[2,3]`, mid 2 again holds 1>0; low 3. Return index 3, value 0.

The different array `[1,0,1,1,1]` starts with the same three visible values but needs the other half. That is why the first equal comparison could not justify a half-discard.

## The value is right while the split is different

Use `[1,1,1,2,1]`. `[0,4]` drops high 4 because mid 2 also holds 1. `[0,3]` has 1<2, so high 1. `[0,1]` sees equality and drops high 1. The answer index 0 holds 1. The strict internal drop at 4 was discarded, but another minimum survived. This is correct for a value request and unsafe for a sorted-split request.

## Measure the slow shape

An all-equal array of length 5 visits `[0,4]`,`[0,3]`,`[0,2]`,`[0,1]`,`[0,0]`. Four iterations removed one candidate each. At length 5000 it takes 4999 iterations. Those are loop counts, not claimed wall-clock benchmarks. A trace stores that many step records, while the ordinary duplicate method still uses constant auxiliary storage.

## Run the compiled demo

Run `mvn -pl 06-searching-algorithms test` from the repository root. Then run `java -cp 06-searching-algorithms/target/classes atlas.searching.RotatedMinimumDemo`.

```text
4
0
0:6:3 -> 4:6
4:6:5 -> 4:5
4:5:4 -> 4:4
0
OptionalInt.empty
```

[The demo source](../06-searching-algorithms/src/main/java/atlas/searching/RotatedMinimumDemo.java) uses the compiled library. The final 0 is the duplicate minimum occurrence in the split counterexample. The empty optional is an empty generic value result, not an official judge input. [Practice](../problem-sets/rotated-minimum-practice.md) adds exact official examples and a duplicate follow-up.
