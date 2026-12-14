# Stack of Pending Closing Brackets

[String chapter](../05-strings/README.md) | [Repository root](../README.md)

## Recognition and preconditions

The clue is properly nested obligations: each new opening must finish before an older opening can finish. This last-in-first-out order is what a stack records. An undo history or nested scope follows a related order, but its own operations and contract still need to be checked. For this pattern, the input is an exact six-bracket grammar with no quotes, comments or escaped symbols. Read the [main lesson](../05-strings/notes/17-valid-parentheses.md) for library and judge policies.

![Diagram: bracket state](../05-strings/diagrams/bracket-obligation-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Open curly: expected curly closer] --> B[Open square: square closer now on top]
 B --> C[Open round: round closer now on top]
 C --> D[Close round: remove most recent need]
 D --> E[Close square: remove next need]
 E --> F[Close curly: remove final need]
 F --> G[All nested obligations fulfilled]
```

</details>

## A reusable template with a precise invariant

For each unit, distinguish opener, closer and unsupported text. Push the required closing on an opener. For a closer, require a nonempty stack with the same top, then pop. Unsupported text fails under this lesson's grammar. Only an empty stack at end is valid. The exact compiled Java template is the main lesson's `byDeque`, linked in the [library](../05-strings/src/main/java/atlas/strings/BracketValidation.java).

Store expected closers rather than opening symbols so matching is direct equality. Storing openers also works, but then closing handling needs an opener-to-closer test. These are representation choices with the same invariant: stack order matches unmatched opening order, innermost first. A map of counts stores different information and cannot replace either representation.

For `{[()]}`, the top-first sequence grows from empty to `}`, then `] }`, then `) ] }`. It shrinks in the reverse order on the next three symbols. This concrete state explains why first-in-first-out processing would fail: the oldest outstanding `}` must be handled last, not next.

This complete library class includes the expected-closer mapping, exact alphabet checks and both stack representations. Save it at its declared package path or use the linked compiled source. The extra baseline and one-type method make their separate contracts visible beside the stack.

## Template implementation

```java
package atlas.strings;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Exact ASCII bracket grammar, not a parser that skips ordinary text. */
public final class BracketValidation {
    private BracketValidation() { }

    /** Repeated adjacent-pair deletion baseline. Empty input is valid. */
    public static boolean byDeletion(String value) {
        Objects.requireNonNull(value, "value");
        for (int i = 0; i < value.length(); i++) if (!isBracket(value.charAt(i))) return false;
        StringBuilder pending = new StringBuilder(value);
        boolean changed;
        do {
            changed = false;
            for (int i = 0; i + 1 < pending.length(); i++) {
                if (closer(pending.charAt(i)) == pending.charAt(i + 1)) {
                    pending.delete(i, i + 2);
                    changed = true;
                    break;
                }
            }
        } while (changed);
        return pending.length() == 0;
    }

    /** Top of the stack is the next required closing bracket. */
    public static boolean byDeque(String value) {
        Objects.requireNonNull(value, "value");
        Deque<Character> expected = new ArrayDeque<>();
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            char required = closer(current);
            if (required != 0) expected.push(required);
            else {
                if (!isClosing(current) || expected.isEmpty() || expected.pop() != current) return false;
            }
        }
        return expected.isEmpty();
    }

    /** Primitive-array stack variant. Allocation uses the full input length. */
    public static boolean byArray(String value) {
        Objects.requireNonNull(value, "value");
        char[] expected = new char[value.length()];
        int size = 0;
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            char required = closer(current);
            if (required != 0) expected[size++] = required;
            else if (!isClosing(current) || size == 0 || expected[--size] != current) return false;
        }
        return size == 0;
    }

    /** Removes the outer pair of each primitive single-type valid parentheses block. */
    public static String removeOuter(String value) {
        Objects.requireNonNull(value, "value");
        int depth = 0;
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            if (current == '(') {
                if (depth > 0) output.append(current);
                depth++;
            } else if (current == ')') {
                if (depth == 0) throw new IllegalArgumentException("unmatched closing parenthesis");
                depth--;
                if (depth > 0) output.append(current);
            } else throw new IllegalArgumentException("only round parentheses supported");
        }
        if (depth != 0) throw new IllegalArgumentException("unmatched opening parenthesis");
        return output.toString();
    }

    private static char closer(char value) {
        return switch (value) { case '(' -> ')'; case '[' -> ']'; case '{' -> '}'; default -> 0; };
    }
    private static boolean isClosing(char value) { return value == ')' || value == ']' || value == '}'; }
    private static boolean isBracket(char value) { return closer(value) != 0 || isClosing(value); }
}
```

## Correctness and termination

Initial empty state represents an empty prefix. Pushing preserves all older needs underneath the newest need. Matching pop completes exactly the innermost opening. A top mismatch proves crossing, and empty pop proves a close without an open. No future suffix can alter an already invalid prefix. Every iteration advances the input position, so the scan terminates. At end, remaining entries correspond exactly to unmatched openings. This proves the return condition, not merely the absence of exceptions.

## Cost and storage variants

Each symbol causes at most one push or pop. ArrayDeque end operations are amortised O(1), giving O(n+1) total time. Active state size is O(d+1), where d is maximum pending depth, and worst-case d=n. A preallocated char array removes Character boxing and uses one n-slot array with an explicit size. It still uses O(n+1) storage even on flat or early-invalid inputs. The [comparison](../comparisons/bracket-stack-vs-balance.md) separates these costs from the special one-type counter case.

## Failure cases and alternatives

A queue loses nesting order. Per-type totals accept `([)]`. Total balance accepts crossed types too. Repeated adjacent-pair deletion is a useful independent O(n squared) baseline. A depth counter is sufficient only if all closers have the same type. If brackets inside a quoted String should be ignored, tokenise quotes and escapes before applying stack transitions. Do not call the six-symbol method a general Java parser.

For empty input the library returns true. Null throws. Unsupported UTF-16 units return false rather than disappearing. The official problem 20 adapter rejects empty input because its constraints begin at length 1. These distinctions matter when moving from a trusted judge to an ordinary method.

## Practice, variants and revision

Start with [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/), Easy, to practise typed obligations. Then [Remove Outermost Parentheses](https://leetcode.com/problems/remove-outermost-parentheses/), Easy, demonstrates when one-type depth retains enough information. Their [local explanations and isolated Java solutions](../problem-sets/valid-parentheses-practice.md) include verified signatures and contract limits. Hints: first find the next closing that is allowed, then represent its ordering, then determine what end state means success.

Before using the pattern, ask what the top means. Is it the opening or its required closing? Which end is being pushed and popped? What invalid prefixes are final? What remains at end? The [worked trace](../worked-examples/bracket-stack-trace.md) is a short way to check those answers without relying on memorised code. Only source row 05.17 is taught by this guide; later stack, parsing and expression topics retain their own inventory status.
