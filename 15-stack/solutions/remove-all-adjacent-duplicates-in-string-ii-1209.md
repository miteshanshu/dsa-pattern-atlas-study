[Stack](../README.md) | [Repository root](../../README.md)

# 1209 Remove All Adjacent Duplicates in String II

## What the problem asks

A string and a count k, and the answer is the string left after every run of k equal adjacent letters is removed, with the removals repeated until no run of k remains. The official statement is at https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string-ii/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Removing a run can put two equal letters next to each other, so a single pass with a rescan is not enough unless the pass can look back at what it already kept.

</details>

<details>
<summary>Hint two</summary>

So keep the letters in a buffer and keep, for every position, the length of the run of that letter that ends there. A new letter either extends the run on top or starts a run of one.

</details>

<details>
<summary>Hint three</summary>

When the run on top reaches k, cut those k characters off the buffer. The next letter then extends whatever run is now on top, which is exactly the merge the statement describes.

</details>

## The solution

One buffer, one run length per position, one cut.

```java
    public static String removeDuplicates(String s, int k) {
        StringBuilder kept = new StringBuilder();
        int[] run = new int[s.length()];
        int size = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            kept.append(c);
            run[size] = size > 0 && kept.charAt(size - 1) == c ? run[size - 1] + 1 : 1;
            size++;
            if (run[size - 1] == k) {
                kept.setLength(size - k);
                size -= k;
            }
        }
        return kept.toString();
    }
```

The run array is indexed by the buffer's size, so a cut never has to rewrite the runs that remain.

## Complexity

One pass with one append and at most one cut per letter, so the time is the length of the string and the space is the buffer plus one integer per position.

## Where it goes wrong

- Rescanning from the start after every removal, which is quadratic on a string that keeps collapsing.
- Keeping only the letters and recounting the run on top each time, which is quadratic on a long run.
- Cutting k characters without lowering the size, which leaves stale positions counted as kept.
- Comparing the new letter with the character before the cut instead of the one on top, which misses the merge.
- Treating k equal to one as a special case, which the loop already handles.

![Diagram: Cut the run at k](../diagrams/ac-solution-1209.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep a run length"]
 A --> B["Cut at k"]
 B --> C["Neighbours merge"]
```

</details>

