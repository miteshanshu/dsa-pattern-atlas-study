# IPO with Eligibility and Profit Frontiers

![Diagram: capital-frontier](../07-sorting-algorithms/diagrams/capital-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Capital 0; release project profit 1 requiring 0"] --> B["Choose 1; capital becomes 1"]
 B --> C["Release profits 2 and 3 requiring 1"]
 C --> D["Choose 3; capital becomes 4"]
 D --> E["k=2 exhausted; return 4"]
```

</details>

[LeetCode 502: IPO](https://leetcode.com/problems/ipo/) is Hard and free. Its Java entry point is `public int findMaximizedCapital(int k, int w, int[] profits, int[] capital)`. At most k distinct projects may be selected. Requirements are thresholds, not money spent. Profits are nonnegative and added to current capital after completion. The answer fits signed int.

Live constraints are 1 <= n, k <= 100000, 0 <= w, capital[i] <= 10^9 and 0 <= profits[i] <= 10000. The implementation also supports zero projects or k 0 as an extension. It validates equal lengths and nonnegative inputs, preserves both arrays, accumulates in long and uses an exact int conversion. Returning a wrapped overflow would be a contract bug even though native inputs promise a fitting answer.

## Baseline and recognition

Try every sequence of up to k distinct currently affordable projects. That exhaustive search is exponential/factorial in the number of projects, but it is an independent oracle for tiny inputs. A repeated scan for the best eligible project reduces the search once greediness is proved, but still spends O(kn) scan time.

A sorted threshold cursor answers which projects have become eligible. A max-profit heap answers which currently eligible project is best. One order cannot directly answer both questions. A sorted profit list alone may repeatedly revisit unaffordable projects. A capital min heap alone reveals the cheapest threshold, not the best available profit.

## Prove the greedy decision

Take any optimal feasible sequence from current capital. Let g be the largest profit among currently eligible projects. If the sequence is empty, selecting g cannot reduce capital because its profit is nonnegative. If its first choice is another project o, doing g first gives at least as much capital as doing o first. Every subsequent threshold previously reachable remains reachable because capital was not spent and profits are nonnegative.

If g appeared later, remove that later occurrence and place o in its old position. Before that position, replacing o with g only increases capital; at that position o is feasible because it was feasible at the original starting capital. Afterwards the accumulated profit matches. If g did not occur later, replace o with g and keep the remaining choices. The sequence uses no duplicate project and earns no less. Therefore some optimal sequence starts with g. Apply the same argument after each chosen project.

This argument fails when a project consumes its capital threshold, unlocks dependencies by identity, reduces capital with negative profit under a different requirement, or has other stateful interactions. The heap does not by itself prove optimality.

## Original native-compatible implementation

```java
class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        java.util.Objects.requireNonNull(profits); java.util.Objects.requireNonNull(capital);
        if (k < 0 || w < 0 || profits.length != capital.length)
            throw new IllegalArgumentException("invalid project input");
        int n = profits.length; int[][] projects = new int[n][2];
        for (int i = 0; i < n; i++) {
            if (profits[i] < 0 || capital[i] < 0) throw new IllegalArgumentException("nonnegative values required");
            projects[i][0] = capital[i]; projects[i][1] = profits[i];
        }
        java.util.Arrays.sort(projects, java.util.Comparator.comparingInt(p -> p[0]));
        java.util.PriorityQueue<Integer> ready = new java.util.PriorityQueue<>(java.util.Comparator.reverseOrder());
        long money = w; int next = 0;
        for (int picked = 0; picked < k; picked++) {
            while (next < n && projects[next][0] <= money) ready.offer(projects[next++][1]);
            if (ready.isEmpty()) break;
            money += ready.remove();
        }
        return Math.toIntExact(money);
    }
}
```

Sorting local pairs preserves caller arrays. Each pair moves across the eligibility cursor exactly once, so each project enters the heap once and can be selected at most once. Profit ties are interchangeable under the problem's independence assumptions. `comparingInt` and reverse-order comparison avoid subtraction overflow.

## Dry run and official examples

For k 2, w 0, profits`[1,2,3]`, capital`[0,1,1]`, release only profit 1. Choose it, capital 1. Release profits 2 and 3, choose 3, capital 4. Two choices are used, so return 4. For k 3 and thresholds`[0,1,2]`with the same profits, choose 1 then 2 then 3 and return 6.

If no project is eligible, the heap is empty and no sequence can start. Stop even if unvisited projects exist. A zero-profit eligible project may be selected, but cannot reduce capital; selecting it is harmless when the goal says at most k. All currently eligible projects are released before choosing, otherwise a better available profit might be missed.

## Cost and verification

Local pairs and the frontier store O(n) values. Sort costs O(n log n). Every project is inserted once and at most min(k, n) is removed, so total O(n log n + min(k, n) log(n+1)) time, normally written O(n log n). Java's object-array sort may use auxiliary memory, already covered by O(n) storage. The algorithm does not claim constant space or in-place operation.

Tests compare 6000 seeded tiny inputs with every feasible project schedule, preserve both input arrays and check both official examples. A 100000-project case reaches 2000000000 capital, and an out-of-native-range case verifies overflow rejection. The standalone harness checks the exact judge file independently. These are local correctness checks, not online acceptance.

See [heap practice](../problem-sets/heap-frontier-practice.md), [construction](../patterns/bottom-up-heap-construction.md), [extraction](../patterns/shrinking-root-extraction.md) and [heap versus sorting](../comparisons/heap-sort-and-priority-frontiers.md). The eligibility cursor resembles a sorted sweep; the profit heap supplies repeated maximum extraction, while the exchange argument supplies the greedy proof.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
