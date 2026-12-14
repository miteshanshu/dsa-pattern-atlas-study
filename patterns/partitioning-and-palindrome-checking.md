# Partitioning + Palindrome Checking

[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

## What it is

A depth first walk that cuts a text into pieces, taking a piece only when it reads the same forwards and backwards, and recording the cut when the text runs out. The pieces are tried shortest first from the current position, so the walk decides one cut position at a time. The pattern is the one behind every question that asks which ways a text can be cut into palindromes, how many ways there are, or how finely it has to be cut.

## When to use it

Use it when the answer is a set of cuts of a text, or a count of them, and each piece has to be a palindrome. Do not use it when the pieces may be rearranged, because then only the counts of the letters matter, and do not use it when the answer is only the number of cuts, because a table over positions answers that without listing anything.

[Editable diagram](diagrams/partitioning-and-palindrome-checking.mmd) | [SVG](diagrams/partitioning-and-palindrome-checking.svg)

![Diagram: The pattern](diagrams/partitioning-and-palindrome-checking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A text and a start position"] --> B["Try a piece length"]
 B --> C["Read the piece both ways"]
 C --> D["Refused: try the next length"]
 D --> E["Accepted: recurse from its end"]
 E --> F["Text runs out: record the cut"]
 F --> G["Take the piece back"]
```

</details>

## Template implementation

The template is a standalone class: it holds the text, the pieces of the cut being built, and the answers. The piece is read before the call that takes it, which is why the walk needs no mark and no undo.

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Partitioning with a palindrome check, standalone: extend the current cut one piece at a time, keep a
 * piece only when it reads the same forwards and backwards, and record the cut when the text runs out.
 */
public final class PalindromePartitionTemplate {
    public static List<List<String>> partitions(String text) {
        List<List<String>> out = new ArrayList<>();
        step(text, 0, new ArrayList<>(), out);
        return out;
    }

    private static void step(String text, int start, List<String> current, List<List<String>> out) {
        if (start == text.length()) {
            out.add(new ArrayList<>(current));
            return;
        }
        for (int end = start + 1; end <= text.length(); end++) {
            if (!reads(text, start, end)) continue;
            current.add(text.substring(start, end));
            step(text, end, current, out);
            current.remove(current.size() - 1);
        }
    }

    private static boolean reads(String text, int start, int end) {
        int left = start;
        int right = end - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(partitions("aab"));
    }
}
```

## The three mistakes

- Reading the piece after the call instead of before it puts pieces that are not palindromes into the cut, and the answers then carry them.
- Passing the wrong end position to the next call, usually the piece length instead of the position after it, repeats letters or skips them.
- Recording the list itself instead of a copy of it lets the next piece change an answer that was already recorded, so every answer ends up the same.

## Where it appears

The pattern is the row's own technique, so the Palindrome Partitioning lesson in [chapter 13](../13-backtracking/README.md) is the worked example. The [invariant](../13-backtracking/explanations/palindrome-partition-invariant.md) and [contract](../13-backtracking/explanations/palindrome-partition-contract.md) pages of that lesson argue the two properties this template depends on, and the [comparison](../13-backtracking/comparisons/palindrome-cut-forms.md) page shows the same walk asked for a count and for the fewest cuts.
