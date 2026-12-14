# Emission, elimination and counting are different

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Endpoint emission

For `[-3,-3,0,3]`, the two endpoint magnitudes first tie at 3. Take the right 3 and write 9 at slot 3. Then take the left-3 and write 9 at slot 2. The next -3 writes 9 at slot 1. Finally 0 writes 0 at slot 0. Output `[0,9,9,9]` keeps all three occurrences producing 9. The order of equal squared values does not expose their original identities.

A split merge for this input starts with negative index 1 and nonnegative index 2. It compares 9 against 0 and emits 0 first. When the right stream reaches 3, both next squares are 9; either numeric tie order is valid. It still emits four outputs. The two algorithms move in different directions but preserve the same multiset.

## Endpoint elimination for closest values

For `[1,2,3,4,5]`, target 3 and k 4, distances at the ends both equal 2. We must keep the smaller value on a tie, so discard 5, not 1. Stop after one removal. The surviving interval `[1,2,3,4]` is already sorted. This algorithm does not output the farthest endpoint. It removes it from the answer candidates.

For `[-6,-2,0,3,5]`, target 1 and k 3, discard -6 because distance 7 exceeds 4. Then discard 5 because distance 4 exceeds 3. The result is `[-2,0,3]`. Two removals plus copying three values is five units of output/removal work, not a claim that materializing the answer costs only n-k.

## Pair counting at one threshold

Sort `[1,6,1]` into a private copy `[1,1,6]`. At threshold 0, right 0 adds 0 pairs. Right 1 adds 1 pair with the earlier 1. Right 2 moves left to 2 and adds 0. Count 1 means exactly one index pair has distance at most 0.

At threshold 5, left stays 0 through the scan. Right 1 adds 1 and right 2 adds 2, total 3. Binary search asks for the smallest threshold whose count reaches the rank. For rank 3, the answer is 5. It does not choose a maximum endpoint square or discard the farther value. Each earlier index in the valid window is a distinct partner.

## Actual compiled output

```text
input: [-6, -2, 0, 3, 5]
endpoint squares: [0, 4, 9, 25, 36]
comparisons=5, writes=5
split merge: [0, 4, 9, 25, 36]
closest 3 to 1: [-2, 0, 3]
third distance in [1,6,1]: 5
minimum int squared: 4611686018427387904
```

This is stdout from [MagnitudeFrontiersDemo](../src/main/java/atlas/twopointers/MagnitudeFrontiersDemo.java), not manually invented output. The final line checks the arithmetic boundary that int multiplication cannot represent.

## Check the counterexamples

With `[2,-3,1]`, an unchecked endpoint method writes 4 last, then 9 before it, leaving a descending final pair. The sorted-input premise failed. With `[-4,-1,3]`, a same-array write of 16 over the last 3 destroys input still unresolved. With `[-2,2]`, a set stores one 4 instead of two. With minimum int, `Math.abs(int)` returns a negative value. These fail for different reasons; a passing happy-path trace does not rule them out.

The automated suite checks empty/singleton/mixed-sign arrays, equal magnitudes, full int values, output ownership, rejection behavior, pair multiplicity and preserved input. Independent BigInteger squaring and direct pair enumeration are separate from the fast implementations.

## Diagram

![Diagram: Emission, elimination and counting are different](../diagrams/magnitude-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Input -3 -3 0 3"] --> B["Tie at magnitude 3<br/>right occurrence writes 9"]
 B --> C["Left occurrence writes 9"]
 C --> D["Next left occurrence writes 9"]
 D --> E["Final 0 writes 0"]
 E --> F["0 9 9 9<br/>four inputs four outputs"]
```

</details>

[Diagram source](../diagrams/magnitude-ledger.mmd) | [Practice](../problem-sets/magnitude-practice.md)
