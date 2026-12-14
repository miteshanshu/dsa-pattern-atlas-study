# Trace Run Boundaries Before Writing

[String chapter](../05-strings/README.md) | [Repository root](../README.md)

## One input, three differently sized runs

Use input `aabbbcccccccccc`, length 15. Its a run has 2 units, its b run has 3 and its c run has 10. Read is the first unconsumed position. End is exclusive. Write is the first free result slot. All positions in the table refer to the same original array.

| Run | Read | End | c | Text | Write |
| --- | --- | --- | --- | --- | --- |
| a | 0 | 2 | 2 | a2 | 2 |
| b | 2 | 5 | 3 | b3 | 4 |
| c | 5 | 15 | 10 | c10 | 7 |

The first row exactly fills the consumed span. The second falls behind by one position. The final row falls behind by eight positions. At no row does write pass the consumed boundary end.

![Diagram: Trace Run Boundaries Before Writing](../05-strings/diagrams/compression-boundary-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[read 0 write 0] --> B[Consume aa through boundary 2]
 B --> C[Write a2: read 2 write 2]
 C --> D[Consume bbb through boundary 5]
 D --> E[Write b3: read 5 write 4]
 E --> F[Consume ten c units through boundary 15]
 F --> G[Write c10: read 15 write 7]
 G --> H[Only first 7 slots form the answer]
```

</details>

[Editable source](../05-strings/diagrams/compression-boundary-trace.mmd).

## The decimal count is not one array element

At the c run, count=10. Divisor begins 1, grows to 10, and stops because 10/10 is 1. Emit char('0'+10/10%10), which is 1. Divide divisor by 10, emit char('0'+10/1%10), which is 0. The output therefore has c,1,0 in three separate slots. Assigning count directly to a char would write a numeric code unit, not decimal text.

The [demo](../05-strings/src/main/java/atlas/strings/CompressionDemo.java) prints 7 and `a2b3c10` as its first two lines. New String(values,0,length) selects the meaningful prefix. New String(values) would include old tail contents and is not the result contract.

## Contrast two easily confused inputs

A single a followed by twelve b's encodes to `ab12`, length 4. Two a's followed by twelve b's encode to `a2b12`, length 5. A counter that emits count 1 would incorrectly change the first answer. A writer that assumes every count needs one digit would incorrectly change both twelve-b runs.

For all singletons, such as `abc`, output length remains 3. For empty library input, no run exists and output length 0. The official 443 judge disallows empty input; the library deliberately defines it. Those are separate API contracts, not contradictory examples.

## Check a run at the final position

No artificial sentinel character is appended to the input. The discovery loop checks end<length before reading values[end]. A run ending exactly at length is emitted normally. Trying to flush only when a different next symbol appears would forget the final run unless a separate flush is written. The chosen loop avoids that special case.

## What to verify by hand

After each run, read the output prefix and compare it with the encoding of the consumed original prefix. Then check write<=read and verify the unread suffix is unchanged. This small trace is more informative than inspecting the final array alone. The [read/write proof](../patterns/run-compression-read-write.md), [main lesson](../05-strings/notes/16-string-compression.md) and [practice](../problem-sets/string-compression-practice.md) use the same invariant with other data.
