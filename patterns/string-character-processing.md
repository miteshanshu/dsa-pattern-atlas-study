# Character processing with an explicit unit

[Source 05.01](../05-strings/notes/01-string-traversal.md) | [Strings](../05-strings/README.md) | [Root](../README.md)

## Idea and recognition

The word character hides several different contracts. Before comparing or changing one, decide whether the task means a UTF-16 unit, a decoded code point or a restricted alphabet symbol. The loop and predicate must agree. Java char is 16 bits, not a promise that a user's visible symbol fits one value.

## Visual explanation

![Diagram: string-character-processing](diagrams/string-character-processing.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["UTF-16 unit scan<br/>charAt visits every index"] --> B["A paired supplementary value<br/>occupies two separate units"]
 B --> C["Code-point scan<br/>codePointAt consumes a pair together"]
 C --> D["Advance by charCount<br/>A lone surrogate consumes one unit"]
 D --> E["ASCII conversion is narrower<br/>Change only A through Z"]
 E --> F["None promises grapheme counting<br/>or locale-sensitive casing"]
```

</details>

[Editable source](diagrams/string-character-processing.mmd).

## Units and safe movement

For `A` plus U+1F600 plus `A`, String.length is 4. charAt visits 0041, D83D, DE00, 0041. A code-point loop visits 0041, 1F600, 0041 at offsets 0,1,3. It reads with codePointAt(offset) and adds Character.charCount(value) to offset. Starting at 0 and advancing by the returned width keeps the next offset at a decoded boundary.

codePointAt does not reject malformed UTF-16. An unpaired surrogate is returned as its own numeric value and consumes one unit. The [compiled countCodePoint](../05-strings/src/main/java/atlas/strings/StringTraversal.java) makes that behavior explicit and accepts a target only in Java's numeric range 0..0x10FFFF. Surrogate-range targets can match lone surrogates, not halves inside a decoded pair. That range check is not a Unicode-scalar validation rule.

## ASCII processing

lowerAscii checks A<=value<=Z before adding a-A. The range check is the important part. Punctuation just outside the range, such as @ and [, stays unchanged. Lowercase a already has the desired form. Non-ASCII uppercase values are retained, not converted. The printable-ASCII judge contract makes this sufficient for 709. It does not make the method a general lowercase implementation.

lastWordLengthAscii recognizes only English letters and literal spaces and validates every input unit. A tab is not accepted as a separator. If a future task wants all Unicode whitespace or locale word boundaries, its predicate and tests must change. Silently accepting a wider meaning can change the problem.

## Correctness and cost

In the code-point scan, the processed prefix ends at offset and count summarizes decoded values inside it. One call consumes either a pair or one unpaired unit. Advancing by its width preserves that partition. n-offset decreases by at least 1, so termination follows. There are at most n visits, each bounded work, giving O(n) time and O(1) auxiliary space. The ASCII transformation writes exactly one output unit per input unit and uses O(n) time and storage.

## Counterexamples and variants

In e plus combining acute, there are two code points that may be seen as one written letter. Precomposed e-acute is one different code point. Counting either representation does not normalize the other. An emoji joined sequence can also contain several code points. A code-point loop is therefore not a visible-grapheme counter.

A char-based letter predicate cannot classify a supplementary letter as one value. Use an int code-point predicate when that is the requested classification, and choose the Unicode/version behavior deliberately. General language-sensitive case conversion can change output length or depend on locale. Those operations are outside this ASCII lesson, not hidden inside it.

## Practice and revision

[To Lower Case](../problem-sets/string-traversal-and-processing.md) gives a clear printable-ASCII boundary. [The worked trace](../worked-examples/string-units-and-prefix-state.md) shows paired and unpaired values separately. Revision check: state unit, alphabet, bounds, malformed-input behavior and output ownership before claiming correctness.


## Template implementation

```java
    public static int countCodePoint(String text, int target) {
        Objects.requireNonNull(text, "text");
        if (!Character.isValidCodePoint(target)) {
            throw new IllegalArgumentException("target outside Java code point range");
        }
        int count = 0;
        for (int offset = 0; offset < text.length(); ) {
            int value = text.codePointAt(offset);
            if (value == target) count++;
            offset += Character.charCount(value);
        }
        return count;
    }
```

This exact tested method belongs to [StringTraversal](../05-strings/src/main/java/atlas/strings/StringTraversal.java). Keep its class and Objects import. This is a method excerpt, not a standalone class.
