# A retained-pair ledger and a splice witness

[Lesson](../notes/09-valid-palindrome.md) | [Chapter](../README.md) | [Root](../../README.md)

## One physical move is not one logical pair

Use ` .A,b:C,a! `. Its indexed characters are 0 space, 1 dot, 2 A, 3 comma, 4 b, 5 colon, 6 C, 7 comma, 8 a 9 exclamation and 10 space. The retained sequence is A, b, C, a. Before any comparison, left=0/right=10 and the settled retained shell is empty.

Skip 0 and 1 because neither belongs to the logical view. Left becomes 2. Skip the space at 10 and exclamation at 9, so right becomes 8. Fold A/a to a/a and retire that pair. Now left=3/right=7. Skip the comma at 3, then the comma at 7. Left=4/right=6 holds b/C. Fold C to c and return the contradiction (4, 6). The colon at 5 is never needed by the comparison, although the earlier alphabet-validation pass already checked it.

This witness does not say deleting either endpoint will fix the whole string. It says these two required mirror partners disagree. To allow a deletion, the task needs an edit budget and the remaining interval must be checked under that budget.

![Diagram: A retained-pair ledger and a splice witness](../diagrams/filtered-mirror-and-splice-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Retained positions 2 and 8: A / a"] --> B["Equal folded pair settles"]
 B --> C["Skip commas at physical 3 and 7"]
 C --> D["Physical 4 and 6: b / C"]
 D --> E["Return mismatch 4,6; no edit claimed"]
 E ~~~ F["Separate splice: ulacfd / jizalu"]
 F --> G["Cross shell u/u, l/l, a/a"]
 G --> H["Cut 3 gives ula + alu"]
```

</details>

[Editable source](../diagrams/filtered-mirror-and-splice-ledger.mmd).

## Empty and one-sided skips

For `!? ,`, every position is excluded. The streaming method only moves left until left==right, then returns no mismatch. It never tries to find a retained value beyond the end. For `!a`, skip the ! and stop at the one retained value. For `a!`, skip the ! from the right and stop at a. For `0P`, neither position is excluded, so false arrives immediately after validation.

The buffered oracle records retained positions first. For the eleven-position example its array prefix is [2, 4, 6, 8]. Pair array indices 0/3, then 1/2, and map them back to original positions. The streaming algorithm visits the same logical pairs without storing the array. This correspondence is why both return exactly the same first outer mismatch.

## One cut, not arbitrary interleaving

For a=ulacfd and b=jizalu, a prefix plus b suffix first compares a[0]=u with b[5]=u. Then a[1]=l with b[4]=l. Then a[2]=a with b[3]=a. The boundaries cross at left 3/right 2. Cut 3 yields a[0..3)+b[3..6)=ula+alu, which is ulaalu. The witness records reversed=false, index=3.

At a genuine cross-source mismatch left/right, a valid cut cannot lie strictly after left and at or before right: then these unequal values would still be mirror partners from different sources. A cut at or before left leaves the whole unresolved interval from the suffix source. A cut after right leaves it from the prefix source. Thus one of those two whole middles must itself be a palindrome. Conversely, if the suffix middle is palindromic, cutting at left joins it to the already matched cross shell. If the prefix middle is palindromic, cut at right+1. This gives both necessity and a concrete witness.

## A failed direction does not settle both

Try the same reasoning with a and b exchanged. The task allows either orientation. xbdef/xecab fails both. A one-character input succeeds because a cut can choose either complete one-character string. The empty-library extension succeeds at cut 0. Different lengths reject because one same index no longer defines the promised equal-length paired positions.

[PalindromeSplice](../src/main/java/atlas/twopointers/PalindromeSplice.java) returns any valid orientation/cut, not the earliest. Its all-cuts baseline may return a different witness. Tests compare existence, bounds and the actual reconstructed palindrome rather than demanding equal witness records. The optimized scan never allocates those reconstructions. The separate oracle deliberately does.

## Revision questions

Why are the mismatch positions 4/6, not 1/2? What makes punctuation free to skip but a retained b expensive to delete? Which cut supplies the whole unresolved suffix middle? Why are there n+1 possible cuts from 0 through n? Why must tests reconstruct a witness instead of comparing it with the baseline's first cut? The [comparison](../comparisons/filtering-edits-and-splice-boundaries.md) keeps these obligations apart.
