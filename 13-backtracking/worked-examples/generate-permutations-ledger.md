# Ledger: three values, both forms

[Backtracking](../README.md) | [Repository root](../../README.md)

## The case

The values are one, two and three. The search should write six orders, and the ledger follows both forms through the same six. The array column is the array the swap form holds, and the flags column is what the used-array form has set at that moment.

![Diagram: Following one branch](../diagrams/generate-permutations-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["[1, 2, 3]"] --> B["Place 1"]
 B --> C["Place 2 then 3"]
 C --> D["Record 1 2 3"]
 D --> E["Undo 3, place 3 then 2"]
 E --> F["Record 1 3 2"]
 F --> G["Undo to the top"]
 G --> H["Next first value"]
```

</details>

## The swap form, line by line

- Level zero holds the array one, two, three and picks slot zero three times.
- First pick keeps one in front, so the array stays one, two, three. Level one then picks two, and level two records one, two, three. Back at level one the next pick swaps two and three, and level two records one, three, two.
- Second pick at level zero swaps one and two, so the array becomes two, one, three. Level one records two, one, three, then swaps to two, three, one and records that.
- Third pick at level zero swaps one and three, so the array becomes three, two, one. Level one records three, two, one, then swaps to three, one, two and records that.
- Every swap is undone on the way back, so the caller's array is one, two, three again when the call returns.

The order written is one two three, one three two, two one three, two three one, three two one, three one two. Six records, sixteen calls, and the deepest call placed three values.

## The used-array form, line by line

- Level zero tries one, two and three in that order, setting the flag of the value it takes.
- With one taken, level one tries two then three, which gives one two three and then one three two.
- With two taken, level one tries one then three, which gives two one three and then two three one.
- With three taken, level one tries one then two, which gives three one two and then three two one.
- Every flag is cleared on the way back, so the flags are all false again when the call returns.

The order written is one two three, one three two, two one three, two three one, three one two, three two one. Six records, sixteen calls, and the same depth.

## Where the two lists part

The two lists hold the same six orders and differ only in the last two entries, because the swap form reaches three two one before three one two while the used-array form reaches them in the other order. That is the difference the contract page warns about: the answers are a set, and the sequence inside the list is not promised. The demo prints both lists, and the tests compare them as sorted text.

## A case with a repeat

For the values one, one and two the plain search writes six orders, and two of them repeat. Both fixes keep three: one one two, one two one, and two one one. The used-array form reaches them by skipping the second copy while the first is still free, and the swap form reaches them by remembering the values already tried in the current slot.
