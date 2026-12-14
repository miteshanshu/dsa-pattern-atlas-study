# String traversal practice

[Source 05.01](../05-strings/notes/01-string-traversal.md) | [Strings](../05-strings/README.md) | [Root](../README.md)

Official statements, metadata and Java signatures checked on 24 November 2026. Both are Easy and not paid-only. These are original local solutions with separate ordinary judge assemblies. No online submission, acceptance or personal solved history is claimed.

## 709 To Lower Case

[Official problem](https://leetcode.com/problems/to-lower-case/). Given a String, replace each uppercase letter with its lowercase form. Length is 1 through 100 and input consists of printable ASCII characters. The Java signature is `public String toLowerCase(String s)`.

### Hints

First decide whether the alphabet really needs Unicode-wide casing. The statement limits it to printable ASCII. Next ask which values should change. Only A.. Z. Finally choose a destination because String cannot be edited in place. An output char array gives one assignment per source unit.

### Original solution and proof

Visit each source unit once. If it is between A and Z inclusive, add a-A. Otherwise copy it. After processing prefix[0, i), the output prefix is exactly the required conversion of that input prefix. The next range-checked assignment extends this property by one. At the final length, every output position is correct. Loop variant n-i proves termination. This is O(n) time and O(n) auxiliary array space, with O(n) returned String storage. It does not promise language-sensitive Unicode casing.

```java
    public static String lowerAscii(String text) {
        Objects.requireNonNull(text, "text");
        char[] output = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            char value = text.charAt(i);
            output[i] = value >= 'A' && value <= 'Z'
                    ? (char) (value + ('a' - 'A')) : value;
        }
        return new String(output);
    }
```

The method above belongs to StringTraversal with its Objects import. The [ordinary assembly](../05-strings/judge/string-traversal-709/Solution.java) is compiled without repository dependencies. The [library adapter](../05-strings/src/main/java/atlas/strings/LowerCaseJudge.java) delegates to the same documented ASCII policy. All three official examples are Hello to hello, here to here, and LOVELY to lovely. Check @ and [ as outside-range counterexamples. Blindly adding 32 would change them incorrectly.

## 58 Length of Last Word

[Official problem](https://leetcode.com/problems/length-of-last-word/). A word is a maximal non-space substring. The input contains only English letters and literal spaces, has length 1 through 10000, and contains at least one word. Return the final word's length. The Java signature is `public int lengthOfLastWord(String s)`.

### Hints

Start with the length of the word currently being read. A space resets that current length. Before writing the solution, try trailing spaces. Resetting the only result would lose a valid word. Keep a second value that remembers the latest nonempty word length.

### Original forward-scan solution

current is the letter suffix length of the processed prefix. last is the latest nonempty word length, including a current partial word. A letter increments current and assigns it to last. A space resets only current. Those updates preserve the state meaning. After all positions, last is the final word length despite trailing spaces. O(n) time, O(1) auxiliary space. A reverse scan can stop earlier on some valid inputs; this forward version teaches processed-prefix state and has the same worst-case bound.

```java
    public static int lastWordLengthAscii(String text) {
        Objects.requireNonNull(text, "text");
        int current = 0;
        int last = 0;
        for (int i = 0; i < text.length(); i++) {
            char value = text.charAt(i);
            if (value == ' ') {
                current = 0;
            } else if ((value >= 'a' && value <= 'z')
                    || (value >= 'A' && value <= 'Z')) {
                current++;
                last = current;
            } else {
                throw new IllegalArgumentException("expected English letters and spaces");
            }
        }
        return last;
    }
```

The method above belongs to StringTraversal with its Objects import. The [ordinary assembly](../05-strings/judge/string-traversal-58/Solution.java) relies on the judge's guaranteed alphabet. The [repository library](../05-strings/src/main/java/atlas/strings/StringTraversal.java) additionally validates the full input and rejects non-English-letter/non-space units. Empty and all-space strings return 0 in that local library as explicit extensions, not judge guarantees.

The official examples use these exact inputs and outputs.

1. `"Hello World"` returns 5.
2. `"   fly me   to   the moon  "` returns 4.
3. `"luffy is still joyboy"` returns 6.

The literal inputs are preserved in the [compiled tests](../05-strings/src/test/java/atlas/strings/StringTraversalTest.java). On the second example, last reaches 4 after moon and survives the trailing spaces. Returning current would give 0.

## Validation and next practice

Both ordinary assemblies compile separately with Java 17 and pass all six official examples. JUnit also tests the library adapters, ASCII range boundaries, full printable ASCII, empty input, null rejection, malformed-surrogate behavior, combining marks and invalid alphabets. Exhaustive short strings and seeded full-range strings compare counts and transformations with independent array/stream oracles. Those checks are local validation only.

For revision, explain why one loop can count units while another consumes code points, and why neither is a grapheme counter. Then derive lastWord's two-state invariant without memorizing the code. Later palindrome, reversal and frequency source rows remain pending.
