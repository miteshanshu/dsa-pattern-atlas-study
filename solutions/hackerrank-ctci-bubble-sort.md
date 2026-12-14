# Count exchanges and print the exact three lines

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Count exchanges and print the exact three lines](diagrams/hackerrank-ctci-bubble-sort.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current official Java entry
countSwaps with List of Integer"] --> B["Keep n complete passes
Compare n minus 1 pairs"]
 B --> C["Swap strict inverted neighbors
Increment long counter"]
 C --> D["Array is sorted"]
 D --> E["Print swap count line
Keep final period"]
 E --> F["Print first and last element
Return no value"]
```

</details>

[Editable diagram](diagrams/hackerrank-ctci-bubble-sort.mmd) | [SVG](diagrams/hackerrank-ctci-bubble-sort.svg)

[Official HackerRank task](https://www.hackerrank.com/challenges/ctci-bubble-sort/problem), Sorting: Bubble Sort, is Easy. Its native Java starter has `public static void countSwaps(List<Integer> a)` inside Result. Its main supplies an ArrayList. Official limits are length 2 through 600 and values 1 through 2000000. This is not an int-array returning function.

## Keep the given schedule

The statement supplies n complete passes, each comparing all n-1 neighboring pairs. Preserve that schedule in the standalone. Increment only when a strict decreasing pair swaps. At most n-1 passes are needed to sort, so later checks cause no swaps. The shorter library schedule finds the same inversion-based swap count with different comparisons.

For [6,4,1], exchange 6/4 then 6/1 to obtain [4,1,6]. The next pass exchanges 4/1, producing [1,4,6]. No later comparison swaps. Total is 3, first value 1 and last value 6.

## Complete current function

```java
import java.util.List;

/** Exact current Java function. The official harness supplies an ArrayList. */
class Result {
    public static void countSwaps(List<Integer> a) {
        long swaps = 0;
        int n = a.size();
        // Keep the task's n complete passes, rather than silently changing its loop.
        for (int pass = 0; pass < n; pass++) {
            for (int j = 0; j < n - 1; j++) {
                int left = a.get(j), right = a.get(j + 1);
                if (left > right) {
                    a.set(j, right);
                    a.set(j + 1, left);
                    swaps++;
                }
            }
        }
        System.out.println("Array is sorted in " + swaps + " swaps.");
        System.out.println("First Element: " + a.get(0));
        System.out.println("Last Element: " + a.get(n - 1));
    }
}
```

The [standalone file](../07-sorting-algorithms/judge/hackerrank-ctci-bubble-sort/Result.java) includes the import and full Result class. Use it with the supplied main, not a second conflicting public Solution class. The official valid inputs are nonempty, as required to print first and last values. The reusable library separately accepts empty arrays.

Exact example stdout is:

```text
Array is sorted in 3 swaps.
First Element: 1
Last Element: 6
```

Keep the period, spaces and capitalization. Return no value. The list is sorted before printing the first and last values.

## Why the count works

Repeated passes finish sorting. Each strict inverted-neighbor exchange removes exactly one inversion, so the counter equals the performed swap count and the initial strict inversions. Equal values retain order. long keeps a wider count than int. Direct key comparison avoids subtraction overflow.

The literal n-pass loop makes n(n-1) comparisons even for sorted input. Time is O(n squared) and auxiliary space O(1) for the official ArrayList harness. The method accepts List, but indexed get/set is not constant-time for every List implementation. Do not silently extend this cost to LinkedList.

## Independent checks

The exact function compiled alone and passed 100655 cases. Every case checks the mutated list against independently sorted values, counts inversions with a separate pair loop, and compares every character of captured stdout. Inputs include exhaustive lengths 2 through 7 over 1 through 5, 3000 seeded arrays throughout official limits, two length-600 boundary arrays and the three displayed examples. No online acceptance is claimed.

The [main note](../07-sorting-algorithms/notes/01-bubble-sort.md) uses an adaptive boundary for teaching. The [comparison](../comparisons/bubble-work-and-swap-count.md) separates its work from this task's literal schedule. [Height Checker](height-checker-1051.md) shows why mismatched positions are not this swap count.
