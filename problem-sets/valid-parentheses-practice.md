# Valid Parentheses Practice

[String chapter](../05-strings/README.md) | [Repository root](../README.md)

## Verified practice and separate contracts

Official titles, free access, difficulty, Java signatures, examples and bounds were checked from the linked problem records on 2026-11-24. Both are Easy. They exercise different state requirements. There is no invented Medium or Hard entry just to fill headings, and no online acceptance is claimed. Original [JUnit checks](../05-strings/src/test/java/atlas/strings/BracketValidationTest.java) run all official examples and independent oracles locally.

![Diagram: bracket state](../05-strings/diagrams/bracket-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Problem 20: six bracket symbols] --> B[Keep ordered expected closers]
 B --> C[Return a boolean after final empty check]
 C --> D[Problem 1021: valid round brackets only]
 D --> E[Track primitive boundaries with depth]
 E --> F[Write only the inner units of each primitive]
```

</details>

## Easy: Valid Parentheses

[Valid Parentheses](https://leetcode.com/problems/valid-parentheses/), problem 20. Signature: `public boolean isValid(String s)`. The input has length 1..10000 and consists only of the six bracket symbols. Return whether type, order and existence of matched openings are all correct. Empty input is outside the official domain even though the reusable boolean library accepts it.

Hint 1: what opening must the next closing match? Hint 2: the most recent unmatched opening. Hint 3: push its expected closing and compare against the top. The [solution](../05-strings/judge/valid-parentheses/Solution.java) is isolated from repository packages for the judge. It relies on the official six-symbol input promise. The [checked adapter](../05-strings/src/main/java/atlas/strings/BracketJudge.java) rejects out-of-domain input before calling the broader library.

The official examples are `()` true, `()[]{}` true, `(]` false, `([])` true and `([)]` false. For the last example, the top requires square closer when round closer arrives. Separate totals would miss that failure. An empty-stack close fails too. Remaining openings at end fail even when no earlier mismatch occurred. This is the [pending-obligation proof](../patterns/bracket-obligation-stack.md), not a special rule for each example.

The standalone solution takes O(n+1) time and O(d+1) active auxiliary state for maximum depth d, worst-case O(n+1). ArrayDeque end operations are amortised constant time. It never recursively calls itself. The [array variant](../05-strings/src/main/java/atlas/strings/BracketValidation.java) has the same scan bound but allocates n char slots up front.

## Easy: Remove Outermost Parentheses

[Remove Outermost Parentheses](https://leetcode.com/problems/remove-outermost-parentheses/), problem 1021. Signature: `public String removeOuterParentheses(String s)`. Input length 1..100000, round brackets only, and valid by promise. Split it into primitive nonempty valid groups and remove the outside pair from each group. This is not the same as removing the first and last character of the entire input.

Hint 1: where does a primitive group end? Hint 2: when its depth returns to zero. Hint 3: emit an opening only at positive old depth and a closing only at positive new depth. The official validity promise means one counter is enough. The [isolated solution](../05-strings/judge/remove-outermost-parentheses/Solution.java) uses that promise. The reusable implementation below checks alphabet and balance as well, and accepts the empty library string:

```java
    public static String removeOuter(String value) {
        Objects.requireNonNull(value, "value");
        int depth = 0;
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char current = value.charAt(i);
            if (current == '(') {
                if (depth > 0) output.append(current);
                depth++;
            } else if (current == ')') {
                if (depth == 0) throw new IllegalArgumentException("unmatched closing parenthesis");
                depth--;
                if (depth > 0) output.append(current);
            } else throw new IllegalArgumentException("only round parentheses supported");
        }
        if (depth != 0) throw new IllegalArgumentException("unmatched opening parenthesis");
        return output.toString();
    }
```

For `(()())(())`, primitive groups are `(()())` and `(())`, producing `()()` plus `()`, so `()()()`. For `(()())(())(()(()))`, outputs concatenate to `()()()()(())`. For `()()`, each primitive loses its only pair, leaving empty output. For nested `((()))`, only the outside pair disappears, leaving `(())`, not empty.

The condition order follows the boundary meaning. The opening that takes depth 0 to 1 is outside, so test before increment. The closing that takes depth 1 to 0 is outside, so test after decrement. Reversing either test leaks an outer bracket or drops an inner one. The checked method throws IllegalArgumentException for leading close, leftover open or any unsupported unit. The official adapter additionally enforces nonempty length and its upper bound.

The scan is O(n+1) time. The depth integer is O(1) state. Builder storage and returned output are O(n+1) worst case, so reporting the entire solution as constant space would hide its output. It does not use a typed stack because all pending closers have the same type.

## Local checks and what they do not establish

The test suite checks all six-symbol strings through length 7 against an independent repeated-replacement oracle. It also checks 600 seeded longer strings, invalid text and UTF-16 units, null/empty policy, deep 10000-unit bracket input, the 100000-unit outer-removal boundary and invalid official lengths. Every valid single-type string through length 14 is checked against independent primitive slicing. These deterministic local checks exercise the implementation; they do not replace the [correctness proof](../05-strings/notes/17-valid-parentheses.md) or prove a remote submission was accepted.

Start by tracing the mismatched close in `([)]`. Then implement both stack representations. Finally specialise the invariant to one type and remove each primitive's outside layer. The [comparison guide](../comparisons/bracket-stack-vs-balance.md) explains why that last reduction is valid and why it must not be reused for mixed types.
