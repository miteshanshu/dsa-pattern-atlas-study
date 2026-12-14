# Reverse String, change the supplied character array

[Official problem](https://leetcode.com/problems/reverse-string/), LeetCode 344, Easy. The input is a char array, and the required result must be written into that same array using O(1) extra memory. The official Java entry is void reverseString(char[] s). There is no returned String that can replace these writes.

The verified official length is one through 100000 and the elements are printable ASCII. The course methods also accept empty arrays and every char-unit payload at any feasible Java array length. Those are explicit extensions, not official guarantees. Null rejects before any write. These methods reverse array elements; they are not a general Unicode code-point or grapheme-cluster reversal API.

Start with [array reversal](../04-arrays/notes/05-reverse-an-array.md), [Two Pointers](../patterns/two-pointers-boundaries.md) and [In-place Swapping](../patterns/in-place-swapping.md). The useful recognition clue is a fixed mirror partner for every output position plus permission to change the supplied object.

## Understand both official examples

For h,e,l,l,o, the answer is o,l,l,e,h. Position zero/four and one/three exchange; middle two stays l. For H,a,n,n,a,h, the answer is h,a,n,n,a,H. Case is part of the payload. The equal middle n values still occupy two separate mirror positions.

A sorted result would answer another question. Rebinding s to a newly allocated reversed array would also leave the caller's original unchanged. I need the output contract settled before using the word optimized.

## Hints, from direction to implementation

### Hint 1

Write down the destination of original index i. Does it depend on the character's value or only on the input length?

### Hint 2

After placing the two endpoint characters at their mirror positions, neither endpoint needs to participate in another unresolved pair.

### Hint 3

The first array write destroys one old value. Save that value before writing either endpoint. An index remembers a location, not the old payload in it.

### Hint 4

Keep left/right at the two unresolved endpoints. While left<right, save left, write right into left, restore saved into right, then move both inward. Do not swap the pair again after the boundaries meet or cross.

## Direct buffered baseline, and why it is not admissible here

A simple way to construct reversed content is to allocate n characters and assign output i from input n-1-i. After all output positions are correct, copy them back into the caller array. In byBuffer, the first loop reads unchanged original data into separate slots. The second loop makes the result visible to aliases of the supplied object.

For the first loop, the prefix of the new buffer already has the correct mirror contents, and the input has not changed. Each iteration establishes one next output. For the second, the already-copied prefix of the original equals the final buffer. Advancing to n proves the full required content and mutation result.

The method performs two linear loops and allocates n buffer slots, giving Theta(n+1) time and Theta(n) extra array storage. It is a teaching baseline, not a compliant final solution to 344. Passing official examples checks content; it cannot waive the explicit O(1)-memory requirement. No quadratic brute force is invented to make the comparison look larger.

## Compliant endpoint approach

Set left=0,right=n-1. Save the old character at left, move the right character into left, then put saved into right. Increment left and decrement right only afterward. The buffer disappears because the temporary carries the one old payload whose slot is about to be destroyed.

![Diagram: reverse string](diagrams/reverse-string.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["h,e,l,l,o<br/>left 0, right 4"] --> B["Save h, then swap h and o<br/>o,e,l,l,h<br/>left 1, right 3"]
 B --> C["Save e, then swap e and l<br/>o,l,l,e,h<br/>left 2, right 2"]
 C --> D["Middle l needs no write<br/>Original char array now reversed<br/>No input-sized buffer"]
```

</details>

[Editable source](diagrams/reverse-string.mmd).

The actual hello states are h,e,l,l,o with boundaries 0/4, then o,e,l,l,h with boundaries 1/3, then o,l,l,e,h with boundaries 2/2. The loop stops. The middle l was never needed in another slot, because its mirror index is itself.

## Correctness and termination

Before every swap, positions outside the live interval already contain their correct original mirror characters. Inside it, the original characters needed for later pairs are still available. This is true initially because the settled outside is empty.

The current endpoints are known partners. Saving left protects it through the first write; the two writes place both originals in their final slots without changing the middle or earlier settled output. Moving inward therefore preserves the invariant. Each iteration consumes one unresolved pair. At exit the interval is empty or contains one self-mapped center, so every output position is correct.

This proof also covers equal characters. It does not require a numeric comparison, unique letters or sorted order. With zero length, right=-1 and the guard prevents access. With one character, boundaries meet immediately. Null is checked before reading length.

## A real overwrite failure

The tempting pair of writes left=right followed by right=left does not swap. On characters 1,2,3,4, the first pair becomes 4,2,3,4 because the old one is lost. The second becomes 4,3,3,4, not 4,3,2,1. The tests actually execute this broken loop to check the counterexample, then check both correct methods against the intended reversal.

![Diagram: reverse string overwrite failure](diagrams/reverse-string-overwrite-failure.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Broken loop on characters 1,2,3,4<br/>Assign left from right<br/>Then right from the changed left"] --> B["First pair becomes 4 and 4<br/>4,2,3,4<br/>Original 1 is already lost"]
 B --> C["Second pair becomes 3 and 3<br/>4,3,3,4<br/>Not the required 4,3,2,1"]
 C --> D["Save old left before either write<br/>A second pointer is not storage"]
 style C fill:#fbe9e7,stroke:#b24a42
```

</details>

[Editable source](diagrams/reverse-string-overwrite-failure.mmd).

Using all n mirror positions is another mistake. A swap at i later gets undone when the loop reaches n-1-i. Stop at the meeting point instead. Returning or rebinding a local buffer is a different mutation bug: a void method must update the object supplied by the caller.

## Complete compiled Java

```java
package atlas.arrays;

import java.util.Objects;

/** Official ASCII inputs fit these methods; empty/all-char inputs are course extensions. */
public final class ReverseStringPractice {
  private ReverseStringPractice() {}

  /** Teaching baseline: correct content/mutation, but not the judge's O(1)-space requirement. */
  public static void byBuffer(char[] letters) {
    Objects.requireNonNull(letters, "letters");
    char[] reversed = new char[letters.length];
    for (int i = 0; i < letters.length; i++) {
      reversed[i] = letters[letters.length - 1 - i];
    }
    for (int i = 0; i < letters.length; i++) {
      letters[i] = reversed[i];
    }
  }

  /** Reverses char units, not general Unicode code points or grapheme clusters. */
  public static void reverseString(char[] letters) {
    Objects.requireNonNull(letters, "letters");
    int left = 0;
    int right = letters.length - 1;
    while (left < right) {
      char saved = letters[left];
      letters[left] = letters[right];
      letters[right] = saved;
      left++;
      right--;
    }
  }
}
```

[Compiled class](../04-arrays/src/main/java/atlas/arrays/ReverseStringPractice.java) | [JUnit tests](../04-arrays/src/test/java/atlas/arrays/ReverseStringPracticeTest.java). From the root run `mvn -pl 04-arrays -am test`. [ReversalDemo](../04-arrays/src/main/java/atlas/arrays/ReversalDemo.java) prints both approaches' actual results.

## Judge adaptation and local evidence

The repository uses a utility class with a private constructor and static methods. For the judge, use class Solution, remove the utility constructor, and make the chosen reverseString entry an instance method. Keep the required Objects import or qualify it. If adapting byBuffer for educational checks, first rename/remove the existing default entry, then rename byBuffer, so there are not two identical signatures.

Both actual adaptations compile and run through ordinary new Solution() instances on the two official examples. The buffer adaptation is explicitly labelled noncompliant with the official space requirement. The endpoint adaptation is the intended submission shape. These are four local example executions, not online accepted submissions.

## Complete costs and character units

The compliant method performs exactly floor(n/2) swaps, with constant work and two array writes per pair. Its time is Theta(n+1), including setup, and its auxiliary space is O(1). There is no recursion or hidden input-sized temporary. Payload ordering does not alter the loop count; even a palindrome still follows the same pairs.

The buffer method also has linear time, but linear extra storage. Copying the caller array before invoking the in-place method likewise makes the whole workflow use linear additional memory. Memory improvement here is meaningful because the contract permits mutation, not because the asymptotic time changes.

Java char units are not always whole human-visible characters. The course extension deliberately reverses each unit, including individual surrogate values. A pair of units D83D,DE00 therefore becomes DE00,D83D under this contract. The official printable-ASCII subset avoids that ambiguity. The Java 17 String API explains code-unit indexing; it does not turn this method into a Unicode text transformation.

## Boundary and independent checks

Tests cover both official examples, all 95 printable ASCII units, empty/singleton/odd/even/repeated inputs, alias-visible writes, null rejection and length 100000. Exhaustive checks cover 9841 three-value char-unit arrays through length eight. Another 2000 seeded inputs use all char values and 1000 use printable input. A List<Character> reversal oracle keeps the comparison at the same element unit, without calling production code.

Each result is compared with that independent expected reversal and then reversed again to check involution. A no-op cannot pass the first comparison. Surrogate-unit fixtures explicitly test the named extension rather than accidentally treating all char values as separate Unicode characters.

## Revision and interview answers

Why not return a new String? The judge asks for writes to its char[] and a void entry. Why save the old left character? Its slot is overwritten before the old value reaches the other endpoint. Why stop at left==right? That character maps to itself. Does equal payload mean the indices can be ignored? No; correctness is a positional statement.

Which approach meets the space constraint? The endpoint method, not byBuffer. Is linear time an optimization over that baseline? No. The reduction is input-sized workspace. Does calling the method in place make every surrounding workflow constant-space? No; caller-side clones still count. Can this reverse arbitrary visible Unicode text? Not under a raw char-unit contract.

## Related material

[The comparison](../comparisons/mirror-placement-vs-endpoint-elimination.md) separates placement, candidate elimination and ownership. [Reverse Prefix of Word](reverse-prefix-of-word.md) uses similar inner swaps under a different immutable input/result contract. The later Array Rotation source row remains independent.

[Arrays](../04-arrays/README.md) | [Source note](../04-arrays/notes/05-reverse-an-array.md) | [Root](../README.md)
