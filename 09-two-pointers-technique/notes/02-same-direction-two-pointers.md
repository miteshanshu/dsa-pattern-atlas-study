# Name the reader, writer or orbit before moving forward

[Two pointers chapter](../README.md) | [Repository](../../README.md)

Two positions moving forward are a shape, not a proof. I first name what each position means. A reader and writer build a final output prefix. A slow and fast cursor follow the same successor relation at different speeds. Window boundaries instead describe a candidate range. Their code can look similar while their reasons for moving are different.

Read [loops](../../01-programming-fundamentals/README.md), [array mutation](../../04-arrays/README.md) and [cost analysis](../../02-time-and-space-complexity/README.md) first. The previous [opposite-direction lesson](01-opposite-direction-two-pointers.md) removes unresolved endpoints. Here the [read-write pattern](../patterns/read-write-commit.md) grows an answer prefix, while the [slow-fast pattern](../patterns/slow-fast-orbits.md) compares progress through one orbit. Follow the [ledger](../worked-examples/forward-state-ledger.md) and [state comparison](../comparisons/forward-state-contracts.md) before copying a loop.

## Why a second position helps

Suppose the array is [3, 0, 3, 2, 2, 3,-1] and every 3 must disappear. Deleting one item by shifting its suffix is easy to understand. However, repeated deletions near the front repeat almost the same shifts. Our baseline keeps a logical size and rechecks the same index after shifting. It uses O(1) auxiliary space but O(n squared) worst-case time. On an all-removed input it shifts n-1, n-2,..., 0 cells. If nothing is removed it scans once.

A second output array is a different baseline: scan the input, append every retained value, then return an exact-sized copy. It takes O(n) time and O(n) output and temporary space. It leaves input unchanged. This is correct when extra storage is allowed, not a solution to a constant-extra-space requirement by itself. The in-place method removes that storage, not another factor of time compared with the copy baseline.

## The three regions of a stable filter

Before processing index read, [0, write) is exactly the retained subsequence of the original [0, read), in its original order. The region [write, read) has already been inspected and can be overwritten. The region [read, n) is still unread and must remain intact. The inequality 0 <= write <= read <= n is the overwrite-safety condition.

If values[read] is removed, advance only read. The final prefix is still correct. Otherwise copy that value into values[write] and advance write. The destination is no later than the source, so this cannot destroy a future input. Advancing read preserves the invariant. When read reaches n, write is the final logical length. Cells after write are unspecified leftovers, not part of the answer. An array does not physically shrink when an int length is returned.

For the example, the successive committed prefixes are [],[0],[0],[0, 2],[0, 2, 2],[0, 2, 2],[0, 2, 2,-1]. The final length is 4. Duplicate 2 s remain because filtering a particular value does not mean deduplicating all values. The method is stable even though some practice judges allow arbitrary order. It scans every input and writes at most once per retained input, so time is O(n), auxiliary space O(1), and returned length O(1).

## A keep decision can depend on committed output

For a nondecreasing array, allow at most k copies of each value. Before each read, [0, write) is the capped stable result for the original processed prefix. Keep the next value if write < k or it differs from values[write-k]. If it equals that earlier committed value, sorted order means the last k committed values are already that same value. Otherwise there are fewer than k copies of the new value in the output suffix.

For [-2,-2,-2, 0, 0, 5, 5, 5] and k=2, retain [-2,-2, 0, 0, 5, 5]. Compare against the committed prefix, not read-k in the changing input. This contract needs sorted values: [1, 2, 1] with k=1 retains both 1 s because they are not one run. A hash-counting filter is a different approach for unsorted global multiplicity. Our core validates sortedness before writing, rejects negative k, and returns 0 for k=0. Input remains unchanged when validation fails. Even k=0 pays the O(n) validation pass. Valid execution takes O(n) time and O(1) auxiliary space.

## Consume a run before writing its encoding

In char-array run compression, read identifies the end of a maximal equal-code-unit run and write appends its encoding. Save the run's character first. After consuming k input cells, emit one character and, if k>1, the decimal digits of k. The character array stores digits as characters, so twelve means two cells containing 1 and 2, not one char whose numeric value is twelve.

