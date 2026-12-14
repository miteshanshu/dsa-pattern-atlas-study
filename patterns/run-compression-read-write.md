# Read and Write Pointers for Run Compression

[String chapter](../05-strings/README.md) | [Repository root](../README.md)

## Recognition: ordered groups, shorter output

Use this pattern when adjacent equal values form maximal groups, every group must produce output, order must remain unchanged and each group's encoded size fits within the space it consumes. Those conditions matter more than seeing the words two pointers. Sorting would change group boundaries. A sliding window is a different tool when the question asks for an optimal substring rather than an output for every run.

The full [String Compression lesson](../05-strings/notes/16-string-compression.md) gives the compiled Java template. It uses read for the next old unit and write for the next result slot. End is a temporary scan cursor, not a third independently moving region.

![Diagram: Read and Write Pointers for Run Compression](../05-strings/diagrams/compression-read-write.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Invariant: encoded prefix ends at write] --> B[Unread suffix begins at read]
 B --> C[Discover one full run through end]
 C --> D[Set read to end]
 D --> E[Emit at most the consumed run length]
 E --> F[New write is at or before read]
 F --> G[Unread suffix stays untouched]
```

</details>

[Editable source](../05-strings/diagrams/compression-read-write.mmd).

## Template implementation

```java
    public static int inPlace(char[] values) {
        Objects.requireNonNull(values, "values");
        int read = 0;
        int write = 0;
        while (read < values.length) {
            char value = values[read];
            int end = read + 1;
            while (end < values.length && values[end] == value) end++;
            int count = end - read;
            // Discover the entire run before any write can change it.
            read = end;
            values[write++] = value;
            if (count > 1) {
                int divisor = 1;
                while (count / divisor >= 10) divisor *= 10;
                for (; divisor > 0; divisor /= 10)
                    values[write++] = (char) ('0' + count / divisor % 10);
            }
        }
        return write;
    }
```

This method belongs to [RunLengthCompression](../05-strings/src/main/java/atlas/strings/RunLengthCompression.java). It rejects null input and defines empty input as a zero-length prefix.

## The safety inequality

At the start of a run, write<=read. For one input unit, the singleton output has length 1. For c>=2, 1+digits(c)<=c: c=2 through 9 use 2 output units; c=10 through 99 use 3; adding decimal places grows far more slowly than c. After discovering the run, oldRead+c=end. New write<=oldRead+encodedLength<=end. Every written position is therefore strictly before end. It cannot touch the still unread suffix beginning at end.

This argument assumes the entire run is discovered first. Writing a digit while still trying to detect the end of that same run can change what a later comparison sees. Keeping value in a local variable is another small protection: the source position at oldRead can be overwritten by earlier output.

## Trace the invariant rather than the pointer names

With input `aabbb`, the first run consumes positions 0 and 1. Output `a2` fills exactly those positions. At the next loop read=write=2. The b run consumes positions 2 through 4, then emits `b3` at 2 and 3. Read becomes 5 and write 4. Position 4 is outside the returned prefix and stays irrelevant. The output prefix is correct after each run, not necessarily after each individual digit write.

For a singleton-heavy input such as `abc`, read and write stay equal. There is no spare room to assume, but no spare room is needed. For a long run, write falls behind read. Neither case changes the invariant.

## Why this is linear

The outer loop runs once per group. Its inner discovery scans a disjoint run. Sum their lengths and the scan is n, not n multiplied by the group count. The decimal digit work is bounded by emitted output length, itself at most n. O(n+1) time and O(1) auxiliary storage describe the in-place variant. The returned length changes the logical view, not Java's physical array allocation.

## Where the template fails

Do not reuse this direction if a group can expand. For example, always writing a separator and a count for a singleton makes one input unit need several output units. Forward writes could then destroy unread data or exceed capacity. Either allocate output, precompute required capacity, or use a correctly proved backward-write algorithm with sufficient space. A claim that all run-length formats shrink would be false.

## Variants and practice

For [Consecutive Characters](../problem-sets/string-compression-practice.md), run discovery stays but the output becomes one maximum integer. For a safe allocated encoding, use the same grouping but a separate buffer. For an unambiguous codec, store structured pairs. Related [subsequence pointers](../05-strings/notes/13-subsequence-checking.md) also move monotonically, but match two sequences rather than compact one. Do not transfer the run-size safety proof to them without checking their own invariant.

A useful interview answer is: I consume a complete group before writing it, then prove its encoded representation cannot be longer than the group. That explains why forward mutation is safe.
