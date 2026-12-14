# Factors & Divisors

## Central idea

If a positive integer d divides n, then n/d is another divisor. The two form a pair. Instead of searching every possible value independently, I can visit the smaller side of each pair and recover its partner with one division.

## Why this concept exists

Divisors describe equal-sized groups, rectangular arrangements and exact periodic relationships. Many problems need their count or sum rather than the full list. Recognising the paired structure lets the same search range support those outputs, but the storage and duplicate rules depend on what is being returned.

## Prerequisites

Use the remainder and integer division rules from [digit manipulation](01-digit-manipulation.md), and the paired-witness argument from [prime numbers](05-prime-numbers.md). A list preserves order; a set only preserves membership. This implementation deliberately returns a sorted list without a later sort.

## Core explanation

### Divisor Pair Enumeration

Whenever n%d is zero, the pair is (d, n/d). For n=36, the successful small candidates are 1,2,3,4,6. Their partners are 36,18,12,9,6. The last pair has equal members, so 6 must be emitted only once. Both members belong to the same factor pair; they are not two unrelated successful searches.

The small candidates arrive in increasing order. Their larger partners arrive in decreasing order because dividing a fixed positive n by a larger exact divisor gives a smaller quotient. Store the small side directly, keep the unequal partners separately, then append those partners in reverse. Every small member is at most sqrt(n), and every unequal large partner is greater than sqrt(n), so concatenating those ordered halves gives a sorted answer.

### Square Root Loop

For a positive pair a*b=n, at least one member is at most sqrt(n). Visiting candidate 1 through that inclusive bound reaches every pair. The guard candidate<=n/candidate expresses the bound exactly for positive integers without computing a possibly overflowing int square. Starting at 1 is necessary here: one and n are valid divisors, unlike a primality witness search that starts at 2.

The guard shortens the search but does not select the output. A count adds one or two per pair, a sum adds the members, and a list records them. A proper-divisor sum must omit n itself. The [square-root loop guide](../../patterns/square-root-loop.md) keeps these contracts separate.

## Visual explanation

![Diagram: 06 factors and divisors](../diagrams/06-factors-and-divisors.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["36<br/>small factors"] --> B["small<br/>1,2,3<br/>4,6"]
 A --> C["large<br/>36,18<br/>12,9"]
 B --> D["reverse<br/>large list"]
 C --> D
 D --> E["1,2,3,4,6<br/>9,12,18,36"]
```

</details>

[Editable source](../diagrams/06-factors-and-divisors.mmd).

## Step-by-step working

For 36, candidate 1 adds 1 to small and 36 to large. Candidate 2 adds 2 and 18. Candidate 3 adds 3 and 12. Candidate 4 adds 4 and 9. Candidate 5 fails divisibility. Candidate 6 adds 6 only because its partner is itself. Reversing the large list contributes 9,12,18,36 after the small side, completing the ascending result.

## Brute-force approach

Inspect every d from 1 through n, appending d if n%d==0. This produces sorted output directly and is useful as a small-domain oracle. It uses Theta(n) remainder checks and O(tau(n)) output storage, where tau(n) is the number of positive divisors. A final loop cursor must still avoid an overflow at the maximum int endpoint.

The complete tested straight-scan baseline is [NumberTheoryBaselines.java](../src/main/java/atlas/math/NumberTheoryBaselines.java). It is for small-input comparison, not large-range performance. Its methods keep the documented sign/zero domain of the corresponding operation; positive-only divisor and factorisation methods need the class's requirePositive helper.

```java
  public static List<Integer> divisors(int value) {
    requirePositive(value);
    List<Integer> answer = new ArrayList<>();
    // A long cursor can advance beyond Integer.MAX_VALUE without wrapping.
    for (long divisor = 1; divisor <= value; divisor++)
      if (value % divisor == 0) answer.add((int) divisor);
    return answer;
  }
```

## Improved approach

Inspect only the smaller factor candidates and recover the partners. The returned order is obtained with two ordered collections rather than O(tau(n) log(tau(n))) sorting. The optimisation is the paired search range; sorting is a separate output-order issue. If the problem only asks for a count, do not allocate the list at all.

## Java implementation

```java
  public static List<Integer> divisors(int value) {
    requirePositive(value);
    List<Integer> small = new ArrayList<>();
    List<Integer> large = new ArrayList<>();
    for (int candidate = 1; candidate <= value / candidate; candidate++) {
      if (value % candidate != 0) continue;
      small.add(candidate);
      int partner = value / candidate;
      if (partner != candidate) large.add(partner);
    }
    for (int i = large.size() - 1; i >= 0; i--) small.add(large.get(i));
    return small;
  }
```

Keep [NumberTheoryPatterns.java](../src/main/java/atlas/math/NumberTheoryPatterns.java), including requirePositive. Run `mvn -pl 03-basic-mathematics -am test`. This method accepts positive int only. It rejects zero and negative input instead of silently inventing a signed-divisor policy.

## Detailed dry run

For 36, the state after each successful candidate is:

- d=1: small[1], large[36].
- d=2: small[1,2], large[36,18].
- d=3: small[1,2,3], large[36,18,12].
- d=4: small[1,2,3,4], large[36,18,12,9].
- d=6: small[1,2,3,4,6], large unchanged.

The final returned list is[1,2,3,4,6,9,12,18,36]. Testing a square makes duplicate handling visible; testing a prime would not expose that bug.

## Complexity analysis

The candidate scan uses Theta(sqrt(n)) fixed-width steps. Appending the partners adds O(tau(n)) work, already bounded by the paired scan's order. The returned list uses O(tau(n)) storage. This particular sorted implementation also has an O(tau(n)) temporary large-partner list. It would be wrong to call its auxiliary space constant merely because the candidate loop has only a few counters. A count-only or sum-only variant can use O(1) auxiliary space.

## Problem-solving patterns

### Divisor Pair Enumeration

Recover both outputs from one successful small divisor, then deduplicate the square pair. [Detailed guide](../../patterns/divisor-pair-enumeration.md).

### Square Root Loop

Justify the inclusive endpoint and division-based guard independently of the requested output. [Detailed guide](../../patterns/square-root-loop.md).

## Edge cases

One has exactly the positive divisor 1. A prime has 1 and itself. A square has one unpaired middle divisor. Zero has infinitely many positive divisors and cannot fit this finite-list contract. Negative inputs are outside the method's explicit domain. Integer.MAX_VALUE is safe because the loop never squares an int candidate. Each call returns a fresh list, so caller changes cannot alter another result.

## Common mistakes

Do not start at 2 when one is required, emit a square root twice, claim the two-list method uses constant extra memory, or sort by assuming partners arrive in increasing order. Do not use this full-divisor result unchanged for a proper-divisor problem: n must be excluded there.

## Practice problems

### Easy

- [Perfect Number](../../problem-sets/perfect-number.md), LeetCode 507. Sum proper positive divisors with paired enumeration and no list. Handle one before starting with the divisor 1.

## Revision notes

Visit the small side, recover its partner, emit the equal square pair once, and decide whether the output needs order, membership, count or sum before allocating storage.

## Interview questions

Why is the bound inclusive? Why is reversing the large half enough to sort the output? What changes for a count or proper-divisor sum? Why is zero rejected? How much temporary space does this exact implementation use?

## Related concepts

[Prime numbers](05-prime-numbers.md) | [GCD](07-gcd.md) | Checked references

[Topic index](../README.md) | [Repository root](../../README.md)
