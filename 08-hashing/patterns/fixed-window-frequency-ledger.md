# Fixed-window frequency ledger

[Hashing](../README.md) | [Repository root](../../README.md)

## Central idea

I use this pattern when every answer belongs to a contiguous block of exactly the same width and the property depends on how often values occur. Adjacent blocks share all but one old and one new position. Retain that overlap as positive frequencies. For distinct count, the answer is the number of live keys.

This combines fixed-width geometry with a multiset-like ledger. The geometry decides which occurrence expires. The ledger decides whether its value still exists after that occurrence leaves. A set remembers presence but cannot tell whether removing one copy should end that presence.

## Recognition and preconditions

Look for every block of length k, consecutive days, last k records, or a fixed-size scan. Values need stable equality, and the code must know the outgoing value. An ordinary array supplies it at `right-k`. A stream needs a queue or ring buffer containing the last k tokens; a frequency map alone does not remember expiry order.

This lesson uses integer values and complete windows only. Null and nonpositive width are rejected. Width larger than input length gives empty output. The map is local to one call and stores no zero counts. It supports arbitrary int values without domain-sized storage.

![Diagram: Fixed-window frequency ledger](../diagrams/fixed-window-frequency-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Before observation<br/>positive counts match live positions"]
 A --> B["Expire values at right minus width"]
 B --> C{"Remaining count zero?"}
 C -->|yes| D["Delete its key"]
 C -->|no| E["Keep smaller count"]
 D --> F["Increment incoming count"]
 E --> F
 F --> G["Emit number of keys<br/>after both updates"]
```

</details>

[Editable source](../diagrams/fixed-window-frequency-ledger.mmd).

## Template implementation and complete transition

The [complete Java file](../src/main/java/atlas/hashing/WindowDistinct.java) supplies imports, validation, baseline and both map choices. The core contract can be stated as: build width counts, emit once, then expire one occurrence, add one occurrence and emit again. The first snippet is the public entry point. The second is the complete shared transition, including warmup, expiry and observation. Both are exact code from the runnable class.

```java
    public static int[] byFrequency(int[] values, int width) {
        return slide(values, width, new HashMap<>());
    }
```

```java
    private static int[] slide(int[] values, int width, Map<Integer, Integer> live) {
        int[] answer = new int[outputLength(values, width)];
        if (answer.length == 0) return answer;
        for (int at = 0; at < width; at++) {
            int value = values[at];
            live.put(value, live.getOrDefault(value, 0) + 1);
        }
        answer[0] = live.size();
        for (int right = width; right < values.length; right++) {
            int outgoing = values[right - width];
            int remaining = live.get(outgoing) - 1;
            if (remaining == 0) live.remove(outgoing);
            else live.put(outgoing, remaining);
            int incoming = values[right];
            live.put(incoming, live.getOrDefault(incoming, 0) + 1);
            answer[right - width + 1] = live.size();
        }
        return answer;
    }
```

The private `slide` method in that file implements both HashMap and TreeMap variants. A caller can run [the demo](../src/main/java/atlas/hashing/WindowDistinctDemo.java) directly. The [main note](../notes/12-distinct-elements-in-window.md) includes the whole class and traces all result indices.

## Proof through an outgoing duplicate

With live positions `[5,2,5]`, the state is 5:2 and 2:1. Expiring the leftmost 5 leaves 5:1 and 2:1, not only 2. Appending 7 gives 5:1,2:1,7:1. The distinct count moves from 2 to 3. The outgoing position changed exactly one multiplicity; its key's continued presence is a separate question.

At the observation point, the sum of all counts equals width and every count is positive. These are useful debugging assertions for tiny cases, but recomputing them by iterating the map at every slide would add extra work. The algorithm does not need those assertions in its hot loop.

## Costs and data-structure choices

Expected time is O(n) with HashMap under normal dispersion and amortized resizing. Auxiliary storage is O(k) for k fitting input positions, plus the result. The ordered version has O(n log(k+1)) time with O(k) membership. Rebuilt sets cost expected O((n-k+1)k). An all-pairs membership check costs up to O((n-k+1)k²) but gives an independent oracle for small arrays.

If values come from a verified small domain, a count array can remove hashing overhead. Keep a separate distinct counter and update it on 0 to 1 and 1 to 0. Do not scan the whole domain after each slide. For sparse signed values, a map avoids a range-sized array. Sorting or coordinate compression must preserve original window positions and include preprocessing cost.

## Variants, mistakes and failure conditions

The ledger can support counts of values appearing exactly once, duplicate-value counts, or a fixed-width sum. Their answer state is different. Distinct count uses key count, whereas exactly-once count changes when a value moves 1 to 2 or 2 to 1. A sum needs a long accumulator for large integers; frequencies themselves do not provide the sum without iteration.

An at-most-different-values window is variable-width: keep extending right and shrink with a while loop until key count fits the budget. Exactly-k counting is not repaired by demanding equality after one shrink. [The comparison](../comparisons/fixed-width-and-distinct-budget.md) explains why subtracting two at-most counts is safer for that objective.

Frequent bugs are emitting during a half-finished transition, keeping zero keys, deleting a key whose count is still positive, and using `right-k+1` as the outgoing index. That last index is the next window's start, not the old start. The correct outgoing position is `right-k` when the incoming position is right.

## Practice, alternatives and revision

Use [CSES Sliding Window Distinct Values](https://www.cses.fi/problemset/task/3222/) for the exact count sequence. Use [2461](../solutions/distinct-sum-2461.md) to attach a sum to the fixed window. [219](../solutions/nearby-duplicate-219.md) changes k into an index-distance bound. [992](../solutions/exact-distinct-992.md) changes fixed width into a distinct budget and counts all starts.

The [existing unique-string set pattern](../../patterns/distinct-window-set.md) intentionally excludes duplicate membership from its live range. Here duplicates are legal and must be counted. The shared word window does not make their deletion rules interchangeable.

Before coding, answer: what interval is live, which occurrence expires, what does one map count mean, and when is the answer observed? If any one of these is vague, the code may look like a standard window while maintaining the wrong state.
