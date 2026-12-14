# Buffered input without changing parsing semantics

## Central idea

Read a block of bytes from the input stream, then serve individual parser reads from that block. Refill only when the block is exhausted.

## Why it works

Many parser steps can reuse one underlying stream read. The buffer changes where bytes come from, while nextInt still applies the same token grammar across buffer boundaries.

## Recognition clues

Large simple token input and a measured or plausible parsing overhead concern. Correctness remains more important than a presumed speed gain.

## Preconditions

Maintain position and limit consistently, distinguish EOF from a byte value and keep token state across refills.

## Typical problem types

Fast integer input for large test files and byte-oriented stream processing.

## Template implementation

```java
  private int read() throws IOException {
    if (position >= limit) {
      limit = input.read(buffer);
      position = 0;
      if (limit < 0) return -1;
    }
    return buffer[position++] & 255;
  }
```

This method is extracted from the tested Java source. Keep the owning class, imports and referenced fields/helpers from the [complete compiled implementation](../01-programming-fundamentals/src/main/java/atlas/basics/FastInput.java). This class provides `FastInput`. Run the topic JUnit tests. A method excerpt is not a separate standalone class.

## Worked example

A token starting after 8191 spaces can cross the 8192-byte refill boundary without losing its remaining digits.

## Step-by-step dry run

In the boundary test, 8191 spaces precede token `12345`. The first digit occupies the last byte of the initial 8192-byte block. The parser has accumulated -1 when the buffer runs out. Refill resets the byte position, not the numeric result. Digits 2, 3, 4 and 5 then extend the same result to -12345. A buffer boundary is not EOF.

## Pattern-specific diagram

![Diagram: buffered input](diagrams/buffered-input.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["buffer position reaches limit"] --> B["read next byte block"]
 B --> C{"stream returned EOF?"}
 C -->|yes| D["report EOF"]
 C -->|no| E["position reset; consume bytes"]
 E --> A
```

</details>

[Editable source](diagrams/buffered-input.mmd).

## Complexity

O(C) total byte work for C consumed bytes, with an 8192-byte fixed buffer. Performance constants depend on stream and workload and are not benchmarked here.

## Common variants

BufferedReader for character input, larger or smaller buffers and buffered output for many small writes.

## Common mistakes

Resetting numeric token state on refill, interpreting byte -1 as EOF before converting unsigned byte values, or assuming a fast parser may ignore malformed input.

## Failure conditions

A byte parser with ASCII assumptions is unsuitable for arbitrary encoded text unless decoding is added. Buffering cannot fix a wrong input grammar.

## Alternative patterns

Use standard buffered character tools when Unicode text or line boundaries matter more than minimal token overhead.

## Practice problems

[Practice with increasing hints and an original solution](../problem-sets/running-sum.md). 

## Related patterns

[Parsing a declared token grammar](input-parsing.md) | [Independent test cases with state reset](independent-cases.md)

[Fundamentals topic](../01-programming-fundamentals/README.md) | [Repository root](../README.md)
