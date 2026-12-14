# Lexicographical greedy with a feasible prefix

[Main guide](../05-strings/notes/21-lexicographical-problems.md) | [Practice](../problem-sets/lexicographical-practice.md)

## Smaller is useful only if the rest can still be completed

I want one copy of every distinct lowercase letter, in a subsequence of the original input. The earliest place where two valid answers differ decides which is smaller. That suggests improving the current prefix, but deleting an irreplaceable letter would make every completion invalid.

Store the last position of each letter. A stack holds the selected subsequence, and chosen[c] records whether c is already there. Before choosing an unselected incoming letter, remove a larger top only when last[top] is beyond the current position. Clear its chosen flag so that a later occurrence can return. If incoming is already chosen, skip it; the existing earlier copy leaves at least as much suffix available.

![Diagram: lexicographical feasible prefix](../05-strings/diagrams/lexicographical-feasible-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read incoming letter"] --> B{"Already chosen?"}
 B -->|Yes| C["Skip this copy"]
 B -->|No| D{"Top is larger?"}
 D -->|No| G["Push incoming
Mark chosen"]
 D -->|Yes| E{"Top occurs later?"}
 E -->|No| G
 E -->|Yes| F["Pop top
Clear chosen flag"]
 F --> D
```

</details>

## The cbacdcbc trace

Last indices are a=2, b=6, c=7 and d=4. The following table shows the selected subsequence after each input position. Indices start at zero.

| i | In | Decision | Stack |
| --- | --- | --- | --- |
| 0 | c | First copy, push | c |
| 1 | b | Pop c, another c is at 7 | b |
| 2 | a | Pop b, another b is at 6 | a |
| 3 | c | c follows a, push | ac |
| 4 | d | d follows c, push | acd |
| 5 | c | Already chosen, skip | acd |
| 6 | b | d is larger but has no later copy, keep it | acdb |
| 7 | c | Already chosen, skip | acdb |

At index 6, it is tempting to remove c from beneath d too. A stack cannot reach c without removing d, and d is not recoverable. The prefix acd must stay. A simple sorted set would lose that order constraint entirely.

## Why the exchange is safe

The stack is always a subsequence of the processed prefix with no repeated letter. Every popped letter has a later occurrence, so it remains possible to include each required letter. The chosen flags exactly match stack membership.

Consider a larger top x and a smaller incoming c. If x occurs later, keeping x immediately before c makes the first changed position larger than choosing c now and recovering x later. Removing x improves that prefix without losing the ability to finish. Repeat while the exposed top is also safely replaceable. If the top is smaller, removing it would worsen the first changed position. If it never occurs again, removing it would violate the required coverage. These are the two reasons to stop.

A duplicate c already in the stack does not need a new position: keeping its earlier copy offers every suffix choice that its later copy offers. If a future smaller letter makes that earlier c replaceable, the pop rule can remove it then. At the end, no missing letter remains possible: each distinct letter was either retained from an earlier occurrence or pushed when last available. Thus the result is feasible, and any first difference that could improve it would require an exchange the algorithm already made or an infeasible deletion. This establishes minimum lexicographical order, not merely distinctness.

## Template implementation

```java
    public static String smallestDistinctSubsequence(String value) {
        lowercase(value);
        int[] last = new int[26];
        for (int i = 0; i < value.length(); i++) last[value.charAt(i) - 'a'] = i;
        boolean[] chosen = new boolean[26];
        char[] stack = new char[26];
        int size = 0;
        for (int i = 0; i < value.length(); i++) {
            char incoming = value.charAt(i);
            if (chosen[incoming - 'a']) continue;
            while (size > 0 && stack[size - 1] > incoming
                    && last[stack[size - 1] - 'a'] > i) {
                chosen[stack[--size] - 'a'] = false;
            }
            stack[size++] = incoming;
            chosen[incoming - 'a'] = true;
        }
        return new String(stack, 0, size);
    }
```

The lowercase helper in the [full source](../05-strings/src/main/java/atlas/strings/Lexicographical.java) rejects non-lowercase units and null before any processing. Empty input returns empty in the library. The official adapter requires length 1 through 10000.

## Time and state

Each occurrence is scanned a fixed number of times and pushed at most once. Each pushed occurrence can be popped at most once. The nested while loop therefore contributes O(m) total work over an input of length m, not O(m squared). The selected stack never exceeds 26 letters, and the two metadata arrays also have 26 entries. Auxiliary storage is O(26), and output length is at most 26. A wider alphabet would change those bounds and the index calculation; this code does not silently support arbitrary Unicode.

The stack need not be globally sorted. acdb is the counterexample. The maintained condition is the best feasible prefix under recovery constraints, not monotonically increasing letters at all costs.

## When to stop using this pattern

The last-occurrence test works because each letter needs exactly one copy and input order must be preserved. Requirements such as two copies of selected letters, a fixed output length, position costs or a custom alphabet need a changed feasibility condition and a new proof. Do not reuse this loop just because a question asks for a smallest string.
