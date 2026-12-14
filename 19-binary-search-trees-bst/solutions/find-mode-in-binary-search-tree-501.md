[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 501. Find Mode in Binary Search Tree

## The statement

Return every value that appears most often in a search tree, in any order. The tree can repeat a value.

## Hints

1. Equal values sit next to each other in the order, so one remembered value is enough to count how long the current run is.
2. Keep the best count and the values that reached it: a longer run clears the list, and an equal run adds to it.
3. The last run is closed after the walk, because nothing arrives to end it.

## The solution

```java
/** LeetCode 501. Find Mode in Binary Search Tree, read as runs in the order. */
public final class Q501 {

    private static int best;
    private static int run;
    private static long previous;
    private static boolean seen;
    private static final List<Integer> MODES = new ArrayList<>();

    private Q501() {
    }

    /**
     * The values that appear most often.
     *
     * <p>Equal values sit next to each other in the order, so one remembered value is enough to
     * count a run and to keep the longest runs seen so far. The count is finished when the value
     * changes or the walk ends, which is why the last run is closed after the walk rather than
     * inside it.</p>
     */
    public static int[] findMode(BstNode root) {
        best = 0;
        run = 0;
        seen = false;
        previous = 0L;
        MODES.clear();
        walk(root);
        closeRun();
        int[] answer = new int[MODES.size()];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = MODES.get(i);
        }
        return answer;
    }

    private static void walk(BstNode node) {
        if (node == null) {
            return;
        }
        walk(node.left);
        if (seen && node.value == previous) {
            run++;
        } else {
            closeRun();
            run = 1;
        }
        previous = node.value;
        seen = true;
        walk(node.right);
    }

    private static void closeRun() {
        if (!seen) {
            return;
        }
        if (run > best) {
            best = run;
            MODES.clear();
            MODES.add((int) previous);
        } else if (run == best) {
            MODES.add((int) previous);
        }
    }
}
```

## What it costs

One visit per node and one comparison per adjacent pair, so the time is the size of the tree. The space is the height for the recursion plus the values that share the best count.

## On the official example

- The tree 1 with a right child 2 that has a left child 2 reads 1, 2, 2. The run of 2 is two long and the run of 1 is one, so the answer is the single value 2.

## Why the same pass answers it

The pass that finds where the order stops increasing already keeps a remembered value. Counting a run is the same comparison with different bookkeeping: instead of asking whether the value went down, it asks whether the value stayed the same. That is why this problem sits next to the repair question rather than with the counting problems.

![Diagram: the run counting reading](../diagrams/sw-solution-501.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk in order] --> B{Same as the previous value}
  B -->|yes| C[The run grows]
  B -->|no| D[Close the run and start a new one]
  C --> E[Keep the best count and its values]
  D --> E
```

</details>

## Where to read next

- [The pass behind this reading](../../patterns/inorder-inversion-detection.md)
- [The validation question next door](validate-binary-search-tree-98.md)
- [The row that teaches the pass](../notes/15-recover-swapped-bst.md)
