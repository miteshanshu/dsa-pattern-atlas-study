# Basic Mathematics

## What this topic covers

The source sequence starts with decimal digits, then moves to primes, divisors, modular arithmetic, powers, bases and counting. The goal is to recognise which structure a problem exposes, not to select a formula from its title. A digit property, a repeated factor query and a large-exponent remainder need different state and preconditions.

## Why it matters in DSA

These tools appear inside array filters, hash calculations, cycle lengths, number-theory queries and combinatorial counts. Small numeric constraints are useful for exact test oracles, but the implementation must still state zero, sign and overflow policies.

## Prerequisites

Use [programming fundamentals](../01-programming-fundamentals/README.md) for Java integer operations and [complexity](../02-time-and-space-complexity/README.md) for input-size models, preprocessing and output accounting. Integer division truncates toward zero; a negative remainder is not automatically a normalised modular residue.

## Fundamental concepts and terminology

A decimal digit is a position value from zero through nine. A magnitude excludes a minus sign. A numeric value does not preserve leading zeroes from an original text. A palindrome is a symmetry property. An Armstrong number uses the digit count as its exponent. A divisor divides a value exactly. A prime factor is a prime in its multiplicative decomposition; copies matter. GCD is greatest shared divisibility, while LCM is the least shared positive multiple under the stated zero convention. SPF stores the smallest prime divisor across a prepared range. A residue represents a class instead of the whole integer. A factorial counts full distinct-item arrangements. A falling product counts ordered partial selections. A binomial coefficient counts unordered subsets. Counting and returning actual arrangements are different output contracts.

## Complete source-ordered subtopic index

This topic is being completed in original order. Linked notes are authored teaching material; actual reviewed status is recorded in the source matrix. An unlinked planned path is not a completion claim.

1. [Digit Manipulation](notes/01-digit-manipulation.md)

2. [Count Digits](notes/02-count-digits.md)

3. [Palindrome Numbers](notes/03-palindrome-numbers.md)

4. [Armstrong Numbers](notes/04-armstrong-numbers.md)

5. [Prime Numbers](notes/05-prime-numbers.md)

6. [Factors & Divisors](notes/06-factors-and-divisors.md)

7. [GCD](notes/07-gcd.md)

8. [LCM](notes/08-lcm.md)

9. [Prime Factorisation](notes/09-prime-factorisation.md)

10. [Sieve of Eratosthenes](notes/10-sieve-of-eratosthenes.md)

11. [Modular Arithmetic](notes/11-modular-arithmetic.md)

12. [Fast Exponentiation](notes/12-fast-exponentiation.md)

13. [Number Systems](notes/13-number-systems.md)

14. [Basic Combinatorics](notes/14-basic-combinatorics.md)

## Algorithms and approach selection

For decimal inspection, repeated division gives a simple exact loop. For reversal, select an overflow policy before appending digits. For a palindrome decision, half reversal can avoid a full result; string pointers are clearer when the input is already text. For an Armstrong test, precompute ten digit powers under one shared exponent. Use divisor pairs for a full list, count or sum, with output-specific exclusions. Use Euclid to preserve common divisibility while shrinking a pair, and its GCD result to derive LCM safely. Trial factorisation suits on-demand work; SPF pays setup/storage for repeated bounded queries. Use a sieve for dense repeated prime queries and residue arithmetic when only a class is required. Use binary squaring for large powers while keeping its numeric contract explicit. For representation changes, settle signed value versus fixed-width bits, then choose radix division or positional parsing. For counting, settle order, replacement and distinctness before choosing a factorial, falling product or binomial coefficient. Use exact arithmetic and shared Pascal work when returning the whole triangle.

## Detailed pattern guides

- [Digit extraction](../patterns/digit-extraction.md), [checked digit reversal](../patterns/digit-reversal.md) and [repeated division](../patterns/repeated-division.md).
- [Repaired logarithmic estimate](../patterns/logarithmic-digit-count.md) and [iterative counting](../patterns/iterative-digit-counting.md).
- [Numeric half reversal](../patterns/reverse-number-palindrome.md) and [two pointers on digit strings](../patterns/digit-string-two-pointers.md).
- [Digit-power calculation](../patterns/digit-power-calculation.md).

