# Recursive Partitioning + Validation

[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

## What it is

A depth first walk that cuts a text into a fixed number of pieces, taking one piece at a time, refusing a piece that breaks a rule before it is taken, and refusing a whole branch when the characters left cannot fill the pieces left. The pattern is the one behind every question that asks which ways a text can be cut into parts of a known shape, how many ways there are, or whether one exists.

## When to use it

Use it when the answer is a set of cuts, or a count of them, and each piece has to pass a rule that reads only that piece. Do not use it when the number of pieces is free and the rule reads the whole sequence, because then the bound on the characters left has no constant to work with, and do not use it when a table over prefixes can answer the count without listing anything.

[Editable diagram](diagrams/recursive-partitioning-and-validation.mmd) | [SVG](diagrams/recursive-partitioning-and-validation.svg)

![Diagram: The pattern](diagrams/recursive-partitioning-and-validation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A text and a start"] --> B["Try a piece length"]
 B --> C["The piece must pass the rule"]
 C --> D["Refused: try the next length"]
 D --> E["Accepted: recurse from its end"]
 E --> F["Characters left cannot fill the slots: prune"]
 F --> G["All slots used: record the cut"]
```

</details>

## Template implementation

The template is a standalone class: it holds the text, the number of slots, and the pieces of the cut being built. The rule is one method, and the bound is one comparison at the top of every call. The two together are what make the walk small enough to read.

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Recursive partitioning with validation, standalone: cut a text into a fixed number of pieces, taking
 * one piece at a time, refusing a piece that breaks the rule before it is taken, and refusing a whole
 * branch when the characters left cannot fill the pieces left. The rule here is the address rule; a
 * reader swaps that one method for another problem.
 */
public final class IpPartitionTemplate {
    public static List<String> partitions(String text, int slots) {
        List<String> out = new ArrayList<>();
        step(text, 0, slots, new ArrayList<>(), out);
        return out;
    }

    private static void step(String text, int start, int slots, List<String> current, List<String> out) {
        if (current.size() == slots) {
            if (start == text.length()) {
                out.add(String.join(".", current));
            }
            return;
        }
        int left = text.length() - start;
        int open = slots - current.size();
        if (left < open || left > open * 3) {
            return;
        }
        for (int end = start + 1; end <= Math.min(start + 3, text.length()); end++) {
            if (!valid(text, start, end)) {
                continue;
            }
            current.add(text.substring(start, end));
            step(text, end, slots, current, out);
            current.remove(current.size() - 1);
        }
    }

    private static boolean valid(String text, int start, int end) {
        int length = end - start;
        if (length > 1 && text.charAt(start) == '0') {
            return false;
        }
        if (length < 3) {
            return true;
        }
        int value = Integer.parseInt(text.substring(start, end));
        return value <= 255;
    }

    public static void main(String[] args) {
        System.out.println(partitions("25525511135", 4));
    }
}
```

## The three mistakes

- Validating a piece after the call instead of before it puts pieces that break the rule into the cuts, and the answers then carry them.
- Forgetting the bound on the characters left walks branches that cannot finish, which costs calls and shows nothing.
- Recording the list of pieces itself instead of a copy lets the next piece change an answer that was already recorded.

## Where it appears

The pattern is the row's own technique, so the Restore IP Addresses lesson in [chapter 13](../13-backtracking/README.md) is the worked example. The [invariant](../13-backtracking/explanations/ip-partition-invariant.md) and [contract](../13-backtracking/explanations/ip-partition-contract.md) pages of that lesson argue the two properties this template depends on, and the [comparison](../13-backtracking/comparisons/ip-partition-forms.md) page shows the same question answered by three cut loops and by a two part split.
