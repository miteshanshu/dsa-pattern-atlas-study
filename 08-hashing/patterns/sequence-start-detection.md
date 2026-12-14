# Sequence Start Detection

[Hashing](../README.md) | [Main note](../notes/10-longest-consecutive-sequence.md) | [Repository](../../README.md)

![Diagram: Sequence Start Detection](../diagrams/sequence-start-detection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Visit one distinct value x<br/>Check its predecessor"] --> B["Predecessor present: skip x<br/>An earlier value owns this run"]
 C["Predecessor absent: start at x<br/>Walk its present successors"]
 D["Across distinct starts<br/>Extensions equal d minus r"]
 B ~~~ C
 C --> D
```

</details>

A membership index can answer whether the next value exists. The harder question is where I should begin walking. If every interior value starts another walk, the same component is measured repeatedly. Sequence start detection gives each component one owner: its smallest value.

## Recognition and preconditions

Use this pattern when values form integer-successor runs, input order is irrelevant, duplicates do not extend the result, and a missing predecessor identifies a unique component minimum. The source PDF maps it directly to Longest Consecutive Sequence. These are conditions to check, not a rule that every question containing the word sequence needs a HashSet.

The membership structure must represent the exact values. A set of only hash codes is not enough. A hash collision does not make two different ints equal. The set stays unchanged during this scan. Deleting or inserting elements while expanding would require a different invariant and collection-iteration policy.

## Separate the two optimizations

First replace a linear search for each successor with indexed membership. That reduces the cost per search. Then reject every value whose predecessor exists. That removes repeated walks from interior points. Neither step substitutes for the other.

On `[5,2,4,3,20]`, the set is `{2,3,4,5,20}`. Values 3,4,5 have predecessors and cannot own a walk. Value 2 owns the length-four component. Value 20 owns a singleton. In a chosen teaching order, checking 5 first merely skips it; the answer does not require 2 to appear first in the iteration.

## The invariant and proof

At the start of each expansion, x is a set member with no representable predecessor in the set. Set the cursor to x and length to one. Before each successor lookup, every value from x through cursor exists and length is exactly cursor-x+1 in mathematical arithmetic. If the next representable value is present, advancing preserves the invariant. If absent, the component ends. If cursor is MAX_VALUE, the integer domain ends.

Every finite consecutive component has a unique minimum, so exactly one outer-loop member begins its expansion. All other members find their predecessor and skip. Components are disjoint, so a successful extension belongs to one component only. With d distinct values and r components, successful extensions total d-r. The longest measured component is therefore the answer.

## Template implementation

The [compiled implementation](../src/main/java/atlas/hashing/ConsecutiveRuns.java) provides the exact reusable template below. Its input scan builds a fresh set, and its measurement separates successful extensions from start checks and insertions.

```java
public static Measurement measure(int[] input) {
        Objects.requireNonNull(input, "input");
        Set<Integer> values = new HashSet<>();
        for (int value : input) values.add(value);
        int best = 0, starts = 0;
        long extensions = 0;
        for (int value : values) {
            if (value != Integer.MIN_VALUE && values.contains(value - 1)) continue;
            starts++;
            int cursor = value, length = 1;
            while (cursor != Integer.MAX_VALUE && values.contains(cursor + 1)) {
                cursor++;
                length++;
                extensions++;
            }
            best = Math.max(best, length);
        }
        return new Measurement(best, values.size(), starts, extensions);
    }
```

`bySequenceStarts` returns this measurement's longest field. The template deliberately uses guarded arithmetic rather than assuming the official practice problem's narrower bounds. The full runnable class and demo commands are in the [main note](../notes/10-longest-consecutive-sequence.md).

## Duplicates, boundaries and costs

The outer loop must visit distinct set members. An array containing m copies of 0 followed by 1 through m causes an array-based outer loop to expand the same long run m times. A predecessor condition alone does not prevent that repetition. The distinct set loop expands it once.

At MIN_VALUE, subtracting one would wrap. At MAX_VALUE, adding one would wrap. The guards preserve the mathematical integer line. An ordinary hash set's unspecified order does not change the component partition or its maximum length.

For n source elements, insertion and membership work is expected O(n) under well-dispersed hashing and bounded key-operation costs, with amortized growth. Set iteration separately costs O(d+C) for capacity C. The fresh default-grown set in this implementation keeps C proportional to its population plus fixed minimum storage under the ordinary growth model. An arbitrary oversized preexisting set needs an explicit C term. Space is O(d+C). A single expansion may be long; only the total across distinct starts has the linear charging argument.

## Variants and failure conditions

Returning a range needs a best-start value as well as length. Equal-length ties need an explicit policy, such as the smaller start. Returning every member needs output storage proportional to the emitted sequence. Neither variant is implemented by silently changing the current length-only API.

An online stream cannot assume all successors are already present. A bridge can merge two earlier components, so repeatedly rebuilding a batch scan is a different cost model. Ordered disjoint intervals or a carefully maintained endpoint-length map are alternatives. The [352 solution](../solutions/disjoint-stream-352.md) implements the ordered version and explains its four merge cases.

Longest increasing subsequence preserves position order, which a set loses. A contiguous subarray preserves adjacency in the input, not just in value space. Longest Harmonious Subsequence counts repeated occurrences of two neighboring values, so a plain set loses its answer. A graph component without a unique minimum under this predecessor relation also needs a different ownership rule, often traversal with visited state.

## Practice and revision

Try the [verified route](../problem-sets/consecutive-sequence-practice.md): 128 applies the pattern directly, 594 tests when counts replace presence, and 352 changes the batch model to an online one. Hints: identify what constitutes a component, find its unique possible owner, then charge each extension to one distinct value.

Explain why every valid run has a start, why no run has two starts, why duplicate starts are dangerous in an array loop, and why guarding only the final answer type does not repair overflowing predecessor arithmetic. See the [worked ledger](../worked-examples/consecutive-start-ledger.md) and [comparison](../comparisons/consecutive-values-counts-and-streams.md).
