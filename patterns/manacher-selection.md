# Selecting centre expansion and Manacher

[Lesson](../05-strings/notes/04-longest-palindromic-substring.md) | [Root](../README.md)

## Recognition cues

The input is fixed text. The requested answer is one contiguous symmetric range. Equality is exact under a stated unit model. These cues suggest centres. The important choice is whether repeating interior comparisons is acceptable.

![Diagram: manacher-selection](../05-strings/diagrams/manacher-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Only checking the whole text?"] --> B["Use the earlier two-end check"]
 B --> C["Need longest substring with moderate input?"]
 C --> D["Expand odd and even centres"]
 D --> E["Need linear worst-case processing?"]
 E --> F["Use clipped mirror radii"]
 F --> G["Need changing input or every output? Reassess cost"]
```

</details>

[Editable source](../05-strings/diagrams/manacher-selection.mmd).

## Why the simpler method often fits

Centre expansion uses constant live auxiliary storage and has a direct correctness argument. It can stop very early when neighbours rarely match. Worst-case quadratic time remains, so repeated text must be part of the decision. Official 5 limits input length to1000, where centre expansion is a reasonable algorithmic candidate; that is a constraint-based choice, not a runtime benchmark guarantee.

## When the mirror state earns its cost

Manacher provides linear worst-case time by retaining two radius arrays and the farthest-right processed palindrome. The extra memory and odd/even boundary conventions need careful review. If the task needs these radii for later static queries, keeping them can be useful. If it only needs a whole-string Boolean, those arrays are unnecessary.

The method is not a general sliding window. A mismatch at one range does not prove that expanding it cannot reveal a larger palindrome. It is not a stack reversal task and does not solve longest palindromic subsequence. It also does not promise sublinear maintenance after text edits.

## Cost of output

One best range is constant-size output. A returned substring has its own output length. All palindrome ranges can number quadratically even though radius storage is linear. Keep preprocessing, query work and requested output size separate when stating complexity.

This tested entry point performs unit decoding and delegates to the odd/even radius engine in the complete lesson class. The helper implementation and proof are part of that class, not omitted work the caller must guess.

## Template implementation

```java
    public static Range manacherUnits(String text) {
        Objects.requireNonNull(text, "text");
        int[] values = new int[text.length()];
        for (int i = 0; i < values.length; i++) values[i] = text.charAt(i);
        return bestRange(calculate(values));
    }
```
