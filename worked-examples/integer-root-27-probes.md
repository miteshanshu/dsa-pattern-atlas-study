# Four root probes for 27

[Searching note](../06-searching-algorithms/notes/14-square-root-of-number.md) | [Repository](../README.md)

![Diagram: Four actual probes for 27](diagrams/integer-root-27-probes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["[1,14] probe 7\n27 / 7 = 3, reject 7 and above"]
 B["[1,6] probe 3\n27 / 3 = 9, save 3"]
 C["[4,6] probe 5\n27 / 5 = 5, save 5"]
 D["[6,6] probe 6\n27 / 6 = 4, reject 6; return 5"]
 A --> B
 B --> C
 C --> D
```

</details>

The decimal root is not needed. I want the last integer whose square fits. The [compiled demo](../06-searching-algorithms/src/main/java/atlas/searching/IntegerSquareRootDemo.java) calls trace(27), and its immutable records give these exact rows. The implementation does not infer trace positions afterward.

| Active range | Probe and quotient | Decision and saved answer | Next range |
| --- | --- | --- | --- |
| [1, 14] |7, quotient 3|Fail, keep 0|[1, 6]|
| [1, 6] |3, quotient 9|Pass, save 3|[4, 6]|
| [4, 6] |5, quotient 5|Pass, save 5|[6, 6]|
| [6, 6] |6, quotient 4|Fail, keep 5|Empty [6, 5]|


Each quotient uses integer division. Passing at 5 keeps 5 while looking for a larger result. Failing at 6 proves every larger candidate fails. The final mathematical certificate is 25<=27<36. Floor 5, ceiling 6 and false for exact-square membership are consistent answers to different questions.

## Small inputs before the general loop

Zero returns 0. One returns 1. Neither forms a divisor. For 2 the range [1, 2] probes 1 then 2, returning 1. For 4 the range [1, 3] probes 2, saves it, then rejects 3. The algorithm does not need to hit an exact-square branch to return 2.

For 10, the floor is 3 and 10/3 is 3. The remainder 1 prevents a false perfect-square result. This is the small counterexample to treating quotient equality as mathematical multiplication equality.

## The largest signed-long input

Long.MAX_VALUE is 9223372036854775807. The floor root is 3037000499. Its square is 9223372030926249001. The next square is 9223372037000250000, which exceeds the signed-long maximum. The second square is a mathematical value, not a valid Java long multiplication result. The implementation compares division instead. The tests establish the certificate with independent BigInteger arithmetic.

The initial upper endpoint is 4611686018427387904. It is large, but legal, and every failed probe reduces it. There are at most 63 probes. The baseline's 3037000499 increments would be a very different cost. Do not run the baseline on this input just to make a side-by-side demo.

## A floating result can lose the boundary

Take k = 2147483647 and n=`k*k-1`, computed exactly as long. The integer answer is k-1. At that magnitude, converting n to double can round away the difference of 1. Math.sqrt then works correctly on a rounded double input, not the original mathematical integer. The JUnit boundary tests use exact oracles rather than the same floating shortcut.

## How this trace is checked

The tests recompute every recorded midpoint and quotient, verify each feasibility result with BigInteger products, apply the recorded branch, check strict interval shrinkage and compare the returned boundary with the oracle. They also check that the exposed trace list cannot be mutated. Correct final output alone would not catch a fabricated intermediate trace.

[Pattern proof](../patterns/searching-integer-root-boundary.md) | [Comparison](../comparisons/integer-root-floor-vs-square.md) | Source ledger