For k=1, output uses one cell. For k>=2, one plus the number of decimal digits of k is at most k. Therefore every run's encoding fits inside the input consumed for that run. At each run boundary write <= read. The complete-run scan happens before writes, so even a write at the run's first input cell is safe. Decimal remainders arrive backward; our method writes them then reverses only that digit segment. It allocates no count string or variable-size buffer. Digit work summed across all runs is O(n), so time is O(n) and auxiliary space O(1). Characters beyond the returned prefix are unspecified.

For abbbbbbbbbbbbcc, commit a, then b12, then c2, producing ab12c2. A singleton run has no trailing 1. Adjacent digit input is legal but the encoding is not necessarily uniquely decodable without another format rule. This is the requested transformation, not a general compression codec. Java char values are UTF-16 code units. Repeated supplementary characters have alternating surrogate units and need not form one equal-char run. No Unicode grapheme compression is claimed.

## Slow-fast means relative progress, not output

Now let next[id] be a successor ID or -1. Starting at head follows one deterministic orbit. Every finite orbit either ends at -1 or enters a cycle. The [slow-fast pattern](../patterns/slow-fast-orbits.md) derives why moving one and two links eventually meets inside that cycle, then why a reset finds its entry. Repeated payloads do not identify nodes: this API uses IDs and does not store payloads at all.

A visited boolean array is the baseline. Return the first repeated ID or -1 at termination. Floyd instead stores two cursors and performs no table writes. After a positive number t of iterations the slow cursor has taken t steps and fast has taken 2 t. Once both are in a cycle of length lambda, their relative position changes by one modulo lambda. They meet within another lambda steps. Equality before any movement is not a cycle test because both begin at head.

At a meeting, t is a multiple of lambda and t >= mu, where mu is the distance to entry. Reset slow to head, then move both one step. After mu steps, slow reaches entry and fast has moved from offset t-mu to offset t, which is zero modulo lambda. Before that, slow is on the noncyclic prefix and cannot equal a cycle node. The first new meeting is the entry. The null guard checks fast and its successor before two steps.

Our core validates every successor and head before walking, including unreachable IDs. That adds O(n) time even for head=-1 or an immediate self-loop. The walk costs O(mu+lambda) when cyclic, or O(reachable length) otherwise. Total time is O(n); Floyd uses O(1) auxiliary space and the visited baseline O(n). Empty next with head=-1 is valid. Invalid IDs reject, and neither method mutates next. This introduction does not close the later dedicated linked-list cycle source row.

## Choosing and testing the state

Use read-write when a stable output can be finalized from a consumed prefix and each write cannot overtake unread input. Use orbit slow-fast when repeated application of one successor defines identity and relative progress has a cycle argument. Use a window when its interior is a candidate requiring maintained counts or aggregates. The Hard 76 practice uses this last state as a contrast: moving forward alone does not justify reusing the compaction proof.

Forward in-place expansion can overwrite unread input. Replacing each x with xx in [x, a] writes over a before reading it. Extra capacity alone does not repair this direction; a backward write or separate output needs its own proof. Two nested forward loops are not automatically quadratic or linear: count total movements and work per movement. A pointer that repeatedly resets can repeat work.

## Implementation contracts and checks

[ForwardPointers](../src/main/java/atlas/twopointers/ForwardPointers.java) rejects null arrays. Filtering and run compression intentionally modify inputs; withoutValueCopy returns detached output. capSortedRuns checks order and allowance before mutation. Both cycle methods validate the full table, accept any valid head and leave links intact. Integer payloads are compared directly, never subtracted. Index and run counts stay within array length.

Core tests enumerate all three-value arrays through length 8, all three-code-unit compression inputs through length 9 and every functional successor table through five nodes with every head. They also cover 10000 random full-int filter inputs, invalid contracts, decimal digit boundaries, and 200000-node chains/cycles. Independent predicates, run builders and visited sets check results. Two complete Java 17 validations pass 1444 tests in 189 suites, zero failures, errors or skips. These are local checks, not online verdicts.

## Practice, revision and interview questions

The [practice route](../problem-sets/forward-practice.md) has Easy 27 filtering, Medium 443 compression and Hard 76 minimum covering window, with nine increasing hints and separate original solutions. Each native class and both templates compile independently. They are transfer exercises, not automatic completion of later removal, zero-moving, cycle or sliding-window source rows.

