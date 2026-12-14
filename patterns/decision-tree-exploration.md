# Decision Tree Exploration

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

An answer is built one position at a time, and each position has several allowed choices. A call fills one position. It loops over the choices, skips a choice that the rule forbids, adds the choice to the shared answer, makes one call for the next position and takes the choice off again. A call that has filled every position records a copy. The calls form a tree, and the search visits it from the root. Correctness follows by induction on the number of positions left: a call records exactly the allowed completions of the answer it was given, each once, and leaves the answer as it found it.

## Recognition clues, uses and preconditions

Choose this when the question asks for all answers, or for a count or a best answer over all of them, and each answer is a sequence of choices. Clues are words such as every combination, every way to place, or every expression. The preconditions are that the answer is small enough to list, since the work is at least the number of answers, and that a rule can be checked before a choice is taken, which is what prunes a branch. A choice can have two parts, as in problem 282, where the length of the next number and its sign are chosen together. If the same state is reached many times, a table of results is a better tool than listing. See [Recursive branching](recursive-branching.md) for the calls of a branching recursion, [Subset enumeration](subset-enumeration.md) and [Permutation enumeration](permutation-enumeration.md) for two other rules, and [DFS Recursion](dfs-recursion.md) for the same walk on a tree.

## Implementation contract

The template lists every word of a given length over the letters of an alphabet, in alphabet order. When the flag is true, no two neighbouring letters are equal. It throws `IllegalArgumentException` for an empty or missing alphabet and for a negative length. A length of 0 gives one empty word. It does not change its inputs. It is recursive, but the depth is only the length plus one. The size of the answer can be very large, and the class does not limit it. The tests compare it with a loop that counts in base `k`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: recursive decision tree exploration. A call fills one position of a word. It tries each letter of the alphabet in order, skips a letter that the rule forbids, adds the letter, makes one call for the next position, and takes the letter off again. A call that has filled every position records a copy of the word. */
public final class DecisionTreeTemplate {
    private DecisionTreeTemplate() { }

    /** Every word of length n over the letters of the alphabet, in alphabet order. When noRepeat is true, no two neighbouring letters are equal. A length of 0 gives one empty word. */
    public static List<String> words(String alphabet, int n, boolean noRepeat) {
        if (alphabet == null || alphabet.isEmpty()) throw new IllegalArgumentException("empty alphabet");
        if (n < 0) throw new IllegalArgumentException("negative length");
        List<String> found = new ArrayList<>();
        fill(alphabet, n, noRepeat, new StringBuilder(), found);
        return found;
    }

    private static void fill(String alphabet, int n, boolean noRepeat, StringBuilder word, List<String> found) {
        if (word.length() == n) {
            found.add(word.toString());
            return;
        }
        for (int i = 0; i < alphabet.length(); i++) {
            char c = alphabet.charAt(i);
            if (noRepeat && word.length() > 0 && word.charAt(word.length() - 1) == c) continue;
            word.append(c);
            fill(alphabet, n, noRepeat, word, found);
            word.setLength(word.length() - 1);
        }
    }
}
```

## Cost and limits

With `k` choices at each of `n` positions and no rule the tree has `1 + k + ... + k^n` calls. A rule that forbids choices removes whole branches. The calls waiting at one time are only `n + 1`, so the depth is small, and the cost is the number of calls plus the cost of copying each answer. Counting the answers is faster by other methods, such as a table of results, when different choices lead to the same state.

![Diagram: the pattern](../12-recursion/diagrams/decision-tree-exploration-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Call fills one position"] --> B
 B["Try each allowed choice"] --> C
 C["Add it, call the next position"] --> D
 D["Take the choice back"] --> E
 E["Full answer: record a copy"]
```

</details>

## Where it is used

The lesson [Multiple Recursive Choices](../12-recursion/notes/16-multiple-recursive-choices.md) walks the proof, the contract and the mistakes. Problems 257, 17 and 282 of the practice set use the two children of a node, the letters of one key, and the length and sign of the next number. The guide [Recursive DFS](recursive-dfs.md) uses the same recursion on a grid, where the choices are four directions and the marks are kept.
