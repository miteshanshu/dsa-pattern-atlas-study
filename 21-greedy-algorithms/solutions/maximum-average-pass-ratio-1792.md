# 1792. Maximum Average Pass Ratio

## The statement

There is a school with classes of students, and each class will have a final exam. You are given classes, where classes[i] is the number of passing students and the total in the i-th class, and a number of extra students who are guaranteed to pass the exam of any class they join. Assign every extra student so the average pass ratio across all classes is as large as possible, and return that average.

## Hints

1. Look at how much the pass ratio of a class changes when one student joins it.
2. That change shrinks as the class grows, so the best class changes after every placement.
3. Keep the classes in a max-heap ordered by the change, take the top, update it, and put it back.

## The solution

```java
    /** The largest average pass ratio after placing every extra student. */
    public static double maxAverageRatio(int[][] classes, int extraStudents) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((one, other) -> Double.compare(gain(other), gain(one)));
        for (int[] group : classes) {
            heap.add(new int[] {group[0], group[1]});
        }
        for (int placed = 0; placed < extraStudents && !heap.isEmpty(); placed++) {
            int[] top = heap.poll();
            top[0]++;
            top[1]++;
            heap.add(top);
        }
        double sum = 0;
        for (int[] group : heap) {
            sum += (double) group[0] / group[1];
        }
        return sum / classes.length;
    }
```

## What it costs

Building the heap is linear in the number of classes, and each extra student costs one pop and one push, so the time is O((n + k) log n) for n classes and k extra students. The extra space is the heap, one entry per class.

## On the official examples

- Classes 1 of 2, 3 of 5 and 2 of 2 with 2 extra students gives 0.78333: both students go to the class at one half, which becomes 3 of 4, and the average is (3/4 + 3/5 + 2/2) / 3.
- Classes 2 of 4, 3 of 9, 4 of 5 and 2 of 10 with 4 extra students gives 0.53485.

The demo prints these as `q1792 first 0.7833333333333333 brute 0.7833333333333333` and `q1792 second 0.5777777777777778 brute 0.5777777777777778`, the second being a smaller case the demo also carries. Both official examples are checked in the tests, and the four-class one is compared with a search over every distribution.

## Why the greedy is right

The average is a sum of ratios divided by a constant, so maximizing the sum is the same as maximizing the average. Adding a student to a class changes its ratio by (t-p)/(t(t+1)), and that is positive unless the class is already at one. Suppose an answer puts a student in a class whose gain is smaller than another class's gain at that moment. Moving the student to the larger gain raises the sum, so the answer was not optimal. Repeating the argument, every optimal answer can be rearranged into the one the heap builds.

The gain shrinks with every addition, which is why the same class can be the best candidate several times in a row and then stop being it. That is the difference from the row's own problem, where a task's gain never changes.

## Where to read next

- [Practice](../problem-sets/sbc-practice.md)
- [The ledger](../worked-examples/sbc-ledger.md)
- [Select the best available candidate](../../patterns/select-best-available-candidate.md)
- [Chapter 21](../README.md)

![Diagram: maximum average pass ratio](../diagrams/sbc-solution-1792.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Rank the classes by their gain]
    B[Take the largest gain]
    C[Add the student there]
    D[That class gain shrinks]
    E[Put it back and repeat]
    A --> B
    B --> C
    C --> D
    D --> E
```

</details>
