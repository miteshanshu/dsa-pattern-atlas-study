# String Transformation

[Strings chapter](../README.md) | [Repository root](../../README.md)

![Diagram: 22 string transformation](../diagrams/22-string-transformation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Write the legal operation"] --> B["XL to LX; RX to XR?"]
 B --> C["Match non-X tokens in order"]
 C --> D["L only left; R only right"]
 D --> E["Construct a greedy witness"]
 A --> F["Delete from either string?"]
 F --> G["Keep competing prefix costs in DP"]
```

</details>

## Start with the legal operation

Two strings can have the same letters and still be impossible to transform into each other. I first write down what one move is allowed to change. Can a letter cross another letter? Can it move in both directions? Can I delete, replace or insert? Reachability and minimum cost are different questions.

The source maps this row to Greedy, Two Pointers and Dynamic Programming. They are not interchangeable solutions to an unspecified transformation problem. Here, constrained adjacent movement uses ordered two-pointer matching and a constructive greedy schedule. Deleting characters to make two strings equal uses prefix DP. The following [segmentation row](../README.md) and Edit Distance row remain separately unfinished.

Use [string traversal](01-string-traversal.md), [subsequence checking](13-subsequence-checking.md), [LCS](14-longest-common-subsequence.md) and [lexicographical comparison](21-lexicographical-problems.md) as prerequisites. Subsequence order matters here; sorting destroys it.

## Match tokens that cannot cross

For the first problem, strings contain L, R and X. X is an empty slot. The only moves are XL becoming LX and RX becoming XR. L can move left; R can move right. No move lets two non-X tokens pass each other. Removing X from both strings must therefore leave exactly the same token sequence, including repeated tokens.

Match the first non-X token in the start with the first in the target, then the second with the second. Two pointers skip X independently. If matched tokens differ, transformation is impossible. For a matched L, source position i must be at least target position j. For R, i must be at most j. Having the same multiset is insufficient: LR cannot become RL. Having the same token sequence is also insufficient: LX cannot become XL.

The [greedy proof](../../patterns/directional-token-transformation.md) shows why those necessary conditions are also sufficient. A bounded witness builder actually performs legal moves. The O(n) decision method does not build a quadratic output just to answer yes or no.

```java
    public static boolean canMoveLR(String start, String target) {
        lr(start);
        lr(target);
        if (start.length() != target.length()) return false;
        int n = start.length(), i = 0, j = 0;
        while (true) {
            while (i < n && start.charAt(i) == 'X') i++;
            while (j < n && target.charAt(j) == 'X') j++;
            if (i == n || j == n) return i == n && j == n;
            char token = start.charAt(i);
            if (token != target.charAt(j)) return false;
            if (token == 'L' && i < j) return false;
            if (token == 'R' && i > j) return false;
            i++;
            j++;
        }
    }
```

This exact method is part of the [tested library](../src/main/java/atlas/strings/StringTransformation.java). Its private validation helper is in that linked source. Validation examines both inputs before returning a length mismatch. Library empty strings are valid; the official adapter requires equal nonempty lengths. Decision length is capped at 10000 and witness length at 200. These are explicit library contracts, not claims that longer strings are mathematically undefined.

## Dry run the matching rule

For RXXLRXRXL and XRLXXRRLX, non-X token sequences are RLRRL on both sides.

|Token occurrence|Start index|Target index|Required direction|
|---|---|---|---|
|R1|0|1|Right, allowed|
|L1|3|2|Left, allowed|
|R2|4|5|Right, allowed|
|R3|6|6|No move|
|L2|8|7|Left, allowed|

The [worked witness](../../worked-examples/string-transformation-legal-moves.md) follows the actual swap list. It separates matching positions from executing swaps. Empty slots do not need identity; token occurrence order does.

## When local matching stops answering the question

Now allow only deleting one UTF16 unit from either string. Ask for the fewest deletions needed to make them equal. A mismatch does not tell me which side to delete. For ab and ba, either one-character common subsequence is optimal. A greedy rule that discards one side without considering its future can lose a longer common subsequence.

Let D(i,j) be the minimum deletions for the first i units of the left string and first j of the right. D(i,0)=i and D(0,j)=j. Equal last units can be retained together, so use D(i-1,j-1). Different last units cannot both remain, so use 1+min(D(i-1,j),D(i,j-1)). The [deletion-state guide](../../patterns/deletion-only-transformation.md) proves both cases and reconstructs a retained subsequence.

The direct recursive baseline follows that recurrence. Mismatches branch and repeated prefix pairs cause exponential work, bounded above by O(2^(m+n)), with O(m+n) live recursive frames. The direct method accepts total length at most 18 as a work budget. A table computes each prefix pair once. It uses O(mn+m+n) time and space including initialized boundaries. For nonempty strings this is O(mn). The final count fits int because it is at most m+n, at most 1000 here.

## Compress only after naming the dependencies

The rolling method keeps one row of length min(m,n)+1. At each cell, oldAbove is the previous row's value, dp[j-1] is the current row's left value and diagonal is the saved previous-row diagonal. Save oldAbove before overwriting dp[j]. Scanning the other way without changing this invariant is wrong.

```java
    public static int minimumDeletionsRolling(String left, String right) {
        deletionDomain(left, right);
        if (left.length() < right.length()) {
            String temp = left;
            left = right;
            right = temp;
        }
        int[] dp = new int[right.length() + 1];
        for (int j = 0; j < dp.length; j++) dp[j] = j;
        for (int i = 1; i <= left.length(); i++) {
            int diagonal = dp[0];
            dp[0] = i;
            for (int j = 1; j <= right.length(); j++) {
                int oldAbove = dp[j];
                dp[j] = left.charAt(i - 1) == right.charAt(j - 1) ? diagonal
                        : 1 + Math.min(oldAbove, dp[j - 1]);
                diagonal = oldAbove;
            }
        }
        return dp[right.length()];
    }
```

The library allows empty strings and arbitrary UTF16 units, up to 500 units per input. It does not normalise text, interpret grapheme clusters or promise a well-formed Unicode result after unit deletions. The official lowercase-English contract is narrower. Reconstruction reverses collected units explicitly rather than using StringBuilder.reverse, which has surrogate-pair repair behavior.

## Compare the contracts

The [strategy comparison](../../comparisons/string-transformation-matching-vs-dp.md) distinguishes decision from witness output, necessary invariants from a sufficiency proof, and deletion-only distance from replacement distance. Equal strings need zero moves or deletions. All-X strings retain no tokens. Missing tokens fail movement reachability. Empty/nonempty strings have deletion cost equal to the nonempty length. Null, illegal alphabets and contract budgets are tested before processing.

A BFS over complete LR strings is a useful small oracle, not the production method: there can be up to 3^n states of a fixed length. Enumerating common subsequences is a separate small oracle for deletion cost. Tests compare complete length-five domains, then replay every returned swap and verify each reconstructed string is a subsequence of both inputs. The production algorithms do not call those oracles.

## Practice, revision and questions

The [practice guide](../../problem-sets/string-transformation-practice.md) has two verified Medium statements, increasing hints, original solution explanations and isolated Java classes. There is no invented Easy or Hard entry and no online acceptance claim.

Before choosing a pattern, ask what one operation preserves. Why can L not move right? Why does skipping X preserve occurrence matching? Why are the movement checks sufficient? When can a witness contain quadratic output? Why does a character-frequency map fail? Why must deletion DP keep the prefix lengths as a pair? Why is replacing a character not a one-step option here?

Recap: use the operation's invariant to reject impossible states, prove a greedy schedule when one exists, and retain competing prefix choices when local decisions do not settle the cost. Similar-looking strings do not imply the same transition system.
