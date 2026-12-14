# Palindrome boundary traces

[Palindrome Checking](../05-strings/notes/03-palindrome-checking.md) | [Root](../README.md)

## One deletion without repeated branching

For abca, positions 0 and 3 are both a. Retire them. Positions 1 and 2 hold b and c. An exact check fails. With one deletion available, removing b leaves a single c in the unresolved middle. Removing c instead leaves a single b. Either residual range is a palindrome, so return true. The two a positions stay unchanged.

![Diagram: palindrome branch](../05-strings/diagrams/palindrome-branch.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["abca; a matches a"] --> B["b differs from c; one deletion remains"]
 B --> C["Delete b: unresolved c is a palindrome"]
 B --> D["Delete c: unresolved b is a palindrome"]
 C --> E["Either branch works; return true"]
 D --> E
 E --> F["Do not keep branching after another mismatch; budget is spent"]
```

</details>

[Editable source](../05-strings/diagrams/palindrome-branch.mmd).

For abc, the first a and c disagree. Removing a leaves bc, which fails. Removing c leaves ab, which also fails. There is no third branch and no second deletion. Return false. For abba, return true without any deletion because the contract says at most one.

## Filtering and crossing

For `.,A!a?`, full printable-ASCII validation succeeds. Skip the dot and comma from the left, and the question mark from the right. Fold A and a to a, compare, and retire both. Only ! remains, so the loop stops. The logical retained sequence is aa. The original input is never edited.

For `0P`, both units are retained, but 0 does not equal folded p. Digits count. For `!!!`, no retained values exist. The boundary checks prevent scanning past the String, and true matches the empty logical sequence.

## Decoded boundaries

For D83D DE00, the initial exclusive right boundary is 2. codePointAt(0) and codePointBefore(2) both read 1F600. Each boundary advances over two units and they cross. For an unpaired D800, each read returns that one unit's numeric value and charCount is 1. The implementation follows Java decoding, not a hidden replacement character rule.

For a valid supplementary value, a, then the same supplementary value, compare the outer values and move by two units on each side. The remaining a is central. A raw-unit comparison can disagree because it starts with a high surrogate and ends with a low surrogate.

## Independent tests

The tests compare all 29524 strings of lengths 0 through 9 over a,b,c with an independent deletion-every-position baseline and explicit reversed-unit oracle. Another exhaustive alphabet containing a, a high surrogate and a low surrogate checks Java-decoded equality through length 7. Three thousand seeded arbitrary UTF-16 strings and three thousand seeded printable-ASCII strings use different materialized oracles. Null, complete alphabet validation, combining marks, mixed case, punctuation, digit handling and a 200000 unit boundary are explicit. All six official examples are checked. No online acceptance is claimed.
