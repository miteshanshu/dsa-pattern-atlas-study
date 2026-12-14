# Character Frequency / Category Counting

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Keep one running count per category, with one leading zero cell, so that the count of a category in any inclusive range `[l, r]` is `prefix[r + 1] - prefix[l]`. Each cell is the previous cell plus one when the character belongs to the category, so by induction `prefix[i]` counts the first `i` characters, and the difference of two prefixes counts exactly the range between them. A table of one row per letter answers questions about every letter at once, such as how many letters occur an odd number of times. The same count-then-sum shape also works when the categories are values, such as the frequency of a word's smallest letter, and the sum runs over those values. This is the counting form of the sums in [Prefix Sum Precomputation](prefix-sum-precomputation.md), and it differs from [Counting Array for Characters](character-counting-array.md), which counts a whole string once and has no range.

## Recognition clues, uses and preconditions

Choose this when the same unchanging sequence is asked many questions of the form how many items of a kind lie in this range, and the kinds are few and known: the letters, a plate and a candle, or small bucket values. The sequence must not change between questions, and the alphabet must be small enough that a row per category fits in memory. A task that edits the string between questions needs a structure with updates.

## Implementation contract

The lesson's class rejects a null string, a character outside the alphabet it builds for, a null table, a category outside the table, a negative start, an inverted range and an end past the string, before reading any cell. Counts are kept in `int`, and every array has one leading zero cell. The template below is the minimal shape to adapt.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
/** Template: prefix count arrays keep a running count per category, so any range count is two cells subtracted. */
public final class PrefixCountTemplate {
    private PrefixCountTemplate() { }

    /** The table for lowercase letters: table[c][i] counts letter 'a' + c in s[0..i-1]. */
    public static int[][] letterTable(String s) {
        int[][] table = new int[26][s.length() + 1];
        for (int i = 0; i < s.length(); i++) {
            for (int c = 0; c < 26; c++) table[c][i + 1] = table[c][i];
            table[s.charAt(i) - 'a'][i + 1]++;
        }
        return table;
    }

    /** How many times letter 'a' + c appears in the inclusive range [l, r]. */
    public static int letterCount(int[][] table, int c, int l, int r) {
        return table[c][r + 1] - table[c][l];
    }

    /** One category as a single running count: prefix[i] counts characters equal to mark in s[0..i-1]. */
    public static int[] categoryPrefix(String s, char mark) {
        int[] prefix = new int[s.length() + 1];
        for (int i = 0; i < s.length(); i++) prefix[i + 1] = prefix[i] + (s.charAt(i) == mark ? 1 : 0);
        return prefix;
    }

    /** How many marked characters sit in the inclusive range [l, r]. */
    public static int rangeCount(int[] prefix, int l, int r) {
        return prefix[r + 1] - prefix[l];
    }
}
```

## Cost and limits

Building one category costs O(n) time and space, building a table for an alphabet of size `a` costs O(a * n), and each range question costs O(1) per category it asks about. The arrays are stale after any edit to the string. When memory is tight and the question is only about parity, a rolling parity mask can replace the table, and this guide does not cover it.

![Diagram: the pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-count-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the categories"] --> B
 B["One running count per category"] --> C
 C["Range count is two cells"] --> D
 D["Read the answer from the counts"]
```

</details>


## Where it is used

The lesson [Prefix Count Arrays](../11-prefix-sum-and-difference-arrays/notes/16-prefix-count-arrays.md) walks the proof, the contract and the mistakes, and practices the template on problems 2055, 1177 and 1170. The chapter's [Range Sum Query lesson](../11-prefix-sum-and-difference-arrays/notes/02-range-sum-query.md) is the sum form of the same subtraction.
