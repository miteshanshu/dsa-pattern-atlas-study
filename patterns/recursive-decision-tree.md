# Recursive Decision Tree

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Write a recursion that decides one position of the input per call, with two branches: leave the item out, or take it. The answers are kept when every position has been decided, and the choice is undone before the call returns so that the next branch starts from the same partial answer. Every set of positions is then one path from the root to a leaf, so the leaves are the 2 to the n subsets or subsequences, the calls are 2 to the power n plus 1 minus 1, and the depth is n. A rule at each decision turns the same shape into the later rows of this chapter: a size limit, a reuse rule, a duplicate skip or a constraint check. The [Include or Exclude](include-exclude.md) guide covers the loop form of the same search, and [Pick or Not Pick](pick-not-pick.md) covers the leaf form for index choices.

![Diagram: Recursive Decision Tree](../13-backtracking/diagrams/recursive-decision-tree-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One decision per position"] --> B
 B["Two branches from every call"] --> C
 C["Answers kept at the leaves"] --> D
 D["Undo the choice before returning"] --> E
 E["Count by a rule at the leaves"] --> F
 F["Depth is the number of positions"]
```

</details>

## Recognition clues, uses and preconditions

Choose this when every answer is a set of positions or a text built from the input in order, and when the number of answers is small enough to build, or when a rule at each decision is what makes the search correct. It also fits a problem that asks for a count of answers, because the same tree can be counted or folded into a one pass count. The preconditions are that the input has a fixed number of positions, that every position is decided exactly once, and that the answers are read at the leaves. A problem that needs the answers in sorted order, or that has a search space too large to walk, does not fit the plain tree.

## Implementation contract

The template has `all(String)` for every subsequence, `distinct(String)` for the different ones, `callsFor(int)` for the number of calls, and `count(String)` for the number of different non-empty subsequences without building an answer. A missing text, or one longer than 16 characters for the answer building, throws `IllegalArgumentException`. The answers are new strings, so a caller may keep them after the call returns.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Template: a recursive decision tree over the positions of a text.
 * Every position is decided once, either left out or taken, and the answers are kept at the leaves.
 */
public final class RecursiveDecisionTreeTemplate {
    /** The longest text the answer building accepts, because it keeps 2 to the n answers. */
    public static final int LIMIT = 16;

    private RecursiveDecisionTreeTemplate() { }

    /** Every subsequence of the text, including the empty string. */
    public static List<String> all(String text) {
        if (text == null || text.length() > LIMIT) {
            throw new IllegalArgumentException("text is required and at most " + LIMIT + " characters");
        }
        List<String> out = new ArrayList<>();
        walk(text, 0, new StringBuilder(), out);
        return out;
    }

    private static void walk(String text, int index, StringBuilder current, List<String> out) {
        if (index == text.length()) {
            out.add(current.toString());
            return;
        }
        walk(text, index + 1, current, out);
        current.append(text.charAt(index));
        walk(text, index + 1, current, out);
        current.deleteCharAt(current.length() - 1);
    }

    /** The distinct non-empty subsequences, built from the answers. */
    public static List<String> distinct(String text) {
        Set<String> seen = new LinkedHashSet<>();
        for (String one : all(text)) {
            if (!one.isEmpty()) {
                seen.add(one);
            }
        }
        return new ArrayList<>(seen);
    }

    /** The number of calls the tree makes for a text of the given length. */
    public static int callsFor(int length) {
        if (length < 0) {
            throw new IllegalArgumentException("length must not be negative");
        }
        return (1 << (length + 1)) - 1;
    }

    /** The number of distinct non-empty subsequences, modulo 1000000007, without building an answer. */
    public static int count(String text) {
        if (text == null) {
            throw new IllegalArgumentException("text is required");
        }
        final int mod = 1_000_000_007;
        long[] ending = new long[26];
        long total = 0;
        for (int i = 0; i < text.length(); i++) {
            int letter = text.charAt(i) - 'a';
            long previous = ending[letter];
            ending[letter] = (total + 1) % mod;
            total = ((total - previous + ending[letter]) % mod + mod) % mod;
        }
        return (int) total;
    }
}
```