- [Trial division](../patterns/trial-division.md) and [square-root optimisation](../patterns/square-root-optimisation.md).
- [Divisor pair enumeration](../patterns/divisor-pair-enumeration.md) and [square-root aggregate loops](../patterns/square-root-loop.md).
- [Iterative Euclid](../patterns/euclidean-algorithm.md) and [recursive Euclid](../patterns/recursive-euclid.md).
- [GCD-based LCM](../patterns/gcd-based-lcm.md) and [smallest prime factors](../patterns/smallest-prime-factor.md).

- [Prime precomputation](../patterns/prime-precomputation.md) and [sieve elimination](../patterns/sieve-pattern.md).
- [Modular addition](../patterns/modular-addition.md), [modular multiplication](../patterns/modular-multiplication.md) and [canonical residue normalisation](../patterns/canonical-residue-normalisation.md).

- [Binary exponentiation](../patterns/binary-exponentiation.md) and [one-half divide-and-conquer powers](../patterns/divide-and-conquer-analysis.md#powers-solve-one-half-and-reuse-it).

- [Base conversion](../patterns/base-conversion.md) and [retained radix remainders](../patterns/repeated-division.md#radix-output-retains-the-consumed-positions).

- [Factorial counting](../patterns/factorial-counting.md), [ordered-selection counts versus enumeration](../patterns/permutation-enumeration.md#counting-ordered-selections-is-a-different-output-contract) and [combination counting](../patterns/combination-counting.md).

## Compare related approaches

[Trial division versus SPF](../comparisons/trial-division-vs-smallest-prime-factor.md) separates setup, per-query work, table storage and factor output. [Iterative versus recursive Euclid](../comparisons/iterative-vs-recursive-euclid.md) compares identical mathematics with different retained execution state.

[Digit iteration, formulas and strings](../comparisons/digit-iteration-vs-formulas-and-strings.md) compares input representation, required output, numeric assumptions and memory. The fastest-looking expression is not a substitute for an exact contract.

[Trial primality versus a sieve](../comparisons/trial-primality-vs-prime-sieve.md) compares isolated requests with dense bounded setup. [Raw remainder versus canonical residue](../comparisons/raw-remainder-vs-canonical-residue.md) separates language behaviour, output convention and overflow safety.

[Iterative versus recursive powers](../comparisons/iterative-vs-recursive-binary-power.md) compares bit state with helper frames and explains why duplicated half-calls lose the improvement.

[Signed radix versus fixed-width hexadecimal](../comparisons/signed-radix-vs-fixed-width-hex.md) separates a mathematical value from an explicitly sized bit pattern.

[Permutations versus combinations](../comparisons/permutations-vs-combinations.md) separates ordered roles, unordered groups, scalar counts and explicit output.

## Runnable implementations

[DigitPatterns.java](src/main/java/atlas/math/DigitPatterns.java) implements the current digit algorithms. [DigitPractice.java](src/main/java/atlas/math/DigitPractice.java) provides problem-shaped methods. [DigitPatternsDemo.java](src/main/java/atlas/math/DigitPatternsDemo.java) prints the worked results below. [NumberTheoryPatterns.java](src/main/java/atlas/math/NumberTheoryPatterns.java) implements primes, divisors, GCD, LCM and trial factorisation. [SmallestPrimeFactors.java](src/main/java/atlas/math/SmallestPrimeFactors.java) is the reusable table. [NumberTheoryBaselines.java](src/main/java/atlas/math/NumberTheoryBaselines.java) keeps runnable straight scans for small-input comparison. [NumberTheoryPractice.java](src/main/java/atlas/math/NumberTheoryPractice.java) contains problem-shaped methods, including both checked parity and GCD forms for the even-multiple problem.

```sh
mvn -pl 03-basic-mathematics -am test
java -cp 03-basic-mathematics/target/classes atlas.math.DigitPatternsDemo
```

```text
digits of minimum long = 19
corrected count = 18
least first = [0, 0, 2, 1]
reversed = -21
palindrome = true
armstrong = true
even digit entries = 2
```

The number-theory demo is [NumberTheoryPatternsDemo.java](src/main/java/atlas/math/NumberTheoryPatternsDemo.java):

```sh
java -cp 03-basic-mathematics/target/classes atlas.math.NumberTheoryPatternsDemo
```

```text
prime 97 = true
divisors 36 = [1, 2, 3, 4, 6, 9, 12, 18, 36]
gcd minimum int,0 = 2147483648
lcm -21,6 = 42
trial factors 84 = [2, 2, 3, 7]
table factors 84 = [2, 2, 3, 7]
prime bit counts 6..10 = 4
perfect 28 = true
common factors 12,6 = 4
even multiple 5 = 10
parity multiple 6 = 6
distinct factors trial = 3
distinct factors table = 3
```

[PrimeTable.java](src/main/java/atlas/math/PrimeTable.java) prepares inclusive prime flags and a cached count. [PrimeTableBaselines.java](src/main/java/atlas/math/PrimeTableBaselines.java) keeps repeated trial checks. [SievePractice.java](src/main/java/atlas/math/SievePractice.java) translates the exclusive judge limit. [ModularArithmetic.java](src/main/java/atlas/math/ModularArithmetic.java) and [ModularBaselines.java](src/main/java/atlas/math/ModularBaselines.java) compare bounded primitives with exact BigInteger results. [DivisibilityArrayPractice.java](src/main/java/atlas/math/DivisibilityArrayPractice.java) retains one decimal-prefix remainder. The runnable [SieveModularDemo.java](src/main/java/atlas/math/SieveModularDemo.java) prints the new worked examples.

## Sieve and modular demo

After `mvn -pl 03-basic-mathematics -am test`, run:

```sh
java -cp 03-basic-mathematics/target/classes atlas.math.SieveModularDemo
```

The checked output is:

```text
primes through 20 = [2, 3, 5, 7, 11, 13, 17, 19]
19 is prime = true
primes below 11 = 4
normalize -12 modulo 5 = 3
sum modulo 7 = 0
product modulo 1000000007 = 1
prefix divisibility = [0, 1, 1, 1]
```

The [PowerPatterns.java](src/main/java/atlas/math/PowerPatterns.java) methods implement iterative/recursive floating and modular powers under separate contracts. [PowerBaselines.java](src/main/java/atlas/math/PowerBaselines.java) keeps bounded linear comparisons. [PowerPractice.java](src/main/java/atlas/math/PowerPractice.java) counts independent digit choices. Run the [power demo](src/main/java/atlas/math/PowerPatternsDemo.java) after the topic tests:

```sh
java -cp 03-basic-mathematics/target/classes atlas.math.PowerPatternsDemo
```

```text
2 to -3 = 0.125
recursive 2 to 10 = 1024.0
3 to 13 modulo 17 = 12
recursive residue = 12
minimum exponent, base -1 = 1.0
modulus-one empty power = 0
good strings length 5 = 2000
good strings length 50 = 564908303
```

The [RadixConversion.java](src/main/java/atlas/math/RadixConversion.java) methods format, parse and convert bounded signed values. [RadixBaselines.java](src/main/java/atlas/math/RadixBaselines.java) keeps capped subtraction and exact place-weight comparisons. [RadixPractice.java](src/main/java/atlas/math/RadixPractice.java) separates signed base seven from manual 32-bit hexadecimal. Run the [radix demo](src/main/java/atlas/math/RadixConversionDemo.java) after compiling:

```sh
java -cp 03-basic-mathematics/target/classes atlas.math.RadixConversionDemo
```

```text
83 decimal in base 7 = 146
signed -26 in base 16 = -1a
parse -1A in base 16 = -26
binary 1010011 in base 7 = 146
minimum long signed hex = -8000000000000000
Base 7 official 100 = 202
int -1 unsigned hex = ffffffff
int zero unsigned hex = 0
```

## Combinatorics implementations and demo

[CombinatoricsCounts.java](src/main/java/atlas/math/CombinatoricsCounts.java) provides exact factorial, falling-product and multiplicative-binomial counts plus a checked-long factorial boundary. [CombinatoricsBaselines.java](src/main/java/atlas/math/CombinatoricsBaselines.java) contrasts factorial ratios, one-row Pascal addition and capped unused-choice search. [CombinatoricsPractice.java](src/main/java/atlas/math/CombinatoricsPractice.java) implements both approaches to the two practice problems. Run [CombinatoricsDemo.java](src/main/java/atlas/math/CombinatoricsDemo.java) after the topic tests:

```sh
java -cp 03-basic-mathematics/target/classes atlas.math.CombinatoricsDemo
```

```text
zero factorial = 1
five factorial = 120
ordered choices P(5, 2) = 20
unordered choices C(5, 2) = 10
C(100, 50) = 100891344545564193334812497256
Pascal rows = [[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]
3 by 7 paths = 28
```

The exact helpers state a bounded example budget. A constant number of BigInteger references is not constant-bit space. Pascal's complete triangle and one scalar grid-path count reward different reuse decisions.

## Diagrams

Every linked note embeds its own Mermaid source from [the topic diagram directory](diagrams/). Each dedicated guide has a different worked diagram. Practice diagrams show the problem decision rather than replacing the full dry run. The editable sources are retained.

## Practice by difficulty

### Easy

- [Find Numbers with Even Number of Digits](../problem-sets/find-numbers-with-even-number-of-digits.md): exact per-element counts and outer-loop aggregation.
- [Palindrome Number](../problem-sets/palindrome-number.md): arithmetic halves versus string pointers.
- [Armstrong Numbers](../problem-sets/armstrong-numbers.md): a shared digit-count exponent and exact power table.
- [Add Digits](../problem-sets/add-digits.md): earlier repeated-reduction practice reused explicitly.

- [Prime Number of Set Bits](../problem-sets/prime-number-of-set-bits-in-binary-representation.md): test a derived count, not the original integer.
- [Perfect Number](../problem-sets/perfect-number.md): proper-divisor pairs and a wide sum.
- [Number of Common Factors](../problem-sets/number-of-common-factors.md): GCD reduction followed by a pair count.
- [Smallest Even Multiple](../problem-sets/smallest-even-multiple.md): general LCM versus specialised parity, with checked result width.

- [Base 7](../problem-sets/base-7.md): signed radix output, zero and reversal.
- [Convert a Number to Hexadecimal](../problem-sets/convert-a-number-to-hexadecimal.md): exact 32-bit two's-complement output without a direct built-in formatter.

- [Pascal's Triangle](../problem-sets/pascals-triangle.md): individual binomial counts versus shared neighboring additions across the complete required output.

### Medium

- [Reverse Integer](../problem-sets/reverse-integer.md): int-only arithmetic and zero-on-overflow guards.

- [Distinct Prime Factors of Product of Array](../problem-sets/distinct-prime-factors-of-product-of-array.md): factor union without constructing the product, trial versus one shared table.

- [Count Primes](../problem-sets/count-primes.md): sieve sharing and an exclusive upper limit.
- [Find the Divisibility Array of a String](../problem-sets/find-the-divisibility-array-of-a-string.md): decimal multiplication/addition without constructing the prefix integer.

- [Pow(x, n)](../problem-sets/powx-n.md): widened signed exponents and approximate floating output.
- [Count Good Numbers](../problem-sets/count-good-numbers.md): independent choices and large modular powers.

- [Unique Paths](../problem-sets/unique-paths.md): a move-position subset bijection versus an independent additive-grid baseline, with exact result-width checks.

## Recommended learning order

Read digit manipulation, digit counting, palindrome checks and Armstrong testing in that order. For each, trace a positive example, zero, a negative input where accepted, and a boundary. Then compare two approaches under the same output contract. Then read primes, divisor pairs, GCD, LCM and prime factorisation in source order. Trace both iterative/recursive GCD and trial/SPF factorisation under the same output contract. Then compare isolated trial queries with a shared sieve, and trace canonical residues before a decimal-prefix update. Then compare iterative and recursive squaring, including their different retained state and numeric domains. Then compare signed radix values with fixed-width bits and trace pre-operation parse bounds. Finish with the order/replacement distinction, a multiplicative-binomial trace and both Pascal/path applications before moving to arrays.

## Common mistakes

Do not abs a minimum signed value, count only nonzero digits, use unchecked floating logarithms at decimal thresholds, ignore allocated strings, always cube Armstrong digits, or copy an outdated practice contract. Also avoid dropping square-root equality, double-counting a square pair, forgetting the leftover prime, calling recursive Java constant-stack, or treating SPF setup as free. A result range and a valid input range are separate facts.

## Related topics

[Fundamentals](../01-programming-fundamentals/README.md) supplies the arithmetic model. [Complexity](../02-time-and-space-complexity/README.md) separates setup, per-query work and storage. Later arrays, strings, bit manipulation and advanced number theory revisit these techniques under broader contracts; their inventory is in the [root navigation](../README.md).

## Final revision checklist

- [ ] Explain the fourteen source concepts without choosing formulas from titles alone.
- [ ] Each original mapped technique has its own explanation and detailed guide.
- [ ] Zero, signs, numeric width and overflow policy are explicit.
- [ ] Every diagram is rendered and visually inspected.
- [ ] Java examples, practice references, tests and all local links pass.
- [ ] Distinguish ordered selection, unordered selection and returning actual arrangements.

Global completion is not claimed. See progress and the exact source matrix for reviewed coverage.

[Repository root](../README.md)
