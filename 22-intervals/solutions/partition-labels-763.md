# 763. Partition Labels

![Diagram: cutting a part when the stretch ends](../diagrams/icv-solution-763.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Record the last index of each letter] --> B[Walk the string once]
    B[Walk the string once] --> C[The stretch ends at the furthest last index]
    C[The stretch ends at the furthest last index] --> D[At the stretch end cut a part]
    D[At the stretch end cut a part] --> E[The part is end minus start plus one]
    E[The part is end minus start plus one] --> F[Continue after the cut]
```

</details>

## The statement

A string. Partition it into as many parts as possible so that each letter appears in at most one part, and return the sizes of the parts.

## Hints

1. The only position that matters for a letter is where it appears last.
2. Walk the string once, and let the stretch end at the furthest last position of the letters seen so far.
3. When the walk reaches the stretch end, no letter inside it appears later, so a part can be cut there.

## The solution

```java
    /** Partition sizes, each part holding every occurrence of the letters it contains. */
    public static int[] partitionSizes(String s) {
        if (s == null || s.isEmpty()) {
            return new int[0];
        }
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                sizes.add(end - start + 1);
                start = i + 1;
            }
        }
        int[] out = new int[sizes.size()];
        for (int i = 0; i < out.length; i++) {
            out[i] = sizes.get(i);
        }
        return out;
    }
```

## What it costs

One pass to record the last positions, one pass to cut, and an array of twenty six counters, so the string is read twice and the answer is linear in its length.

## Why the cut is the earliest one

Every letter in the stretch appears nowhere after the stretch end, so the stretch can be a part. Cutting later would merge two parts that could be separate, and the question asks for as many parts as possible.

## Where to read next

- [The practice route](../problem-sets/icv-practice.md)
- [The range reading](../explanations/icv-clips.md)
