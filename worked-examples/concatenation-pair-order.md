# Concatenation pair order

[Main guide](../05-strings/notes/21-lexicographical-problems.md) | [Tool comparison](../comparisons/lexicographical-comparison-sorting-greedy.md)

## Compare the two local outcomes

For a=3 and b=30, ab is 330 and ba is 303. The pair should be 3,30. For a=12 and b=121, ab is 12121 and ba is 12112, so 12 should lead. Neither descending numeric order nor descending ordinary string order captures both choices.

![Diagram: concatenation pair order](../05-strings/diagrams/concatenation-pair-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Tokens 3 30 34 5 9"] --> B["Compare 3 and 30
330 is larger than 303"]
 B --> C["Compare 34 and 3
343 is larger than 334"]
 C --> D["Compare 5 and 34
534 is larger than 345"]
 D --> E["Compare 9 and 5
95 is larger than 59"]
 E --> F["Order 9 5 34 3 30"]
 F --> G["Join: 9534330"]
```

</details>

These are decisive pair comparisons, not a claim about the exact sequence of comparisons inside Java's sorting implementation. Stable object sorting may choose a different internal comparison schedule and reach the same result.

## An exchange proves the final arrangement

Consider a complete arrangement P + b + a + S where ab is greater than ba. Replacing only b+a with a+b keeps the prefix P and suffix S unchanged. The pair strings have equal total length, so the first changed position lies within the pair. The swap improves the whole concatenation. Therefore an optimal arrangement cannot require a strictly inverted adjacent pair.

That exchange needs a valid ordering. A comparator invented from local examples could be cyclic, causing both sorting failures and a broken proof. For nonempty digit strings a and b, write A and B for their mathematical numeric values and p and q for their digit lengths. Comparing ab and ba is comparing A times 10^q plus B with B times 10^p plus A. Rearrangement gives A times (10^q-1) against B times (10^p-1). Since the denominators are positive, this is equivalent to comparing the rational keys A/(10^p-1) and B/(10^q-1).

Rational-key order is transitive, antisymmetric in sign and consistent across ties. This proves the pair comparator meets the sorting contract for these digit strings. The rational values are a proof device only. The Java code never computes these fractions or powers, so it introduces neither floating-point rounding nor integer overflow.

Any arrangement can be transformed into sorted order by adjacent swaps. Every out-of-order swap improves the result, and tied swaps leave it unchanged. Thus the sorted arrangement is at least as large as every alternative. This completes the exchange argument.

## Ties are real, not errors

12 and 1212 are different strings but both pair orders produce 121212. The comparator must return zero for that pair. Stability preserves their input order, but the final digits do not depend on that choice. This ordering is not consistent with String.equals. That is acceptable for sorting here; using the same comparator in a TreeSet would collapse different tokens into one equivalence class and lose data.

## Zeros and output size

All decimal tokens are canonical nonnegative int strings. If any nonzero token exists, it sorts before zero because x0 is greater than 0x. Therefore a first token equal to zero means every token is zero, and returning a single zero is safe. Canonical tokens matter: this library does not accept arbitrary digit strings with leading zeros.

The output can contain far more digits than long stores. Parsing it is unnecessary and wrong for the problem. Return a String. Tests compare small inputs against every permutation, include repeated tokens and equal-pair ties, and confirm the original int array stays unchanged.

## Template implementation

```java
    public static String largestConcatenation(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers");
        String[] parts = new String[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < 0) throw new IllegalArgumentException("negative number");
            parts[i] = Integer.toString(numbers[i]);
        }
        if (parts.length == 0) return "";
        // Compare the result of the pair, not each number or each string alone.
        Arrays.sort(parts, (a, b) -> (b + a).compareTo(a + b));
        if (parts[0].equals("0")) return "0";
        return String.join("", parts);
    }
```

This is the same tested nonmutating method used by the main guide. Imports and the containing class are in the linked library source.
