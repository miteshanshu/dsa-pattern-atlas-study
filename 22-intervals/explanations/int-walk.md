# The walk

## The rule

Two sorted lists, one pointer each. At every step the shared stretch is the later start to the earlier end, and after reading it the pointer of the interval that ends first moves.

```java
    /** The stretches two sorted lists of closed intervals share, in order. */
    public static List<int[]> intersect(int[][] first, int[][] second) {
        List<int[]> shared = new ArrayList<>();
        int left = 0;
        int right = 0;
        while (left < first.length && right < second.length) {
            int start = Math.max(first[left][0], second[right][0]);
            int end = Math.min(first[left][1], second[right][1]);
            if (start <= end) {
                shared.add(new int[] {start, end});
            }
            if (first[left][1] < second[right][1]) {
                left++;
            } else {
                right++;
            }
        }
        return shared;
    }
```

## Why it never misses a pairing

The interval that ends first cannot reach anything later in the other list, because those intervals start after it ends. So the pointer that moves is the only one that can be retired safely, and the pointer that stays may still meet the next interval of the other list.

## Counting and measuring

The same walk answers three questions, which is why the row keeps them together: the list of stretches, how many there are, and how long they are in total.

```java
    /** How many stretches the two lists share. */
    public static int intersectCount(int[][] first, int[][] second) {
        return intersect(first, second).size();
    }
```

```java
    /** The total length of the stretches the two lists share. */
    public static int coveredLength(int[][] first, int[][] second) {
        int total = 0;
        for (int[] stretch : intersect(first, second)) {
            total += stretch[1] - stretch[0];
        }
        return total;
    }
```

## The half-open reading

When a shared instant does not count, the test becomes a strict comparison and every zero-length stretch drops out. Nothing else about the walk changes.

```java
    /** The stretches they share when intervals that only touch at a point do not count. */
    public static List<int[]> intersectHalfOpen(int[][] first, int[][] second) {
        List<int[]> shared = new ArrayList<>();
        int left = 0;
        int right = 0;
        while (left < first.length && right < second.length) {
            int start = Math.max(first[left][0], second[right][0]);
            int end = Math.min(first[left][1], second[right][1]);
            if (start < end) {
                shared.add(new int[] {start, end});
            }
            if (first[left][1] < second[right][1]) {
                left++;
            } else {
                right++;
            }
        }
        return shared;
    }
```

## What it costs

One step per advance, and at most the two lengths together.

![Diagram: the walk](../diagrams/int-walk.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Compare two intervals] --> B[Take the later start]
    B[Take the later start] --> C[Take the earlier end]
    C[Take the earlier end] --> D[Advance the one that ends first]
```

</details>
