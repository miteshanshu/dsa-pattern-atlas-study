# Last occurrence tracking

## Central idea and why it works

Many string questions are decided by where a character next appears or last appears. Recording that once, in a table of twenty-six counters, turns a nested search into a single scan.

The clearest case is splitting a string so that no character crosses a part. If a part contains a character, it must contain every occurrence of it, so the part cannot end before that character's last index. Carrying the furthest last index seen and cutting exactly when the scan reaches it is therefore not a choice: it is the earliest legal cut, and it leaves the longest possible suffix for the rest.

The same table answers the mirror questions. A part cannot reach past a repeated character, which gives the fewest parts with no repeats inside any part. And a character leaves a suffix exactly when its last occurrence in that suffix is passed, which is what a split count needs.

## Complexity and when to choose it

The table costs one pass, and the scan that uses it costs one more, so the time is linear in the length of the string and the extra space is constant for a fixed alphabet.

Reach for it when the answer depends on where characters come back rather than on their order: splitting, partitioning, counting splits, or checking whether two halves share a character. When the alphabet is unbounded, the same table becomes a hash map and the space grows with the number of distinct characters.

## Template implementation

```java
    /** The same sizes by closing each part from its first character. */
    public static List<Integer> partitionByClosure(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        while (start < s.length()) {
            int end = last[s.charAt(start) - 'a'];
            for (int i = start; i <= end; i++) {
                end = Math.max(end, last[s.charAt(i) - 'a']);
            }
            sizes.add(end - start + 1);
            start = end + 1;
        }
        return sizes;
    }
```

## Pitfalls

- A part may repeat a character inside itself. The rule is that no character appears in two parts, not that a part has no repeats, and a test that checks the wrong one rejects correct answers.
- The cut is at the furthest last index reached so far, not at the last index of the character being read.
- An empty string has no parts, and a one-letter string has one. Both should fall out of the loop without a special case.

## Where to read next

- [Partition Labels](../21-greedy-algorithms/notes/17-partition-labels.md)
- [Why the cut is forced](../21-greedy-algorithms/explanations/plb-last-occurrence.md)
- [The closure reading](../21-greedy-algorithms/explanations/plb-closure.md)
- [Chapter 21](../21-greedy-algorithms/README.md)

![Diagram: last occurrence tracking](diagrams/last-occurrence-tracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Record the last index of every character] --> B[Walk the string]
    B --> C[Carry the furthest last index]
    C --> D[Cut where the scan reaches it]
    D --> E[Or drop a character from a suffix]
```

</details>
