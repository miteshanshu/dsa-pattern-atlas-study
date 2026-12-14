# 2360, a repeated old component is not a new cycle

[Chapter](../README.md) | [Repository](../../README.md)

## Contract and recognition

[2360 Longest Cycle in a Graph](https://leetcode.com/problems/longest-cycle-in-a-graph/) is currently Hard. edges gives at most one outgoing edge per node. A-1 means termination. Return the longest cycle across all components, or-1. Current official n is 2 through 100000 and official inputs have no self-loops.

One successor makes linked-chain reasoning useful, but one chosen head may miss another component. Restarting a complete Floyd traversal from every node can be quadratic on a long chain. The [comparison](../comparisons/one-successor-or-global-visitation.md) separates this global output from [141](reference-cycle-141.md) and [142](reference-entry-142.md).

## Baseline and the missing distinction

For each start, clear a position array and walk until termination or a node already on that path. A repeated node gives the difference between its two path positions. Take the maximum over starts. It is correct, but repeated scans and clearing cost O(n²) worst-case time and O(n) peak auxiliary space. [SuccessorCycles.byFreshPaths](../src/main/java/atlas/twopointers/SuccessorCycles.java) keeps that baseline explicit.

A single global seen flag avoids repeated scans, but a repeat alone does not prove this current walk closed a cycle. The walk may merge into an old component. We need to distinguish a node seen on this walk from one seen earlier.

## Global stamps and proof

Assign each globally unseen node an increasing positive timestamp. Before a fresh walk, save firstTime, the smallest timestamp it could assign. Walk only while the successor exists and the node has no global stamp.

If the walk ends at-1, it found no loop. If it ends at a stamped node with stamp<firstTime, it reached old work. If stamp>=firstTime, that node occurred on this walk. All stamps between that first occurrence and the last assigned timestamp are consecutive path positions, so cycle length is time-stamp[node]+1.

Every node is stamped at most once across all inner loops. Later roots already stamped are skipped. Thus total traversal is O(n), not O(n) per root. The stamp array uses O(n) auxiliary space. The clock never exceeds n. firstTime=time+1 is evaluated only for a globally unvisited root, so at that point time<n.

## Complete ordinary Java implementation

The [native source](../native/successor-longest-2360/Solution.java) trusts official array-domain constraints. Its [adapter](../src/main/java/atlas/twopointers/adapters/Longest2360.java) changes only package and outer class. The separate [checked API](../src/main/java/atlas/twopointers/SuccessorCycles.java) validates every successor before following indices and also allows empty arrays and self-loops.

```java
class Solution {
  public int longestCycle(int[] edges) {
    int[] stamp = new int[edges.length];
    int time = 0;
    int answer = -1;
    for (int root = 0; root < edges.length; root++) {
      if (stamp[root] != 0) continue;
      int firstTime = time + 1;
      int node = root;
      while (node >= 0 && stamp[node] == 0) {
        stamp[node] = ++time;
        node = edges[node];
      }
      if (node >= 0 && stamp[node] >= firstTime) {
        answer = Math.max(answer, time - stamp[node] + 1);
      }
    }
    return answer;
  }
}
```

## Trace both a real loop and an old merge

For[3,3,4,2,3], start 0 stamps node 0 at 1, node 3 at 2, node 2 at 3 and node 4 at 4. It returns to 3, stamped 2 during this walk, so length=4-2+1=3. Start 1 begins with firstTime 5, stamps 1 at 5 and then enters 3 with stamp 2. Since 2<5, this merge is not a new cycle. The answer stays 3.

For[2,-1,3,1], start 0 walks 0,2,3,1 then terminates. No cycle exists. All nodes are now stamped, so later roots add no work and the result is-1.

For a disconnected trap[1,0,0,2,5,4], the first component has a 2-cycle, later chains merge into it, and nodes 4/5 form another 2-cycle. Old stamps must not fabricate a longer result from the gap between unrelated global timestamps.

## Edges, costs and revision

The checked version rejects null or any successor below-1 or at least array length before indirect reads. It never writes input. It permits a self-loop and returns 1 for it, even though official 2360 inputs exclude that case. Its empty array returns-1. The native solution is not advertised as a checked API for malformed input.

O(n) work includes initialization and, in the checked API, complete validation. Peak auxiliary storage is O(n). No recursion is used, so a 100000-node chain does not consume a 100000-frame stack. A general branching directed graph needs a different traversal invariant, not this one-successor stamp walk.

The [practice tests](../src/test/java/atlas/twopointers/SuccessorCyclePracticeTest.java) compare all small partial successor maps with an independent per-start baseline. Separate native executions do the same on seeded maps and preserve input. The [main lesson](../notes/16-linked-list-cycle-detection.md) remains about Floyd; this Hard extension teaches when its constant-space one-head guarantee is not the whole requirement. No online accepted verdict or later-row completion is claimed.

![Diagram: current walk cycle 2360](../diagrams/current-walk-cycle-2360.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Stop a fresh walk<br/>choose ONE outcome"] --> B["Node is -1<br/>terminated<br/>no new cycle"]
 A --> C["OR stamp below firstTime<br/>merged into old component<br/>no new cycle"]
 A --> D["OR stamp at least firstTime<br/>current-walk repeat<br/>length = time - stamp + 1"]
 B ~~~ C
 C ~~~ D
```

</details>

[Editable diagram](../diagrams/current-walk-cycle-2360.mmd) | [SVG](../diagrams/current-walk-cycle-2360.svg)
