[Trees](../README.md) | [Repository root](../../README.md)

# 501. Find Mode in Binary Search Tree

## The statement

Given a search tree that may hold duplicates, return every value that appears most often.

## Hints

1. A search tree's inorder lists equal values together, so the longest run is the mode.
2. Keep the previous value, the current run and the best run, and reset the answer when a longer run appears.
3. The same walk can be written with threads, so the extra space stays constant.

## The solution

```java
public final class Q501 {

    private Q501() {
    }

    public static int[] findMode(MorNode root) {
        List<Integer> modes = new ArrayList<>();
        MorNode current = root;
        MorNode previous = null;
        int run = 0;
        int best = 0;
        while (current != null) {
            if (current.left == null) {
                if (previous != null && previous.value == current.value) {
                    run++;
                } else {
                    run = 1;
                }
                if (run > best) {
                    best = run;
                    modes.clear();
                }
                if (run == best) {
                    modes.add(current.value);
                }
                previous = current;
                current = current.right;
            } else {
                MorNode last = current.left;
                while (last.right != null && last.right != current) {
                    last = last.right;
                }
                if (last.right == null) {
                    last.right = current;
                    current = current.left;
                } else {
                    last.right = null;
                    if (previous != null && previous.value == current.value) {
                        run++;
                    } else {
                        run = 1;
                    }
                    if (run > best) {
                        best = run;
                        modes.clear();
                    }
                    if (run == best) {
                        modes.add(current.value);
                    }
                    previous = current;
                    current = current.right;
                }
            }
        }
        int[] out = new int[modes.size()];
        for (int at = 0; at < out.length; at++) {
            out[at] = modes.get(at);
        }
        return out;
    }
}
```

## Why it is right

The inorder of a search tree never puts a smaller value after a larger one, so equal values sit next to each other and a run is a contiguous block of the order. Counting the run as the walk reads each value therefore finds every run's length, and keeping the answer in step with the best run leaves exactly the values of the longest runs. A new run starts whenever the value changes, and a longer run clears the earlier answers before the new value is added.

## Cost

One pass over the nodes, so the time is linear, and the threads keep the extra space constant apart from the answer itself.

## Edges

- The first example answers two, which appears twice.
- A single node answers itself.
- Two values that appear once each are both modes, and both are reported.
- Duplicates sit to the right on insertion, so the run is still contiguous.

![Diagram: the runs in order](../diagrams/mor-solution-501.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read the values in order] --> B[Count the run]
  B --> C[A longer run clears the answer]
  C --> D[Every mode is reported]
```

</details>
