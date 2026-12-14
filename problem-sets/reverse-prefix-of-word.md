# Reverse Prefix of Word, first find the correct boundary

[Official problem](https://leetcode.com/problems/reverse-prefix-of-word/), LeetCode 2000, Easy. Given word and character ch, reverse only the prefix ending at the FIRST occurrence of ch, including that character. If ch is absent, return unchanged content. The actual Java entry is String reversePrefix(String word,char ch).

The verified official domain is a nonempty word of length at most 250, with lowercase English letters in word and ch. Both course implementations enforce that entire domain before searching or returning. Null throws NullPointerException; invalid length/alphabet throws IllegalArgumentException. This strict policy is deliberate, unlike the named empty/all-char extension of [Reverse String](reverse-string.md).

The input is an immutable String. The method returns content rather than mutating the caller's String. Returning the same String when nothing needs changing is allowed; no fresh identity is promised. Start with [range reversal](../04-arrays/notes/05-reverse-an-array.md), [Two Pointers](../patterns/two-pointers-boundaries.md) and [In-place Swapping](../patterns/in-place-swapping.md).

## Read the examples as boundary contracts

For abcdefd and d, the first match is at index three, not the later d at six. Reverse a,b,c,d to d,c,b,a and preserve suffix e,f,d, producing dcbaefd. For xyxzxe and z, the first/only z is at three, giving zxyxxe. For abcd and z, no prefix is selected and the result remains abcd.

The word reverse alone is insufficient. The first-match boundary and unchanged suffix are just as important as the swap loop. I settle them before treating this as another whole-array reversal.

## Hints in increasing detail

### Hint 1

Which exact occurrence of ch defines the endpoint? Write its index before constructing any result.

### Hint 2

An output position after that endpoint keeps its original character. A position at/before it gets the mirrored character within the prefix, not within the whole word.

### Hint 3

You can either map each output character directly from unchanged word, or copy all characters once and swap the selected prefix endpoints. Both return a String, so count those copies too.

### Hint 4

After complete validation, find the first match. If its index is at most zero, unchanged content is already the result. Otherwise copy characters, start left=0,right=match, swap through a saved char while left<right, and construct the returned String. Keep suffix positions out of the loop.

## Direct output mapping

Let end be the first matching index. If end is negative, no match exists. If end is zero, the one-character prefix reverses to itself. Both cases can return word. Otherwise allocate one character array for the full result.

For output index i<=end, read original word character end-i. For i>end, read original i. This keeps the suffix exactly where it was. It also makes the mapping independent of destructive updates, because every read comes from the unchanged String.

Before each iteration, every earlier output position has its required original character. The current expression chooses the exact mirror for the prefix or identity mapping for the suffix, so one more output position becomes correct. The output index increases until every position is assigned. String construction copies those characters into the returned immutable value. This is a direct correct baseline, already linear, not a fabricated quadratic approach.

## Copied-array endpoint method

After finding the same endpoint, obtain word.toCharArray(). This creates new mutable character storage. Keep left=0,right=end. Save left, place right at left, restore saved at right, then move both inward. Construct the result String after the prefix is settled.

![Diagram: reverse prefix of word](diagrams/reverse-prefix-of-word.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["word abcdefd; query d<br/>First d is at index 3<br/>Suffix e,f,d must stay ordered"] --> B["Copy characters, swap 0 and 3<br/>d,b,c,a,e,f,d<br/>left 1, right 2"]
 B --> C["Swap 1 and 2<br/>d,c,b,a,e,f,d<br/>Boundaries cross"]
 C --> D["Construct result dcbaefd<br/>Original String still abcdefd<br/>Character copies count as storage"]
```

</details>

[Editable source](diagrams/reverse-prefix-of-word.mmd).

For abcdefd,d, start with a,b,c,d,e,f,d and boundaries 0/3. After swapping a/d, the copied array is d,b,c,a,e,f,d with boundaries 1/2. After swapping b/c, it is d,c,b,a,e,f,d with boundaries 2/1. Stop. The original word stays abcdefd throughout, and the returned content is dcbaefd.

## Why the copied method is correct

Before swapping, the copied array equals the original word. The suffix after end therefore starts correct and no iteration touches it. Inside the selected prefix, maintain settled mirror values outside the current endpoints and still-available original values inside them. A saved-value swap finalizes the two mirror partners and preserves the unresolved interior.

Each iteration removes one unresolved pair, so the loop terminates. The prefix is then fully reversed or has a single self-mapped center. The unchanged suffix was correct throughout. Combining both regions proves the full result. The final String copies the array content, so later array lifetime cannot change that String.

The first-match search also needs a reason. String.indexOf(int) in Java 17 returns the smallest matching char-unit position for this lowercase BMP domain, or -1 if absent. That is exactly the required boundary, not a convenience that can be replaced with lastIndexOf.

## The last-match shortcut answers another question

In abcdefd, reversing through the last d means reversing the entire word, giving dfedcba. That is not dcbaefd, and the original suffix e,f,d is no longer preserved in its required positions. The official example itself exposes this bug.

![Diagram: reverse prefix first vs last](diagrams/reverse-prefix-first-vs-last.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["abcdefd has d at 3 and 6<br/>The contract says first occurrence"] --> B["Correct endpoint 3<br/>Reverse only a,b,c,d<br/>Result dcbaefd"]
 B -. "Tempting wrong endpoint" .-> C["Last endpoint 6 reverses everything<br/>Result dfedcba<br/>Suffix e,f,d no longer preserved"]
 C --> D["Find the boundary before mutating<br/>Return a String, not a changed input<br/>No match means unchanged content"]
 style C fill:#fbe9e7,stroke:#b24a42
```

</details>

[Editable source](diagrams/reverse-prefix-first-vs-last.mmd).

Stopping at end-1 would make the selected prefix exclusive instead of inclusive. For the first official example it would leave d out and produce cbadefd rather than dcbaefd. Initializing right=word.length()-1 ignores the boundary entirely. Returning a modified char array without constructing the required String has the wrong result type.

## Complete compiled Java

```java
package atlas.arrays;

import java.util.Objects;

/** Both methods use the official nonempty lowercase domain and preserve the input String. */
public final class PrefixReversalPractice {
  private PrefixReversalPractice() {}

  public static String byDirectMapping(String word, char ch) {
    validate(word, ch);
    int end = word.indexOf(ch);
    if (end <= 0) return word;
    char[] result = new char[word.length()];
    for (int i = 0; i < result.length; i++) {
      result[i] = word.charAt(i <= end ? end - i : i);
    }
    return new String(result);
  }

  /** The swaps use constant state, but the complete String result still needs linear copying. */
  public static String reversePrefix(String word, char ch) {
    validate(word, ch);
    int right = word.indexOf(ch);
    if (right <= 0) return word;
    char[] result = word.toCharArray();
    int left = 0;
    while (left < right) {
      char saved = result[left];
      result[left] = result[right];
      result[right] = saved;
      left++;
      right--;
    }
    return new String(result);
  }

  private static void validate(String word, char ch) {
    Objects.requireNonNull(word, "word");
    if (word.isEmpty() || word.length() > 250) {
      throw new IllegalArgumentException("word length must be between 1 and 250");
    }
    if (ch < 'a' || ch > 'z') throw new IllegalArgumentException("ch must be lowercase English");
    for (int i = 0; i < word.length(); i++) {
      char letter = word.charAt(i);
      if (letter < 'a' || letter > 'z') {
        throw new IllegalArgumentException("word must contain only lowercase English letters");
      }
    }
  }
}
```

[Compiled class](../04-arrays/src/main/java/atlas/arrays/PrefixReversalPractice.java) | [JUnit tests](../04-arrays/src/test/java/atlas/arrays/PrefixReversalPracticeTest.java). Run `mvn -pl 04-arrays -am test` from the root. [ReversalDemo](../04-arrays/src/main/java/atlas/arrays/ReversalDemo.java) prints both actual methods and the unchanged original.

## Time and space of the whole API

Both methods validate all n characters before any early return. The complete valid-input work is therefore Theta(n+1), including when ch is absent or first appears at zero. A claim of constant-time early return would ignore that explicit validation. Without validation, a different helper could have different best cases; that is not this API.

When end>0, direct mapping writes n output-buffer characters. The copied method materializes n characters and performs floor((end+1)/2) prefix swaps before String construction. Both still have linear work in the ordinary character-word model. The endpoint method does not improve asymptotic time over the direct baseline.

Both changed-prefix paths use Theta(n) temporary character storage and retain a length-n String result. The inner swap loop alone has O(1) scalar workspace, but the complete method is not constant-space. The API specifies that toCharArray creates an initialized copy and String(char[]) copies content. These are semantic copying facts, not a promised universal API timing contract. For end<=0, no new array/String is created by our code and only constant scalar state is used; existing input/result content is shared safely because Strings are immutable.

The official bounds keep every relevant index below 250. end-i is evaluated only for i<=end and cannot be negative. A matching end is below word.length. In the swap loop, accesses happen only while left<right and both lie in the copied prefix. No payload arithmetic, unbounded sum or unsafe inclusive endpoint conversion is needed.

## Input validation and result identity

The helpers reject empty input rather than silently treating it as official. They also reject an invalid lowercase query, uppercase letters, punctuation and a too-long word. Validation scans the entire word even if a match or an absent query could otherwise trigger an early return. An invalid suffix must not be accepted because the first character happened to match.

Result content is the contract. Tests use equality rather than requiring a different String object. A no-change result can be the original reference, while a changed prefix is represented by a new String. The caller's original String content remains unchanged in either case.

Java String indexes are UTF-16 char-unit indexes, but this problem's lowercase-English domain makes one unit the intended letter. Expanding it to arbitrary human text would need a new definition of character and matching. The code does not silently make that extension.

## Independent tests and actual judge shape

All three official examples run against both approaches. Deliberate fixtures cover first versus later occurrence, match at every position, absence, one letter, repeated letters, unchanged suffix and maximum length 250. Invalid length/alphabet/null cases include invalid suffixes after a first-position match or after an absent query. Exhaustive checks cover 13116 word/query cases from nonempty ternary words through length seven and queries a,b,c,x, plus 3000 seeded complete-lowercase cases.

The independent oracle manually finds the earliest occurrence, appends its prefix backward, then appends the suffix forward. It does not call production indexOf or a production reversal helper. Both result content and length are checked, with separate immutable-original and multiplicity fixtures.

For the judge, use class Solution, remove the private utility constructor and make the chosen reversePrefix entry nonstatic. Keep validation and the Objects import. To adapt byDirectMapping, first rename/remove the existing default reversePrefix before renaming the baseline, avoiding duplicate signatures. Both real adaptations compile and run through new Solution() on all three official examples, six local checks. These are not online submissions or accepted-status claims.

## Revision and interview answers

Why does the first occurrence matter? It defines the exact prefix; a later match can change the suffix and the answer. Is a one-character selected prefix special? Its reversal is identical, so the unchanged String is enough. Can String itself be mutated through a char-array copy? No; the array is separate, and the returned String copies its content too.

Does the endpoint method use constant space? Only the inner scalar loop does. The whole changed-prefix workflow allocates linear character/result storage. Why is the complete early-return path still linear here? Whole-input validation has already scanned n characters. Does the baseline have worse Big O time? No; it writes each result character directly and is already linear.

## Sources and related material

The [official statement](https://leetcode.com/problems/reverse-prefix-of-word/) fixes the first-match, inclusive endpoint and lowercase domain. The String 17 API supplies immutability, copying and first-index semantics; new algorithm proofs are derived above. [Reverse String](reverse-string.md) has a different mutation/workspace contract. [The comparison](../comparisons/mirror-placement-vs-endpoint-elimination.md) keeps those differences visible rather than treating shared loop syntax as API equivalence.

[Arrays](../04-arrays/README.md) | [Source note](../04-arrays/notes/05-reverse-an-array.md) | [Root](../README.md)
