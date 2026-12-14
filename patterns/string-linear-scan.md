# Linear scan over a string

[Source 05.01](../05-strings/notes/01-string-traversal.md) | [Strings](../05-strings/README.md) | [Root](../README.md)

## Idea and recognition

I visit each position once and retain a summary of the prefix already read. This fits occurrence counts, validation, copying with a local change and word-state tracking. It does not mean the answer can always be one number. The state must preserve exactly what future steps need. For the last word, keeping only current loses the answer on trailing spaces.

## Prerequisites and contract

The [main note](../05-strings/notes/01-string-traversal.md) separates UTF-16 units from code points. This guide's unit loop uses charAt and increments by one. The input is an immutable String. Null is rejected. Empty input has an empty processed prefix and returns the initialized result. Code-point traversal uses a different width update.

## Visual explanation

![Diagram: string-linear-scan](diagrams/string-linear-scan.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start i at zero<br/>State describes empty prefix"] --> B{"i is less than length?"}
 B -->|No| E["Prefix is the whole input<br/>Return the state result"]
 B -->|Yes| C["Read unit at i<br/>Update the prefix state"]
 C --> D["Advance i by one<br/>State now includes that unit"]
 D --> B
```

</details>

[Editable source](diagrams/string-linear-scan.mmd).

## Derivation and proof

A copied-array baseline scans toCharArray(). Direct access removes that unnecessary O(n) array for read-only counting. Write the invariant before the loop. count is the number of target units before i. Initially i=0 and count=0. Reading one unit adds either 0 or 1, so the assertion becomes true for the next prefix. The guard i<n prevents an invalid read. Variant n-i decreases each iteration. At i=n the result covers all n units.

The [compiled implementation](../05-strings/src/main/java/atlas/strings/StringTraversal.java) uses that exact loop in countCodeUnit. lowerAscii replaces the invariant with an output-prefix equality. lastWordLengthAscii replaces it with two word-state assertions. The same syntax is not a substitute for proving the chosen state.

## Step-by-step example

Count a in `abaca`. Before index 0 the count is 0. Read a and keep 1. Read b and keep 1. Read a and keep 2. Read c and keep 2. Read a and keep 3. Index 5 equals the length, so no further read occurs. Every input position contributes once, including the final a.

## Cost and failure conditions

For an exact count, every position may affect the answer. Worst-case time is O(n) and the accumulator needs O(1) auxiliary space. A transformation has O(n) output storage and our char-array implementation also has O(n) auxiliary storage. Repeated immutable concatenation can repeatedly copy the built prefix; use the explicit destination instead of assuming all loop bodies are constant-time.

A forward scan does not handle every problem optimally. Finding only the last word on known-valid input can use a reverse scan and stop earlier. Checking a relationship between far-apart positions needs different state or motion. Character classification must match the alphabet rather than applying an ASCII predicate to arbitrary language text.

## Practice and common mistakes

[709 and 58](../problem-sets/string-traversal-and-processing.md) use the same scan with different state. Avoid an inclusive length bound, throwing away the previous nonempty word length, allocating a copy without counting it or naming a code-unit loop a grapheme loop. Revision check: define the prefix, preserve its meaning, prove progress, then state time and storage.


## Template implementation

```java
    public static int countCodeUnit(String text, char target) {
        Objects.requireNonNull(text, "text");
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) count++;
        }
        return count;
    }
```

This exact tested method belongs to [StringTraversal](../05-strings/src/main/java/atlas/strings/StringTraversal.java). Keep its class and Objects import. This is a method excerpt, not a standalone class.