Explain why only [write, read) is scratch. Why must shift deletion recheck its index? Why does k-capping require sorted input? Why does run encoding fit before read? What changes for expanding transforms? Why is the starting slow==fast comparison meaningless? Why does entry recovery specifically use the 1: 2 proof? Why does our validated Floyd method still cost O(n) on head=-1? Finish by tracing a fresh input without relying on a memorized loop.

## Visual contract

![Diagram: 02-same-direction-two-pointers](../diagrams/02-same-direction-two-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph RW[Read and write state]
 A[Final prefix before write] --> B[Inspected gap before read]
 B --> C[Unread suffix starts at read]
 C --> D[Copy only into consumed positions]
 end
 subgraph OR[Orbit state, separate alternative]
 E[Follow one successor] --> F[One step versus two steps]
 F --> G[Relative progress detects a cycle]
 end
 D ~~~ E
```

</details>

[Editable diagram file](../diagrams/02-same-direction-two-pointers.mmd)

## Exact Java 17 implementation

```java
package atlas.twopointers;

import java.util.Arrays;
import java.util.Objects;

/** Forward travel does not imply one invariant: output prefixes differ from orbits. */
public final class ForwardPointers {
    private ForwardPointers() {}

    public static int[] withoutValueCopy(int[] values, int removed) {
        Objects.requireNonNull(values, "values");
        int[] result = new int[values.length];
        int size = 0;
        for (int value : values) if (value != removed) result[size++] = value;
        return Arrays.copyOf(result, size);
    }

    public static int removeByShifting(int[] values, int removed) {
        Objects.requireNonNull(values, "values");
        int size = values.length, read = 0;
        while (read < size) {
            if (values[read] != removed) read++;
            else {
                for (int i = read + 1; i < size; i++) values[i - 1] = values[i];
                size--; // Inspect this position again: the next item moved into it.
            }
        }
        return size;
    }

    public static int removeStable(int[] values, int removed) {
        Objects.requireNonNull(values, "values");
        int write = 0;
        for (int read = 0; read < values.length; read++)
            if (values[read] != removed) values[write++] = values[read];
        return write;
    }

    public static int capSortedRuns(int[] values, int allowed) {
        Objects.requireNonNull(values, "values");
        if (allowed < 0) throw new IllegalArgumentException("negative allowance");
        for (int i = 1; i < values.length; i++)
            if (values[i] < values[i - 1]) throw new IllegalArgumentException("input not sorted");
        if (allowed == 0) return 0;
        int write = 0;
        for (int read = 0; read < values.length; read++)
            if (write < allowed || values[read] != values[write - allowed])
                values[write++] = values[read];
        return write;
    }

    /** Counts are decimal char digits, not numeric char values. Tail is unspecified. */
    public static int compressRuns(char[] chars) {
        Objects.requireNonNull(chars, "chars");
        int read = 0, write = 0;
        while (read < chars.length) {
            int start = read;
            char value = chars[read];
            while (read < chars.length && chars[read] == value) read++;
            chars[write++] = value;
            int count = read - start;
            if (count > 1) {
                int digits = write;
                while (count > 0) {
                    chars[write++] = (char) ('0' + count % 10);
                    count /= 10;
                }
                for (int left = digits, right = write - 1; left < right; left++, right--) {
                    char old = chars[left]; chars[left] = chars[right]; chars[right] = old;
                }
            }
        }
        return write;
    }

    private static void requireOrbit(int[] next, int head) {
        Objects.requireNonNull(next, "next");
        if (head < -1 || head >= next.length) throw new IllegalArgumentException("invalid head");
        for (int node : next)
            if (node < -1 || node >= next.length) throw new IllegalArgumentException("invalid successor");
    }

    public static int cycleEntryVisited(int[] next, int head) {
        requireOrbit(next, head);
        boolean[] seen = new boolean[next.length];
        for (int node = head; node != -1; node = next[node]) {
            if (seen[node]) return node;
            seen[node] = true;
        }
        return -1;
    }

    /** Validates all successor IDs first, including those outside the head's orbit. */
    public static int cycleEntryFloyd(int[] next, int head) {
        requireOrbit(next, head);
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
