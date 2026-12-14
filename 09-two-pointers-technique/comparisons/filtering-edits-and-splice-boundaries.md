# Filtering, edits and source boundaries are different choices

[Lesson](../notes/09-valid-palindrome.md) | [Root](../../README.md)

## Same endpoint shape, different promise

A left and right variable are not enough to identify an algorithm. I ask what one boundary move is allowed to discard. A filtered palindrome drops only characters excluded by the fixed predicate. A one-deletion palindrome may drop one retained input position, then must verify the rest exactly. A cross-source splice chooses one boundary between two whole sources. These alternatives are not consecutive stages.

![Diagram: Filtering, edits and source boundaries are different choices](../diagrams/filtering-edits-and-splice-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fixed predicate excludes punctuation"] --> B["Filtered mirror scan"]
 B ~~~ C["One retained deletion allowed"]
 C --> D["First mismatch: test two exact middles"]
 D ~~~ E["One cut joins two equal-length sources"]
 E --> F["Cross shell then one whole-source middle"]
 F ~~~ G["Need retained random access later"]
 G --> H["Store retained original positions"]
```

</details>

[Editable source](../diagrams/filtering-edits-and-splice-boundaries.mmd).

## Buffered view versus lazy filtering

Both methods here use the same printable-ASCII input, retained letters/digits, ASCII fold and physical witness. Buffering stores every retained index, then compares mirror positions in O(n) time and O(n) extra storage. Lazy filtering finds each next retained position only when needed. It uses O(1) state and the same O(n) total work. A client that needs all retained positions later may reasonably keep the buffer. Neither method edits the caller's String.

A checked wrapper validates all input before the scan, so it cannot return in constant time on a huge invalid or early-mismatch input. A raw judge implementation can trust the stated alphabet, but that is a different precondition, not a faster implementation of the checked API. Streaming here means no filtered copy, not online input from a non-rewindable stream. Random access from both ends is still required.

## Exact units versus a normalized view

`Aa` is not an exact code-unit palindrome, but its ASCII-folded view is aa. `a!a` succeeds both ways; `a!` succeeds only after filtering. Digits remain meaningful. A supplementary symbol occupies two UTF-16 positions; exact-unit equality can disagree with decoded code-point equality. Earlier code-point teaching remains unchanged. No method here performs Unicode normalization, language-sensitive case folding, user-perceived grapheme segmentation or arbitrary-alphabet filtering.

Character.isLetterOrDigit includes Unicode letters and digits outside ASCII. Its char overload cannot represent a supplementary character by itself. String.toLowerCase can follow locale-sensitive whole-string rules and can change length. I avoid those changes by fixing this row's contract rather than claiming one implementation is universally correct.

## One deletion versus predicate skipping

For abca, exact equality fails at b/c, while one deletion can leave aca or aba. For abc, deleting one endpoint at the first mismatch still leaves a mismatch. Always skipping the left endpoint without checking the other branch is not generally correct. The earlier [680 solution](../../problem-sets/palindrome-checking.md#easy-680-valid-palindrome-ii) already implements the bounded branch; it is linked unchanged, not recreated.

## All cuts versus a maximal cross shell

The same-cut library uses raw UTF-16 equality on equal-length Strings. The all-cuts baseline tries n+1 cuts in each orientation and checks each virtual join in O(n) time, giving O(n squared) worst-case time and O(1) extra state. It compares virtual positions rather than allocating joins. The independent test oracle does materialize joins for simplicity.

The optimized [PalindromeSplice](../src/main/java/atlas/twopointers/PalindromeSplice.java) matches the cross-source outer shell once per orientation. At its first mismatch, a feasible cut must put the whole middle in one source. Test at most two exact middle ranges. That is a constant number of monotone linear scans, O(n) time and O(1) state. Its Cut record is constant-size output. The scans do not prove which valid cut is earliest, and that is not promised.

## Other questions need other tools

New [2108](../solutions/first-palindrome-2108.md) asks for the first exact-palindrome word in array order. It does not ignore punctuation or pick the longest word. Existing [Hard 214](../../problem-sets/substring-search-practice.md#hard-214-shortest-palindrome) constructs a shortest prefix addition, so simply checking the input cannot solve it. Frequency parity decides whether some rearrangement can form a palindrome, not whether current order is correct. Center expansion locates palindromic substrings, not a filtered full-sequence witness.

Before choosing, state the alphabet, retained sequence, equality, edit budget, source ownership and required output. Then select the proof that permits each move. Later source rows remain unfinished even when these examples share pointer mechanics.
