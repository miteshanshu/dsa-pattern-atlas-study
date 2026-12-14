# Product Except Self

For [1,2,3,4], the answer at index two is 1 times 2 times 4, which is eight. I exclude one position, not every copy of its value. Computing this separately for each index repeats most of the same work. Everything before the index can be summarized once, and everything after it can be summarized once.

![Diagram: 18 product except self](../diagrams/18-product-except-self.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 1, 2, 3, 4"] --> B["Exclusive prefixes:<br/>1, 1, 2, 6"]
 B --> C["Exclusive suffixes:<br/>24, 12, 4, 1"]
 C --> D["Multiply matching positions:<br/>24, 12, 8, 6"]
 D --> E["At index 2:<br/>left 1 times 2<br/>right 4<br/>answer 8, excludes 3"]
```

</details>

[Editable source](../diagrams/18-product-except-self.mmd).

## Before starting

Read [array fundamentals](../../01-programming-fundamentals/notes/08-arrays-and-basic-collections.md), [nested loops](../../01-programming-fundamentals/notes/09-nested-loops.md), [prefix sums](../../patterns/prefix-sum.md) and [checked arithmetic](../../patterns/checked-arithmetic.md). This source row maps Prefix Product + Suffix Product. The [dedicated pattern](../../patterns/exclusive-product-sweeps.md) derives both halves and the output-reused template. Prefix sums add; this row multiplies. Neither sorting nor a moving value window is needed.

## Contract and the empty product

[ExcludingProducts](../src/main/java/atlas/arrays/ExcludingProducts.java) returns a fresh array and never changes input. Output i is the product of every input position other than i, preserving positions and multiplicity. Equal values are separate factors. Null input throws NullPointerException. An empty input returns an empty output. A singleton returns [1], even for [0], because the product of no factors is one. Those short-array rules extend the official practice domain.

The general exact methods return BigInteger values for every int input. They do not silently wrap at long limits. The fixed-width checkedInt method instead requires every computed proper prefix, proper suffix and final answer to fit int. It throws ArithmeticException otherwise. Official 238 supplies the needed stronger prefix/suffix promise. Merely promising that final outputs fit is not the same contract.

## Start with the repeated work

Fix i, start product at one, then multiply each value whose index differs from i. This considers exactly the required factors. Repeat for every i. The retained quadratic method performs n(n-1) multiplications and returns n results. It uses one running numeric accumulator beyond the output, but the accumulator is not a constant-size object for arbitrary exact integers. With bounded machine arithmetic, this is quadratic time and constant auxiliary words.

For [2,2,3], the two positions containing two each produce six. Filtering out every value equal to the current value would incorrectly produce three. Index exclusion is the reason for comparing positions in the baseline.

## Store the two sides explicitly

Define `before[i]` as the product at indices strictly less than i and `after[i]` as the product at indices strictly greater than i. Set `before[0]=1` and `after[n-1]=1`. The recurrences are `before[i]=before[i-1]*values[i-1]` and `after[i]=after[i+1]*values[i+1]`. These are exclusive summaries. Their ranges are disjoint and together contain every required factor once, so `answer[i]=before[i]*after[i]`.

Induction proves the forward recurrence: the previous exclusive prefix contains positions below i-1, then multiplying values [i-1] adds exactly the missing last position. The reverse recurrence has the same argument from the other end. Boundary identities make special zero or endpoint branches unnecessary. withBuffers retains this direct version for comparison. It uses linear arithmetic operations and two additional arrays of references plus numeric payloads.

## Reuse the output, not the input

The optimized version stores before directly in the output. Sweep backward with suffix=1. Before processing i, suffix contains exactly values at positions greater than i. The output still contains the original exclusive prefix at i, since the reverse loop has only changed larger positions. Multiply output [i] by suffix, then include values [i] in suffix for the next iteration. Thus i becomes final without losing any prefix needed by a smaller index.

The order matters. Including values [i] before combining would put the excluded value back into its own answer. Both loops move by one valid index, so they terminate. There is no array sort or input write. The update after i=0 is skipped because no later answer needs the total product.

| Reverse index | Prefix already stored | Suffix before | Final answer | Suffix for next index |
|---|---|---|---|---|
| 3 | 6 | 1 | 6 | 4 |
| 2 | 2 | 4 | 8 | 12 |
| 1 | 1 | 12 | 12 | 24 |
| 0 | 1 | 24 | 24 | not needed |

The resulting array is [24,12,8,6]. The pattern page shows this same sequence as an editable figure.

## Zeros, signs and numeric boundaries

With no zero, each answer has the usual product sign. With one zero, only that zero's own position can have a nonzero answer. With at least two zeros, every answer includes a zero. The prefix/suffix rule handles these cases without division or zero-count branches.

Arithmetic can still be a separate failure. In [Integer.MAX_VALUE,Integer.MAX_VALUE,0,0], every final answer is zero, yet the checked prefix product over the first two elements overflows int. checkedInt deliberately throws because its intermediate contract fails. exact returns all zeros correctly. Similarly [50000,0,50000] has a too-large answer at the zero position, despite its zero-containing prefixes fitting. Both intermediate and output checks matter.

Even long cannot hold arbitrary products of full-range ints. exact uses BigInteger.multiply, so the arithmetic value stays exact. It does not promise constant-time arithmetic or constant bytes of workspace. The immutable values may share harmless references, but returned arrays are fresh. Caller mutation during a call is outside the stable-input contract.

## Complete compiled implementation

This is the retained class, including the explicit baseline, buffered derivation, output-reused exact method, checked fixed-width variant and related matrix helper. The matrix contract is taught separately in practice 2906.

```java
package atlas.arrays;

import java.math.BigInteger;
import java.util.Objects;

/** Position exclusion without division. Exact methods accept every int value. */
public final class ExcludingProducts {
  private ExcludingProducts() {}

  /** Independent quadratic baseline. Empty product is one. Returns a fresh array. */
  public static BigInteger[] quadratic(int[] values) {
    Objects.requireNonNull(values, "values");
    BigInteger[] result = new BigInteger[values.length];
    for (int i = 0; i < values.length; i++) {
      BigInteger product = BigInteger.ONE;
      for (int j = 0; j < values.length; j++) {
        if (i != j) product = product.multiply(BigInteger.valueOf(values[j]));
      }
      result[i] = product;
    }
    return result;
  }

  /** Explicit exclusive prefix and suffix buffers; O(n) arithmetic operations. */
  public static BigInteger[] withBuffers(int[] values) {
    Objects.requireNonNull(values, "values");
    int n = values.length;
    BigInteger[] result = new BigInteger[n];
    if (n == 0) return result;
    BigInteger[] before = new BigInteger[n];
    BigInteger[] after = new BigInteger[n];
    before[0] = BigInteger.ONE;
    for (int i = 1; i < n; i++)
      before[i] = before[i - 1].multiply(BigInteger.valueOf(values[i - 1]));
    after[n - 1] = BigInteger.ONE;
    for (int i = n - 2; i >= 0; i--)
      after[i] = after[i + 1].multiply(BigInteger.valueOf(values[i + 1]));
    for (int i = 0; i < n; i++) result[i] = before[i].multiply(after[i]);
    return result;
  }

  /** Reuses output for exclusive prefixes. BigInteger payload costs are not constant. */
  public static BigInteger[] exact(int[] values) {
    Objects.requireNonNull(values, "values");
    int n = values.length;
    BigInteger[] result = new BigInteger[n];
    if (n == 0) return result;
    result[0] = BigInteger.ONE;
    for (int i = 1; i < n; i++)
      result[i] = result[i - 1].multiply(BigInteger.valueOf(values[i - 1]));
    BigInteger suffix = BigInteger.ONE;
    for (int i = n - 1; i >= 0; i--) {
      result[i] = result[i].multiply(suffix);
      // The update comes after using the exclusive suffix; no unused total product.
      if (i > 0) suffix = suffix.multiply(BigInteger.valueOf(values[i]));
    }
    return result;
  }

  /**
   * Fixed-width variant. Requires every computed proper prefix, proper suffix and output to fit
   * int. Otherwise throws ArithmeticException, even if final outputs alone might fit. Official 238
   * supplies the stronger prefix/suffix promise. O(n) time, O(1) auxiliary words excluding fresh
   * output. Input is unchanged.
   */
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

  /** Rectangular positive matrix; empty matrix is a labeled library extension. */
  public static int[][] matrixModulo12345(int[][] grid) {
    Objects.requireNonNull(grid, "grid");
    int rows = grid.length;
    if (rows == 0) return new int[0][];
    Objects.requireNonNull(grid[0], "row");
    int columns = grid[0].length;
    for (int[] row : grid) {
      Objects.requireNonNull(row, "row");
      if (row.length != columns) throw new IllegalArgumentException("matrix must be rectangular");
      for (int value : row)
        if (value <= 0) throw new IllegalArgumentException("entries must be positive");
    }
    int[][] result = new int[rows][columns];
    long prefix = 1;
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < columns; c++) {
        result[r][c] = (int) prefix;
        prefix = prefix * (grid[r][c] % 12345) % 12345;
      }
    }
    long suffix = 1;
    for (int r = rows - 1; r >= 0; r--) {
      for (int c = columns - 1; c >= 0; c--) {
        result[r][c] = (int) (result[r][c] * suffix % 12345);
        suffix = suffix * (grid[r][c] % 12345) % 12345;
      }
    }
    return result;
  }
}
```

## Costs and when to choose another method

For bounded-width products that fit, checkedInt uses O(n) time and O(1) auxiliary words, excluding its O(n) output. It performs n-1 prefix multiplications, n output combinations and n-1 suffix updates for nonempty input. Initialization/allocation is linear. Even all-zero input is traversed; this implementation has no early all-zero shortcut. Empty input takes constant time. withBuffers uses O(n) extra references as well as output.

For exact arithmetic, let B bound the bit length of every intermediate and let M(B) bound one multiplication at that size. The linear-sweep methods use `O(n*M(B))` time as a safe arithmetic-cost bound, rather than claiming O(n) machine time. The baseline uses `O(n^2*M(B))`. Output payloads can require `O(n*B)` bits. The reused exact method needs only a constant number of live numeric handles beyond output, but their payload and multiplication workspace grow with B. Buffered numeric payload can add `O(n*B)` bits. Zeros may reduce actual values, but do not justify silently replacing the worst-case bound.

Total product divided by the current value works only when division is permitted and the numeric/zero contract is handled. One zero needs its nonzero-factor product; two zeros yield all zeros. A total product can overflow even if answers fit. Official 238 forbids division. Under a composite modulus, factors may have no inverse, so modular division is not a substitute. For dynamic range products after updates, a static prefix sweep must be rebuilt; another data structure is a different problem. This row does not complete later source rows.

## Practice, tests and revision

Read free Medium [238](../../problem-sets/product-except-self.md), then free Medium [2906](../../problem-sets/construct-product-matrix.md). The first fixes the no-division and output-space rules. The second transfers the same exclusive summaries to row-major matrix order under a composite modulus. Read increasing hints before the separate original solutions. No unrelated difficulty filler or online acceptance claim is added.

Run `mvn -pl 04-arrays -am test` and `java -cp 04-arrays/target/classes atlas.arrays.ExcludingProductDemo`. [Tests](../src/test/java/atlas/arrays/ExcludingProductsTest.java) compare independent reverse-order quadratic BigInteger oracles, every array over {-2,-1,0,1,2} through length six, seeded full-int arrays, matrix modulo oracles, official maximum sizes, overflow contracts and input/output ownership.

For revision, explain both exclusive invariants before writing loops. Why is the empty product one? Multiplication identity makes an empty side leave the other side unchanged. Why can I overwrite a prefix? The reverse pass never needs that prefix again after combining its suffix. Does O(1) auxiliary space include output? No, the returned array still exists. Does the same claim apply in bytes to BigInteger? No. Can I reorder input? No, answers belong to original positions. Can I divide modulo 12345? Not in general, because some factors are noninvertible. Does checking final values alone establish checkedInt's contract? No, its computed prefix and suffix values must fit too.

[Pattern](../../patterns/exclusive-product-sweeps.md) | [Arrays](../README.md) | [Root](../../README.md)
