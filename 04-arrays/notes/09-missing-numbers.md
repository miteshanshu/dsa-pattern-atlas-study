# Missing Numbers

## First decide what is missing

A missing value is defined against a known universe. Seeing [3,0,1] is not enough by itself. If the universe is 0 through 3, the answer is 2. If the universe is every integer, infinitely many values are absent. The range condition is part of the problem, not background wording we can discard after reading the examples.

The source maps this row to [Cyclic Sort](../../patterns/cyclic-sort.md), [XOR](../../patterns/xor-cancellation.md) and [Mathematical Sum](../../patterns/mathematical-sum.md). They use the range in different ways. Cyclic placement gives each representable value a home index. XOR cancels equal contributions from the expected domain and actual input. Sum subtracts the total actually received from the total expected. Similar-looking loops do not make those proofs interchangeable.

Start with the narrow contract. An array of length n contains n distinct values from 0 through n. Exactly one value is absent. Return that value. Input order is arbitrary. Zero can be missing, and n can be missing. The default implementation reads without changing the caller's array. Empty input returning zero is a course extension; the official practice starts at length one.

A second contract is different. An array of length n contains values from 1 through n, and repeats are allowed. Return every missing value. Here [1,1] misses 2. The single-missing sum and XOR equations no longer identify the answer because extra copies contribute too. The separate [disappeared-numbers practice](../../problem-sets/find-all-numbers-disappeared-in-an-array.md) uses presence storage and guarded cyclic placement instead.

## Prerequisites and useful terms

Read [array traversal](01-array-traversal.md), [insertion and deletion](02-insertion-and-deletion.md) and [array rotation](06-array-rotation.md) first. A swap exchanges two current values. An index is a storage address within 0 through n-1. A value can be outside that index set even while it is legal input. In the zero-based problem, n is such a value. It belongs to the expected universe but has no array home.

A checksum compresses information. An invariant states exactly what the compressed state means after each processed prefix. A precondition is something the caller promises before the method begins. Checking a range is not the same as proving uniqueness. The fast read-only methods check that every value lies in 0..n. They deliberately rely on the distinct-value precondition rather than allocating a hidden set.

The separate checkedMissingNumber method validates uniqueness with a boolean array and a separate flag for n. It is useful at an untrusted input boundary. Its O(n+1) auxiliary space must not be described as the constant-space follow-up solution. There is no free validation simply because the final result is one int.

## A literal baseline

Ask about every possible answer. For candidate zero, scan the whole input until zero is found. Then ask about one. The first candidate not found is absent. If every candidate below n is present, return n. We do not need to increment a candidate beyond n, which also keeps the loop safe at the int-length boundary.

For [3,0,1], candidate zero is found at index one. Candidate one is found at index two. Candidate two is never found, so return two. On valid input the first absent candidate is the only absent candidate. The outer loop only passes candidates proved present, and the inner scan examines every possible location before declaring absence.

Worst-case work is quadratic. With the missing value at the upper end, many present candidates each require a scan. Early exit for one small example does not make the worst case linear. The method uses constant scalar workspace and leaves input unchanged. It is still useful as a small-input independent baseline and as the starting point for asking which repeated search can be removed.

## XOR cancels the full expected domain

For a single bit, exclusive OR returns one exactly when its two inputs differ. Therefore x XOR x is zero and x XOR zero is x. Bit positions are independent. Associativity and commutativity let equal values cancel regardless of input order.

We need two collections: every value 0..n, and every actual input value. Each present value occurs once in each collection, so it contributes twice and cancels. The missing value occurs only in the expected collection. It survives. Merely XORing the actual array omits half of the proof.

The implementation starts residue at n. Each loop step XORs the current index i and nums[i]. Indices supply 0..n-1; the seed supplies n. At the start of iteration i, residue equals n XOR all earlier indices XOR all earlier input values. The update establishes the same statement for i+1. At termination all expected values and all input values have contributed once. The distinct-range contract then leaves exactly one unmatched value.

For [3,0,1], start with residue=3. Index zero and value three give 3 XOR 0 XOR 3 = 0. Index one and value zero give 0 XOR 1 XOR 0 = 1. Index two and value one give 1 XOR 2 XOR 1 = 2. Return two. The equal terms need not arrive next to each other.

