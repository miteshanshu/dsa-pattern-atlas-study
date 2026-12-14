# Structured Run-Length Encoding

[String chapter](../05-strings/README.md) | [Repository root](../README.md)

## A run is a value and a positive count

Run-length encoding replaces consecutive equal values with a record of the repeated value and its count. It preserves adjacency. `aabaa` becomes `(a,2),(b,1),(a,2)`. A frequency table `(a,4),(b,1)` cannot reconstruct order and is a different representation.

The [judge format](../05-strings/notes/16-string-compression.md) joins literal symbols and optional decimal counts in one character prefix. That format satisfies a transformation problem. It does not automatically define a reversible wire format for arbitrary symbols. Here I keep the fields separate as Java records.

![Diagram: Structured Run-Length Encoding](../05-strings/diagrams/structured-run-length.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Input a12] --> B[Three singleton runs]
 B --> C[Structured fields a:1 then 1:1 then 2:1]
 C --> D[Expansion recovers a12]
 D --> E[Twelve a units use one distinct record a:12]
 E --> F[Separate fields preserve the difference]
```

</details>

[Editable source](../05-strings/diagrams/structured-run-length.mmd).

## Template implementation

```java
    public static List<Run> runs(char[] values) {
        Objects.requireNonNull(values, "values");
        List<Run> result = new ArrayList<>();
        int read = 0;
        while (read < values.length) {
            int end = read + 1;
            while (end < values.length && values[end] == values[read]) end++;
            result.add(new Run(values[read], end - read));
            read = end;
        }
        return List.copyOf(result);
    }
```

The [compiled library](../05-strings/src/main/java/atlas/strings/RunLengthCompression.java) declares `Run(char value,int count)` and rejects nonpositive counts. `runs` returns an immutable list of those immutable records and never retains the caller's mutable array. Empty input produces an empty list. Null array input throws NullPointerException.

## The ambiguity has a concrete counterexample

Input `a12` has three singleton runs and the judge output `a12`. Twelve a's form one run and also produce `a12`. An encoder mapping two distinct inputs to one output cannot have a unique inverse. Adding a parser alone cannot fix that. Structured pairs distinguish `[(a,1),(1,1),(2,1)]` from `[(a,12)]`.

Other formats can escape literal digits, include delimiters with escaping, use fixed-width metadata, or store binary lengths. Each requires its own exact grammar and space analysis. This lesson implements the structured form, not all those serialization formats.

## Reconstruction and validation

`expand` first validates every record and sums all counts with Math.addExact. Only after that pass does it allocate the result and fill each span. A null list or null record throws NullPointerException. A total above Integer.MAX_VALUE throws ArithmeticException before allocation. A valid int length still may exceed available memory, so validation is not a promise that every representable request fits in the heap.

Adjacent equal records are accepted. `[(a,1),(a,2)]` expands to `aaa`, even though a fresh call to runs would combine them into one canonical `(a,3)` record. Round-trip equality holds for values: expand(runs(input)) equals input. It need not hold for every arbitrary record segmentation supplied to expand.

## Costs and units

For n input units and g groups, runs takes O(n+1) time and O(g+1) output storage. List.copyOf can briefly coexist with the mutable builder list; both remain O(g+1). If expanded length is L, expand takes O(g+L+1) time and O(L+1) result space. Its loop bookkeeping is constant-size, but calling the whole operation constant-space would hide the returned array.

Every value here is a UTF-16 code unit. Consecutive emoji are not necessarily consecutive equal units. If the required symbol is a code point or grapheme, choose that unit first, then redesign traversal and storage. The structured idea survives, but a char-based implementation does not silently become Unicode-character-aware.

## Recognition, limits and revision

Structured RLE fits long consecutive runs and explicit reconstruction. It can use more memory than the original for alternating data because every singleton needs a record. No space-saving claim is made for every input. It is not Huffman coding, dictionary compression, a frequency map or an optimal-deletion algorithm. The [contract comparison](../comparisons/run-compression-output-contracts.md) shows how the output requirement selects the representation. The [practice guide](../problem-sets/string-compression-practice.md) returns to the narrower official contracts.

Before using an RLE answer, ask what counts as a symbol, how literals are separated from metadata, whether singleton runs include a count and whether reconstruction is required. Those answers define the codec, not the name alone.
