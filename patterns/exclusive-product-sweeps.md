# Exclusive product sweeps

When every output excludes exactly its own position, I split the needed factors into the part before it and the part after it. Adjacent outputs reuse nearly the same factors. Prefix Product summarizes the left side; Suffix Product summarizes the right side. Their exclusive boundaries are the whole point of this pattern.

## Recognition, preconditions and proof

Use this for static all-other-position products, independent contribution aggregation and matrix versions with a defined traversal order. Multiplication must be associative for the chosen arithmetic. One is the empty-product identity. Exact integer and modular multiplication both fit. Division, sorted order, positive values and monotonicity are not required for the array pattern itself. Numeric representation still needs its own contract.

For i, left covers [0,i), right covers (i,n). These disjoint ranges partition all positions except i. Multiply their summaries to obtain the answer. Build exclusive prefixes forward. During the backward pass, suffix covers only indices greater than i. Combine before adding the current factor. The proof uses partitioned positions, not cancellation or inverses, so zero factors work naturally.

![Diagram: exclusive product sweeps](diagrams/exclusive-product-sweeps.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start reverse pass:<br/>output = 1, 1, 2, 6<br/>suffix = 1"] --> B["i = 3: output 6 times 1 = 6<br/>then suffix = 4"]
 B --> C["i = 2: output 2 times 4 = 8<br/>then suffix = 12"]
 C --> D["i = 1: output 1 times 12 = 12<br/>then suffix = 24"]
 D --> E["i = 0: output 1 times 24 = 24<br/>no further suffix needed"]
 E --> F["Combine before including<br/>the current input value"]
```

</details>

[Editable source](diagrams/exclusive-product-sweeps.mmd).

## Retained template and worked example

The complete runnable template is [ExcludingProducts](../04-arrays/src/main/java/atlas/arrays/ExcludingProducts.java), embedded and explained in the [source note](../04-arrays/notes/18-product-except-self.md). quadratic exposes repeated work; withBuffers keeps both side summaries; exact reuses output with BigInteger; checkedInt is the fixed-width variant with explicit intermediate-fit requirements. These are different numeric contracts, not hidden fallback modes.

For [1,2,3,4], output first becomes [1,1,2,6]. The reverse sweep combines suffixes 1,4,12,24 at positions 3,2,1,0. Output becomes [24,12,8,6]. At i=2, prefix 2 and suffix 4 exclude value 3. If suffix includes 3 too early, the result becomes 24 instead of 8.

This exact method belongs inside ExcludingProducts and needs java.util.Objects. Its intermediate-fit contract is the same as the source note, not a general all-int promise.

## Template implementation

```java
  public static int[] checkedInt(int[] values) {
    Objects.requireNonNull(values, "values");
    int n = values.length;
    int[] result = new int[n];
    if (n == 0) return result;
    result[0] = 1;
    for (int i = 1; i < n; i++) result[i] = Math.multiplyExact(result[i - 1], values[i - 1]);
    int suffix = 1;
    for (int i = n - 1; i >= 0; i--) {
      result[i] = Math.multiplyExact(result[i], suffix);
      if (i > 0) suffix = Math.multiplyExact(suffix, values[i]);
    }
    return result;
  }
```

## Costs, variants and failure cases

With constant-width products, baseline takes quadratic time, buffered sweeps linear time and linear auxiliary words, and output-reused sweeps linear time and constant auxiliary words excluding linear output. Exact BigInteger sweeps use linear arithmetic operations, not necessarily linear machine time or constant workspace bytes. The source note bounds numeric payload and multiplication costs explicitly.

Matrix traversal can use nested forward/reverse loops instead of allocating flattened storage. Modular multiplication reduces every step; modulo does not license division. Prefix ratios can answer some static range questions when inverses exist, but factors sharing a divisor with the modulus break that idea. Product-of-last-k streams and updateable products add different lifetime/data-structure requirements. A sliding window is not a shortcut for computing every all-other-position product.

Do not initialize an empty prefix to zero, multiply into a zero-initialized output before assigning its prefix, include the current element too early, remove all equal values, mutate the input, hide output space or call BigInteger multiplication constant time. An int-only promise about final results need not bound all intermediates. Use the exact variant when its wider contract is required.

Try [238](../problem-sets/product-except-self.md) and [2906](../problem-sets/construct-product-matrix.md). Related [prefix sums](prefix-sum.md) reuse additive summaries, [modular multiplication](modular-multiplication.md) explains bounded residues, and [checked arithmetic](checked-arithmetic.md) distinguishes detection from exact wider representation. Later source occurrences remain separately unfinished.

[Source note](../04-arrays/notes/18-product-except-self.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