![Diagram: 09 missing numbers](../diagrams/09-missing-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Known universe 0,1,2,3<br/>Actual values 3,0,1"] --> B["Seed residue with n = 3"]
 B --> C["i 0, value 3<br/>3 XOR 0 XOR 3 = 0"]
 C --> D["i 1, value 0<br/>0 XOR 1 XOR 0 = 1"]
 D --> E["i 2, value 1<br/>1 XOR 2 XOR 1 = 2"]
 E --> F["0,1,3 contributed twice<br/>Only expected 2 remains"]
```

</details>

[Editable diagram source](../diagrams/09-missing-numbers.mmd).

The read-only range check and XOR pass both take linear time. The accumulator is one fixed-width int, so auxiliary storage is constant. XOR does not overflow through arithmetic addition, but it does not validate arbitrary input. On invalid [0,0], n=2 and the result is three, outside the expected universe. A plausibly ranged result would not establish uniqueness either.

## Sum subtracts actual contributions

The expected total of 0 through n is n(n+1)/2. Pair the low and high ends: every pair sums to n, and the same formula handles the unpaired middle. Because all actual values are distinct members of the domain except one absent value, subtracting every actual value removes exactly its expected contribution. The remainder is the missing value.

The code stores n as long before computing n+1 or multiplying. Assigning an already-overflowed int product to a long would be too late. At n=200000 the expected total is 20000100000, which does not fit int. This is an explicit larger course fixture, not the official practice maximum. At the maximum nonnegative Java int length, n(n+1) remains below Long.MAX_VALUE. Thus the product and halved sum fit long for every array length representable by int. Practical allocation limits can be lower; the arithmetic proof does not promise that such an array can be allocated.

Initially residue equals the whole expected sum. After i subtractions it equals that sum minus the first i actual values. Subtract the next value to maintain the statement. At the end the domain contract makes the remainder the missing integer, so converting that final value to int is safe under the precondition. The range guard alone cannot establish this conclusion on repeated input.

Do not quietly claim that overflowing sum code always returns a wrong answer. Modular cancellation can make some overflowed implementations accidentally work on some or even all inputs for a particular expression. Our chosen proof is simpler: every intermediate long value represents the intended mathematical total exactly. The implementation and explanation do not depend on wraparound or a particular evaluation accident.

## Cyclic placement uses value addresses

For values below n, put value v at index v. The legal value n has no home and is skipped. At cursor i, first read the current value. If that value already equals i, advance. If it is n, advance. Otherwise swap it into its home and inspect the new value now at i before advancing.

Use [3,0,1]. At i=0 the value is n=3, so no array access at index three occurs. At i=1 value zero belongs at index zero. Swap to obtain [0,3,1]. Still at i=1, value three is the sentinel, so advance. At i=2 value one belongs at index one. Swap to obtain [0,1,3]. Sentinel three now occupies index two. The final scan finds nums[2]!=2 and returns two.

A successful swap puts v into a previously incorrect home v. A correct home cannot be displaced by a later successful swap: placing the same v there again would encounter the same resident and violate distinctness. Thus each swap permanently establishes another home, and there can be at most n such swaps. Cursor advances at most n times. The nested-looking while loop is linear in total, followed by a linear scan. Space is constant because swaps happen in the caller's array.

![Diagram: 09 missing cyclic placement](../diagrams/09-missing-cyclic-placement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 3,0,1<br/>n = 3 has no home"] --> B["i 0 holds 3<br/>Skip sentinel, do not read index 3"]
 B --> C["i 1 holds 0<br/>Place 0 at home 0<br/>Array 0,3,1"]
 C --> D["i 1 now holds 3<br/>Advance past sentinel"]
 D --> E["i 2 holds 1<br/>Place 1 at home 1<br/>Array 0,1,3"]
 E --> F["First index not equal to value is 2<br/>Return 2"]
```

</details>

[Editable diagram source](../diagrams/09-missing-cyclic-placement.mmd).

All range checks precede mutation. An out-of-range value throws without changing input. Duplicate collision checking is narrower. If a home already contains its value, the method throws rather than swapping identical values forever. Earlier swaps need not be undone. For invalid [2,2,1], a swap can produce [2,1,2] before collision is detected. Duplicate sentinel n has no home, so that guard is not a complete duplicate validator. Use the separate read-only checked method when uniqueness is not established.

This is not rotation's cyclic replacement. Rotation follows a fixed permutation of positions derived from a distance. Here the payload value chooses its destination, and the required bounded domain makes that destination meaningful. Nor is it Floyd cycle detection. The shared word cycle does not supply the same graph, output or mutation permission.

## Complete compiled implementation

The following class is the exact formatted production source. The official problem uses an ordinary Solution instance; local adapters remove the utility constructor and expose the selected instance entry. Keep the Objects import when running this file in the repository. The default method is the read-only XOR alternative.

```java
package atlas.arrays;

import java.util.Objects;

/** One absent value from 0..n. Fast methods require distinct values, not just a valid range. */
public final class MissingNumberPractice {
  private MissingNumberPractice() {}

  /** Read-only baseline: O(n squared + 1) time, O(1) own space, distinct-input precondition. */
  public static int byScanning(int[] nums) {
    checkRange(nums);
    for (int candidate = 0; candidate < nums.length; candidate++) {
      boolean found = false;
      for (int value : nums) {
        if (value == candidate) {
          found = true;
          break;
        }
      }
      if (!found) return candidate;
    }
    return nums.length;
  }

  /** Read-only O(n+1) time and O(1) own space. Range is checked; uniqueness is a precondition. */
  public static int missingNumber(int[] nums) {
    checkRange(nums);
    int residue = nums.length;
    for (int i = 0; i < nums.length; i++) residue ^= i ^ nums[i];
    return residue;
  }

  /** Read-only long arithmetic; promotion happens before both addition and multiplication. */
  public static int bySum(int[] nums) {
    checkRange(nums);
    long n = nums.length;
    long residue = n * (n + 1) / 2;
    for (int value : nums) residue -= value;
    return (int) residue;
  }

  /**
   * Reorders the caller's array. O(n+1) time, O(1) own space on distinct 0..n input. Range errors
   * are rejected before mutation. A duplicate collision throws, but earlier swaps need not be
   * undone. Use checkedMissingNumber when the distinct contract is unknown.
   */
  public static int byCyclic(int[] nums) {
    checkRange(nums);
    int i = 0;
    while (i < nums.length) {
      int value = nums[i];
      if (value == nums.length || value == i) {
        i++;
      } else {
        if (nums[value] == value) throw new IllegalArgumentException("duplicate value");
        nums[i] = nums[value];
        nums[value] = value;
      }
    }
    for (i = 0; i < nums.length; i++) if (nums[i] != i) return i;
    return nums.length;
  }

  /** Full validation without mutation, O(n+1) time and O(n+1) auxiliary storage. */
  public static int checkedMissingNumber(int[] nums) {
    checkRange(nums);
    boolean[] seen = new boolean[nums.length];
    boolean sawN = false;
    for (int value : nums) {
      if (value == nums.length) {
        if (sawN) throw new IllegalArgumentException("duplicate value");
        sawN = true;
      } else {
        if (seen[value]) throw new IllegalArgumentException("duplicate value");
        seen[value] = true;
      }
    }
    return missingNumber(nums);
  }

  private static void checkRange(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int value : nums) {
      if (value < 0 || value > nums.length) throw new IllegalArgumentException("outside 0..n");
    }
  }
}
```

## Choosing between the approaches

Use XOR or long sum when the domain is known, one value is absent, input is distinct and mutation is unwanted. Both give linear passes and constant own state. Sum is often easy to explain directly; XOR avoids arithmetic-total storage and expresses parity cancellation. Neither discovers the domain or independently verifies the promised multiplicities.

Use cyclic placement when values name a bounded set of writable home positions and rearranging the input is permitted. It makes absence visible as a home mismatch and extends naturally to the separate repeated-input problem. A copied-array wrapper preserves the caller's input but uses linear auxiliary storage. Do not call that wrapper constant-space because the internal helper swaps in place.

Use explicit presence storage when validation or several missing values are required and mutation is forbidden. A boolean presence array records each candidate separately. It needs linear storage but keeps information that one checksum discards. A set can handle a different sparse universe but has its own storage and hashing assumptions. No set implementation is smuggled into the constant-space alternatives here.

Read the [domain/checksum/placement comparison](../../comparisons/missing-domain-checksums-vs-placement.md) and the [root recognition guide](../../PATTERN-RECOGNITION.md) before transferring a method to a different statement.

## Edge cases and wrong turns

An empty course array represents universe {0}, so zero is missing. A one-element array [0] misses one, while [1] misses zero. A fully placed array 0,1,...,n-1 misses n. The cyclic scan must return n after finding no mismatch. The answer is a value, not the index where an input item was discovered.

Changing the one-based home formula v-1 into the zero-based method can access -1 for zero and misplace every other value. Reading nums[nums[i]] before checking whether nums[i]==n accesses a nonexistent slot. Advancing immediately after every swap can leave an unexamined incoming value at the cursor. Swapping duplicates without an equal-resident guard can fail to make progress.

XOR is bitwise ^, not Java exponentiation. There is no exponentiation operator here. Starting the accumulator at zero without adding n omits one expected contribution. Using only the actual input assumes its XOR equals the missing value, which is false in general. For universe 1..4 with value 2 missing, XORing only the received values gives 6, not 2. With several values absent, one XOR residue is not a complete list. Extra multiplicities alter parity and cannot be ignored.

A single sum also cannot reconstruct an arbitrary set of missing values. Many different collections have equal totals. Even a checksum whose result lies inside the expected range is not a validation certificate. State whether uniqueness is promised, checked or unknown before defending the method's answer.

## Practice and revision

[Missing Number](../../problem-sets/missing-number.md) is the verified Easy practice for a distinct 0..n domain. [Find All Numbers Disappeared in an Array](../../problem-sets/find-all-numbers-disappeared-in-an-array.md) is the verified Easy contrast for repeated 1..n values and a returned list. Their statements, actual Java entries and bounds were checked separately. Neither is described as an online accepted submission.

Why does the XOR seed contain n? Because indices contribute only 0..n-1. Why can a correct home never be evicted by a successful swap? A later equal-value arrival finds that home already correct. Why does the sum use a long local n rather than only a long result variable? Promotion must happen before the product and n+1 are evaluated. Why is a list of missing values a different output contract? One scalar checksum does not retain candidate-by-candidate presence.

What should happen when uniqueness is not trusted? Choose explicit validation and count its workspace. What if caller order must stay unchanged? Use a read-only alternative or count a clone. What makes the inner placement loop linear? Charge every successful swap to a newly fixed home, and charge every advance to one cursor position. Which later source row is completed by discussing duplicates here? None. Duplicate Numbers has its own algorithms and remains separate.

[Arrays chapter](../README.md) | [Repository root](../../README.md)
