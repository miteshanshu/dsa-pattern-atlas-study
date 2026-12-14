# Solution: Finding MK Average (1825)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1825: implement a class `MKAverage(int m, int k)` with `void addElement(int num)` and `int calculateMKAverage()`. The average is -1 while the stream has fewer than `m` values. Otherwise copy the last `m` values, remove the `k` smallest and the `k` largest, and return the average of the rest, rounded down. Official limits: `3 <= m <= 10^5`, `1 < k*2 < m`, `1 <= num <= 10^5`, and at most 10^5 calls to the two methods.

![Diagram: Solution: Finding MK Average (1825)](../diagrams/sliding-median-solution-1825.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Queue holds the last m values"] --> B
 B["Low holds k smallest, high holds k largest"] --> C
 C["Mid holds the rest, with its sum"] --> D
 D["Each add: place, drop the oldest, rebalance"] --> E
 E["Average is mid sum over mid size"]
```

</details>

[Editable diagram](../diagrams/sliding-median-solution-1825.mmd).

## Approach

Keep the last `m` values in a queue, and split them into three ordered multisets: `low` with the `k` smallest, `high` with the `k` largest and `mid` with the rest. Each multiset is a sorted map from a value to its copies, with a size and a sum. A new value goes to `low` if it is at most the largest of `low`, to `high` if it is at least the smallest of `high`, and to `mid` otherwise. When the queue grows past `m`, the oldest value is removed from whichever multiset holds it. Then a `fix` step moves values at the two edges until `low` and `high` have their target sizes, which are `k` each once the window is full. Early on, when fewer than `2k` values exist, `low` fills first. The average is `mid.sum / mid.size`, or -1 while the stream is shorter than `m`. It is the second technique of the row, balanced ordered sets, with three parts instead of two.

## Native code

```java
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.TreeMap;

/** Standalone solution: the average of the last m values without the k smallest and k largest, with three ordered multisets. */
public final class MKAverageWindow {
    private static final class Multiset {
        final TreeMap<Integer, Integer> counts = new TreeMap<>();
        int size;
        long sum;

        void add(int v) { counts.merge(v, 1, Integer::sum); size++; sum += v; }

        void remove(int v) {
            int left = counts.get(v) - 1;
            if (left == 0) counts.remove(v); else counts.put(v, left);
            size--;
            sum -= v;
        }

        int first() { return counts.firstKey(); }

        int last() { return counts.lastKey(); }
    }

    private final int m, k;
    private final Deque<Integer> window = new ArrayDeque<>();
    private final Multiset low = new Multiset(), mid = new Multiset(), high = new Multiset();

    public MKAverageWindow(int m, int k) {
        this.m = m;
        this.k = k;
    }

    private void fix() {
        int total = window.size();
        int lowTarget = Math.min(k, total);
        int highTarget = Math.min(k, total - lowTarget);
        while (low.size > lowTarget) { int v = low.last(); low.remove(v); mid.add(v); }
        while (high.size > highTarget) { int v = high.first(); high.remove(v); mid.add(v); }
        while (low.size < lowTarget) {
            Multiset from = mid.size > 0 ? mid : high;
            int v = from.first();
            from.remove(v);
            low.add(v);
        }
        while (high.size < highTarget) { int v = mid.last(); mid.remove(v); high.add(v); }
    }

    public void addElement(int num) {
        window.addLast(num);
        if (low.size > 0 && num <= low.last()) low.add(num);
        else if (high.size > 0 && num >= high.first()) high.add(num);
        else mid.add(num);
        if (window.size() > m) {
            int old = window.removeFirst();
            if (low.counts.containsKey(old)) low.remove(old);
            else if (mid.counts.containsKey(old)) mid.remove(old);
            else high.remove(old);
        }
        fix();
    }

    public int calculateMKAverage() {
        if (window.size() < m) return -1;
        return (int) (mid.sum / mid.size);
    }
}
```

## Complexity

Time O(log m) for each `addElement`, because each map operation is logarithmic and `fix` moves a bounded number of values per call. `calculateMKAverage` is O(1). Space O(m). The sum of the middle part can reach `m` times 10^5, which is 10^10, so the sums are `long`, and the division is done on `long` values and cast after.

## What was tested

The native class returns the official sequence `null, null, -1, null, 3, null, null, null, 5` for the example calls. It matches a direct sort-and-add over the last `m` values on 1500 random streams of 25 values, with `m` from 3 to 10 and `k` up to `(m - 1) / 2`, in `SlidingMedianPracticeTest`. The same test file runs a stream of 100000 values with `m = 100000` and `k = 1`. The separate harness (seed 1019, 30000 cases) printed `ok 30000 seed 1019`. The saved official data has no Java method template, so the names follow the problem statement and the class was not run against an online judge.

## Mistakes to avoid

Rebuilding the three parts from the queue on each call, which is O(m log m). Using one sorted structure and walking to the middle. Forgetting to remove the oldest value from the right multiset when equal values live in more than one. Computing the average with `int` sums. Moving only one value at a time when the early stream needs more. Dividing by `m - 2k` before the window is full.

## A dry run with m = 3 and k = 1

Official example 1 answers -1, 3 and 5 for the three calls.

- **Add 3.** The first value goes to `mid`, then `fix` moves it to `low`, because `low` has target 1.
- **Add 1.** The value is at most the largest of `low`, so it goes to `low`, which now holds 1 and 3. `fix` moves 3 to `mid` and then to `high`, which has target 1. The state is `low {1}`, `high {3}`. The calculation returns -1, because only 2 values exist.
- **Add 10.** It is at least the smallest of `high`, so it goes to `high`, which holds 3 and 10. `fix` moves 3 to `mid`. The state is `low {1}`, `mid {3}`, `high {10}`, and the average is 3.
- **Add 5, 5 and 5.** Each new value pushes the oldest out. After the third, the window is 5, 5 and 5. `low {5}`, `mid {5}`, `high {5}`, and the average is 5.

## Why three parts are enough

The answer needs the sum of the middle `m - 2k` values of the window, never the order inside them. The `k` smallest and the `k` largest are the only parts that must be kept apart, and each is a set with an exact size. Every add and every removal changes one part by one value, and `fix` moves at most a few values across an edge to restore the two sizes. So the sum of the middle is kept by adding and subtracting single values, with no rescan.
