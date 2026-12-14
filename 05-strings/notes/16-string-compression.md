# String Compression

[String chapter](../README.md) | [Repository root](../../README.md)

## Notice what is being grouped

For `aabbccc`, the groups are `aa`, `bb`, and `ccc`. Writing each symbol once and its repeated count gives `a2b2c3`. The useful clue is consecutive repetition. A frequency map would lose order and merge separate runs: `aabaa` has runs `aa`, `b`, `aa`, not one group of four a's.

The source row maps to Two Pointers and Run-Length Encoding. The first tells me how to read old data while writing a shorter prefix. The second tells me what each group means and how to represent it. They answer different parts of the problem. A sliding window that searches for a best substring is unnecessary when every maximal run must be emitted.

## Prerequisites and contracts

Read [string traversal](01-string-traversal.md), [reversal](02-string-reversal.md) for mutation and [subsequence checking](13-subsequence-checking.md) for ordered scans. This lesson uses zero-based Java `char` positions. A char is one UTF-16 code unit. It need not be a complete Unicode character, visible symbol or grapheme. Two adjacent emoji can consist of four alternating surrogate units and therefore four runs here.

The library accepts any non-null `char[]`, including empty input. `allocated` returns a fresh array and leaves its input alone. `inPlace` changes the supplied array and returns a logical prefix length. The physical Java array length does not change. Its remaining tail is unspecified output, not part of the encoding. Null inputs throw NullPointerException. The structured run form is covered separately below.

## Start with an allocated output

I first find the end of a run without editing the source. Emit its character once. If the count exceeds one, emit its decimal digits. Set read to the discovered end and repeat. Each input position belongs to one run, so there is no need to repeatedly build substrings or remove the front of a string.

```java
    public static char[] allocated(char[] values) {
        Objects.requireNonNull(values, "values");
        StringBuilder output = new StringBuilder();
        int read = 0;
        while (read < values.length) {
            int end = read + 1;
            while (end < values.length && values[end] == values[read]) end++;
            output.append(values[read]);
            int count = end - read;
            if (count > 1) output.append(count);
            read = end;
        }
        char[] result = new char[output.length()];
        output.getChars(0, output.length(), result, 0);
        return result;
    }
```

A one-element group emits one unit. For count c>=2 it emits one symbol and digits(c) units. This is at most c, so output length m never exceeds input length n. Alternating input may not shrink at all. The allocated version takes O(n+1) time and O(n+1) auxiliary storage in the worst case, counting its growing builder and returned array. Its fresh returned storage is O(m), with an empty result requiring only constant overhead. Calling this version constant-space because it returns an array would hide the builder.

## Remove the output buffer with read and write

The input already has enough room because no encoded run is longer than its original run. Keep `read` at the first unconsumed unit and `write` at the first free output slot. Discover the entire run before writing. Advance read to its end, then emit the symbol and optional digits behind read. The [two-pointer invariant](../../patterns/run-compression-read-write.md) proves that those writes cannot corrupt unread input.

![Diagram: String Compression](../diagrams/16-string-compression.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Input aa bbb cccccccccc] --> B[Find complete a run: count 2]
 B --> C[Write a then digit 2]
 C --> D[Find b run: count 3]
 D --> E[Write b then digit 3]
 E --> F[Find c run: count 10]
 F --> G[Write c then digits 1 and 0]
 G --> H[Return logical prefix a2b3c10 of length 7]
```

</details>

[Editable source](../diagrams/16-string-compression.mmd).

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

The divisor starts at one and grows to the highest power of ten no greater than count. Repeated quotient/remainder reads digits left to right. For count 12, divisor 10 emits 1, then divisor 1 emits 2. This avoids allocating a count String in the in-place method. The divisor cannot overflow: it only multiplies while another decimal place fits inside a positive int count. With the largest int count its highest divisor is 1000000000, still representable.

## Dry run: the returned prefix is the result

For `aa` followed by twelve b's, start at read 0/write 0. The first run ends at 2. Set read 2, emit a at 0 and 2 at 1, leaving write 2. The b run ends at 14. Set read 14, emit b at 2,1 at 3,2 at 4, leaving write 5. The logical output is `ab12` only when there is a single leading a. For this two-a input it is `a2b12`, length 5. That distinction catches a surprisingly easy dry-run error.

The [full read/write trace](../../worked-examples/compression-read-write-trace.md) follows `aabbbcccccccccc` and shows all run boundaries. Read never moves backwards. Each run makes progress because end starts at read + 1.

## Why it is correct

Before every run, the prefix before write is the correct encoding of everything before read. The unread suffix is unchanged. Discovering a maximal equal-unit run identifies exactly the next required group. Emitting the symbol and optional count gives its prescribed representation. Encoded length at most run length keeps write at or before the consumed boundary, so the suffix stays intact. At termination read=n, and the invariant covers the whole original input. This proves both the result and safe mutation, rather than only observing that examples work.

## Time and memory

Run discovery visits n input units altogether. Count writing emits at most n units altogether. Finding the leading decimal divisor visits a bounded number of decimal places per run; those digit counts are also bounded by total consumed length. Time is O(n+1), including empty input. The in-place version uses O(1) auxiliary space and no recursion or per-run String. The original n-unit caller buffer remains allocated. Clearing its tail is unnecessary work and is not part of the judge contract.

## Encoding is not always a reversible codec

The judge convention is not self-delimiting for arbitrary input. Literal `a12` and twelve a's both produce `a12`. Neither a greedy digit parser nor a frequency map can recover which was intended. [Structured run-length encoding](../../patterns/structured-run-length-encoding.md) stores `(unit,count)` pairs and round-trips both inputs. Do not claim that the in-place judge format is a universal compressor or decoder. Singletons and alternating input may save no space.

## Boundaries and mistakes

Empty library input returns length 0. One unit remains unchanged. A run of ten needs two count digits. Adjacent runs with the same global frequency still stay separate. Save the run symbol and finish discovering end before overwriting. Return write, not the number of groups or the unchanged physical array length. Read only the returned prefix. Avoid counting surrogate pairs as one character unless the algorithm has explicitly been redesigned for code points.

## Choose the right output contract

Use an allocated output when ownership matters more than scratch storage. Use read/write compaction for the specific in-place format. Use structured runs when later reconstruction or literal decimal digits matter. For the longest equal run, track a maximum without writing any encoding. The [comparison](../../comparisons/run-compression-output-contracts.md) and [practice guide](../../problem-sets/string-compression-practice.md) work through these choices. Lossless general-purpose compression and optimal compression after deletions are different tasks, not completed by this source row.

## Revision and interview questions

Why do writes not destroy the next run? The complete current run is consumed first, and its output length does not exceed its input length. Why is a frequency map wrong? It merges nonadjacent equal symbols. Does O(1) extra space mean the array gets smaller? No, only a meaningful prefix is returned. Can I always decode `a12`? No, not without a representation that separates literals from counts. Why not append the count 1? The specified singleton rule omits it.

Run the chapter demo after `mvn -pl 05-strings -am test`, then `java -cp 05-strings/target/classes atlas.strings.CompressionDemo`. The [library](../src/main/java/atlas/strings/RunLengthCompression.java), [checked judge adapters](../src/main/java/atlas/strings/CompressionJudge.java), [demo](../src/main/java/atlas/strings/CompressionDemo.java) and [tests](../src/test/java/atlas/strings/RunLengthCompressionTest.java) are ordinary Java 17 sources. Only Atlas 05.16 gains coverage.
