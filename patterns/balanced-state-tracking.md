# Balanced State Tracking

[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

## What it is

A search that carries the balance of what it has built as one or two numbers, and takes a choice only when those numbers allow it. The pattern is the one behind every question that asks which strings of brackets are balanced, how deeply a text nests, how many brackets a text is missing, or what a nested expression evaluates to.

## When to use it

Use it when every prefix of the answer has to obey a rule that two numbers can state, such as how many openings are left and how many closings are owed. Do not use it when the rule reads the whole answer rather than its prefix, because then the counters cannot refuse a choice in advance, and do not use it when the answer is a number that a single pass over the given text already answers, because then there is no search to run.

[Editable diagram](diagrams/balanced-state-tracking.svg)

![Diagram: The pattern](diagrams/balanced-state-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two counters decide the next choice"] --> B["Take a choice only when a counter allows"]
 B --> C["No branch is built and repaired"]
 C --> D["The same counters answer depth and repair"]
 D --> E["Swap the alphabet, keep the shape"]
```

</details>

## Template implementation

The template is a standalone class. Two counters are passed down the recursion and never stored anywhere else. The generation method takes a bracket only when a counter allows it, the depth method reads the first counter as a maximum, and the missing method reads the same counter as a cost. A reader swaps the pair of symbols and keeps all three methods.

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Balanced state tracking, standalone: two counters, brackets opened and brackets closed, decide which
 * bracket may be placed next, so every prefix stays legal and no branch is ever built and then repaired.
 * The same two counters answer how deep a text goes and how many brackets it is missing; a reader swaps
 * the alphabet for another pair of symbols that must stay in balance.
 */
public final class BracketBalanceTemplate {
    private BracketBalanceTemplate() { }

    public static List<String> generate(int pairs) {
        List<String> out = new ArrayList<>();
        step(pairs, 0, 0, new StringBuilder(), out);
        return out;
    }

    private static void step(int pairs, int opened, int closed, StringBuilder current, List<String> out) {
        if (current.length() == 2 * pairs) {
            out.add(current.toString());
            return;
        }
        if (opened < pairs) {
            current.append('(');
            step(pairs, opened + 1, closed, current, out);
            current.setLength(current.length() - 1);
        }
        if (closed < opened) {
            current.append(')');
            step(pairs, opened, closed + 1, current, out);
            current.setLength(current.length() - 1);
        }
    }

    public static int deepest(String text) {
        int open = 0;
        int deepest = 0;
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (letter == '(') {
                open++;
                deepest = Math.max(deepest, open);
            } else if (letter == ')') {
                open--;
            }
        }
        return deepest;
    }

    public static int missing(String text) {
        int open = 0;
        int missing = 0;
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (letter == '(') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                missing++;
            }
        }
        return missing + open;
    }

    public static void main(String[] args) {
        System.out.println(generate(3).size());
        System.out.println(deepest("(1+(2*3)+((8)/4))+1"));
        System.out.println(missing("()))(("));
    }
}
```

## The three mistakes

- Testing the balance after placing a bracket instead of before it, which builds the illegal prefix and only then refuses it.
- Comparing the closing counter with the number of pairs instead of with the opening counter, which lets a string close what it never opened.
- Forgetting that a call which has just filled the builder returns at once, which counts the two choices at a leaf as refusals and inflates the counter.

## Where it appears

The pattern is the row's own technique, so the Generate Parentheses lesson in [chapter 13](../13-backtracking/README.md) is the worked example. The [invariant](../13-backtracking/explanations/balanced-invariant.md) and [contract](../13-backtracking/explanations/balanced-contract.md) pages of that lesson argue the two properties this template depends on, and the [comparison](../13-backtracking/comparisons/balanced-forms.md) page shows the same two numbers read as a filter, as a depth and as a repair cost.
