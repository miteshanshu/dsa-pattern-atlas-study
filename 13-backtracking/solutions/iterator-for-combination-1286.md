# 1286 Iterator for Combination

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

Design a class that is built from a sorted string of distinct letters and a length, and hands out every combination of that length in lexicographic order, one at a time, through `next` and `hasNext`. The string holds at most 15 letters and the object may be asked at most ten thousand times.

![Diagram: The combination iterator](../diagrams/combination-sum-iii-solution-1286.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose a position"] --> B
 B["Append a letter"] --> C
 C["Recurse from the next"] --> D
 D["Length reached"] --> E
 E["Keep the text"] --> F
 F["Hand out in order"]
```

</details>

## Approach

Build every combination once, when the object is created, and keep an index for the one to hand out next. The build chooses the next letter from the position after the one just taken, which is what keeps the order and keeps every combination once, and the loop stops when the letters left are fewer than the slots left. That condition is the same slots bound as the lesson, written as a loop guard.

```java
import java.util.ArrayList;
import java.util.List;

/** Exact judge adapter for LeetCode 1286, with the constructor and the two methods the problem asks for. */
class CombinationIterator {
    private final List<String> combinations = new ArrayList<>();
    private int position;

    public CombinationIterator(String characters, int combinationLength) {
        build(characters, combinationLength, 0, new StringBuilder());
    }

    public String next() {
        return combinations.get(position++);
    }

    public boolean hasNext() {
        return position < combinations.size();
    }

    private void build(String characters, int length, int start, StringBuilder current) {
        if (current.length() == length) {
            combinations.add(current.toString());
            return;
        }
        int left = length - current.length();
        for (int i = start; i + left <= characters.length(); i++) {
            current.append(characters.charAt(i));
            build(characters, length, i + 1, current);
            current.setLength(current.length() - 1);
        }
    }
}
```

## Cost

The build costs the number of combinations, which for fifteen letters is at most 6435, and each combination costs its own length. A call to `next` or `hasNext` costs constant time, because the work was done once when the object was built.

## What the tests check

The official example with the letters a, b and c at a length of 2, the end of the iterator, the two rejected inputs, and 150 random letter sets against an independent mask over the characters, including the full order of every iterator.
