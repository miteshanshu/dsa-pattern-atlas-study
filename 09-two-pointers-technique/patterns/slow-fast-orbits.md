# Slow-fast orbit: use relative progress, then recover the entry

[Two pointers chapter](../README.md) | [Repository](../../README.md)

## Recognition and model

Use this pattern when repeatedly applying the same successor to a state gives one deterministic path. Node identity matters. The orbit is finite or eventually periodic. A linked list with nullable next references is one example; an integer successor table is an explicit testable model. Branching graph traversal is not one orbit unless a rule picks exactly one successor per state.

The standalone template below requires a prevalidated next table: each next value and head is -1 or a valid ID. Its core counterpart validates the whole table first. That difference affects total complexity, especially when most IDs are unreachable. Neither routine changes the table. The [main lesson](../notes/02-same-direction-two-pointers.md) contrasts this state with read-write compaction.

## Baseline and detection proof

A visited set or boolean table remembers each entered ID. Repeating the first previously visited ID identifies the cycle entry. Terminating at-1 means no cycle. With reachable length r this walk is O(r), but storage is O(r) for a set or O(n) for our boolean baseline. Repeated equal payloads are not evidence of a repeated ID.

Start slow and fast at head. Each iteration advances slow once and fast twice, after checking fast and next[fast] are not-1. Compare after movement. If the orbit terminates, the guard stops without dereferencing-1. If it cycles, let mu be the prefix length and lambda the positive cycle length. After t>=mu iterations the cursors are on the cycle. Their offsets differ by t modulo lambda, so a positive multiple of lambda produces equality. Within at most lambda further iterations after slow enters, they meet.

At the meeting t is a multiple of lambda. Reset slow to head and keep fast at the meeting. Move both once each iteration. After mu moves, slow reaches entry and fast is at offset(t-mu)+mu=t, zero modulo lambda. Before mu, slow is outside the cycle and cannot equal fast. Hence the next meeting is exactly entry, not merely an arbitrary cycle node. When mu=0, resetting produces immediate equality at head, which is the correct entry.

## Concrete trace

For next=[1, 2, 3, 4, 2], head 0, the orbit is 0, 1, 2, 3, 4, 2,... . The prefix length is 2 and cycle length 3. After iterations 1, 2, 3 the slow/fast pairs are(1, 2),(2, 4),(3, 3). Reset slow 0, fast 3. The recovery pairs after one and two moves are(1, 4),(2, 2). Return 2. The [ledger](../worked-examples/forward-state-ledger.md) ties this to actual compiled output.

A self-loop meets after one detection iteration. Two-node cycles work without special cases. Empty input with head=-1 has no iteration and returns-1. A disconnected invalid successor still rejects in the validated core even if head cannot reach it. Do not silently describe that validation cost as reachable-only time.

## Complexity and limits

On prevalidated input, time is O(mu+lambda) for a cyclic orbit and O(r) for a terminating orbit, with O(1) auxiliary space. The validated core pays an O(n) scan first, so total O(n) time and O(1) auxiliary space. The boolean baseline uses O(n) extra storage. There is no returned path allocation, only an int entry ID.

Do not replace fast's two steps with an arbitrary speed and retain the same reset proof. Detection may still occur, but the congruence used for entry recovery changes. Do not compare payloads or check the initial equality as proof. Do not walk fast.next.next before its guard. The template is not a cycle enumerator for general branching graphs and not a safe way to validate IDs.

## Practice and revision

Core tests enumerate every successor table through five nodes and all heads, including-1, against an independent visited-set oracle.200000-node terminating and cyclic chains test scale. The standalone template passes 30000 additional independent queries. These are local checks. Dedicated linked-list cycle and duplicate-number source rows remain separate work; this guide covers the mapped slow-fast technique, not their complete applications.

Explain the two phases without code. Identify where positive t matters, why lambda cannot be 0, why a null guard can stop an acyclic path, and why the entry reset needs t divisible by lambda. Compare the [reader-writer template](read-write-commit.md): its slow pointer counts committed output and has no cycle arithmetic.

## Visual contract

![Diagram: slow-fast-orbits](../diagrams/slow-fast-orbits.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph A[Phase 1: detect]
 A1{Two fast steps?} -->|No| A4[No cycle]
 A1 -->|Yes| A2[Slow 1, fast 2]
 A2 --> A3{Same ID?}
 A3 -->|No| A1
 end
 subgraph B[Phase 2: entry]
 B1[Reset slow to head] --> B2{Same ID?}
 B2 -->|Yes| B4[Return entry]
 B2 -->|No| B3[Both move 1]
 B3 --> B2
 end
 A3 -->|Yes| B1
```

</details>

[Editable diagram file](../diagrams/slow-fast-orbits.mmd)

## Exact Java 17 implementation

```java
public final class OrbitSlowFast {
    private OrbitSlowFast() {}
    /** Prevalidated finite successor table: each successor and head is -1 or a valid ID. */
    public static int entry(int[] next, int head) {
        int slow = head, fast = head;
        while (fast != -1 && next[fast] != -1) {
            slow = next[slow]; fast = next[next[fast]];
            if (slow == fast) {
                slow = head;
                while (slow != fast) { slow = next[slow]; fast = next[fast]; }
                return slow;
            }
        }
        return -1;
    }
}
```
