# Recursive Solve

[Patterns](.) | [Repository root](../README.md)

## Central idea and why it works

Answer a small problem directly. Answer a larger one by solving each of its parts with the same method and combining the answers. This is correct by induction on the size: a small problem is right by its direct answer, and a larger one is right if the combine is right for right answers of smaller problems. The guides [Recursive Split](recursive-split.md) and [Recursive Combine](recursive-combine.md) cover the other two steps.

## Recognition clues, uses and preconditions

Choose this when a problem and its parts are the same kind of problem. The preconditions are a test for a small problem, a direct answer for it, a split that gives at least 2 parts that are smaller, and a combine. When a part can be as large as its parent, the recursion needs a guard.

## Implementation contract

The template has a `Problem` interface with `size`, `small`, `direct`, `split` and `combine`, and `solve(problem, rules)`, which returns the answer, the number of calls and the depth. A missing problem or rules throws `IllegalArgumentException`. A split with fewer than 2 parts, a part that is not smaller than its parent, more than 5000000 calls, or a depth over 5000 throws `IllegalStateException`.

## Template implementation

The complete tested template, embedded from the standalone native source that the harness checks:

```java
import java.util.ArrayList;
import java.util.List;

/** Template: the solve step. A small problem is answered directly. A larger one is split, every part is solved by the same method, and the answers are combined. A part that is not smaller than its parent is refused, so the recursion cannot run forever. */
public final class SolveTemplate {
    private SolveTemplate() { }

    /** What a problem has to say about itself. */
    public interface Problem<T, R> {
        int size(T p);

        boolean small(T p);

        R direct(T p);

        List<T> split(T p);

        R combine(T p, List<R> answers);
    }

    /** The answer, the number of calls and the deepest chain of calls, counted from 0 for the first call. */
    public record Run<R>(R answer, long calls, int depth) { }

    private static final long MAX_CALLS = 5_000_000L;
    private static final int MAX_DEPTH = 5_000;

    public static <T, R> Run<R> solve(T problem, Problem<T, R> rules) {
        if (problem == null || rules == null) throw new IllegalArgumentException("problem and rules are required");
        long[] calls = new long[1];
        int[] depth = new int[1];
        R answer = go(problem, rules, 0, calls, depth);
        return new Run<>(answer, calls[0], depth[0]);
    }

    private static <T, R> R go(T p, Problem<T, R> rules, int level, long[] calls, int[] depth) {
        if (++calls[0] > MAX_CALLS) throw new IllegalStateException("too many calls");
        if (level > MAX_DEPTH) throw new IllegalStateException("too deep");
        if (level > depth[0]) depth[0] = level;
        if (rules.small(p)) return rules.direct(p);
        List<T> parts = rules.split(p);
        if (parts == null || parts.size() < 2) throw new IllegalStateException("a split needs at least 2 parts");
        int size = rules.size(p);
        List<R> answers = new ArrayList<>();
        for (T part : parts) {
            if (rules.size(part) >= size) throw new IllegalStateException("a part is not smaller than its parent");
            answers.add(go(part, rules, level + 1, calls, depth));
        }
        return rules.combine(p, answers);
    }
}
```

## Cost and limits

The cost is the number of calls times the work of one call. A split into 2 parts gives 2n - 1 calls for n items when each call ends at one item. The depth is the longest chain of calls, and Java keeps one frame for each, so the template refuses a chain over 5000. The guard on the size catches a split that does not make progress, and it cannot catch a size function that is wrong.

![Diagram: the pattern](../12-recursion/diagrams/recursive-solve-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Is the problem small"] --> B
 B["Yes: the direct answer"] --> C
 C["No: split into smaller parts"] --> D
 D["Solve every part the same way"] --> E
 E["Combine the answers"]
```

</details>

## Where it is used

The lesson [Divide and Conquer Recursion](../12-recursion/notes/20-divide-and-conquer-recursion.md) uses a single item as the small problem. Problems 617, 241 and 321 use a missing node, a number with no operator, and a choice of i with two smaller picks.
