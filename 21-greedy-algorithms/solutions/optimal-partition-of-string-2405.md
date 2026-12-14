# 2405. Optimal Partition of String

## The statement

Given a string, split it into the fewest parts so that no part has a repeated character, and return how many parts are needed.

## Hints

1. A part can only take characters it has not used yet.
2. When a character repeats, the part must close at that point, because keeping it would repeat the character inside one part.
3. Start the next part with the repeated character, since every character must appear somewhere.

## The solution

```java
    /** The fewest parts with no repeated character inside any of them. */
    public static int partitionString(String s) {
        Set<Character> seen = new HashSet<>();
        int parts = 1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (seen.contains(c)) {
                parts++;
                seen.clear();
            }
            seen.add(c);
        }
        return parts;
    }
```

## What it costs

One pass over the string and a set of at most twenty-six characters, so the time is linear and the extra space is constant.

## On the official examples

- abacaba needs four parts, because the a repeats early and again later.
- ssssss needs six, one part per letter.

## Why the cut is forced

Cutting earlier would only make more parts, and cutting later is impossible because the repeat would sit inside one part. So the reading that closes on every repeat is the only one that reaches the fewest parts.

![Diagram: optimal partition](../diagrams/plb-solution-2405.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Walk the string] --> B[Keep the characters used]
    B --> C[A character repeats]
    C --> D[Close the part here]
    D --> E[Start the next with it]
```

</details>
