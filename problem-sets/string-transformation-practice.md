# String transformation practice

[Main guide](../05-strings/notes/22-string-transformation.md) | [Repository root](../README.md)

Both official statements, platform difficulty labels, constraints and Java signatures were checked on 24 November 2026. Both are free Medium problems. This guide does not add an Easy or Hard label to fill a heading. Implementations and explanations are original. Local tests are not online accepted-submission claims.

![Diagram: transformation practice](../05-strings/diagrams/transformation-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["777 LR movement"] --> B["Keep token order
Check permitted direction"]
 B --> C["Replay legal swaps for small inputs"]
 C --> D["583 deletion-only equality"]
 D --> E["Keep equal final units
Otherwise compare both deletions"]
 E --> F["Validate cost and retained subsequence"]
```

</details>

## Medium, 777. Swap Adjacent in LR String

[Official statement](https://leetcode.com/problems/swap-adjacent-in-lr-string/) | [Isolated Java](../05-strings/judge/transformation-lr/Solution.java)

The Java entry point is boolean canTransform(String start,String result). Inputs have equal length from 1 through 10000 and use only L, R and X. One move changes XL to LX or RX to XR. The examples are RXXLRXRXL to XRLXXRRLX returning true, and X to L returning false.

Hint 1: remove X mentally and ask which token order can change. Hint 2: match token occurrences in that order, not by a frequency map. Hint 3: compare each occurrence's source and target position against its permitted direction. The [greedy guide](../patterns/directional-token-transformation.md) proves sufficiency by settling L from the left then R from the right. The [worked example](../worked-examples/string-transformation-legal-moves.md) replays a legal witness.

The isolated decision takes O(n) time and O(1) auxiliary words. It does not construct a witness. Test all X, equal strings, a token at either endpoint, reversed token order, wrong movement direction, missing tokens and maximum length. General-library empty strings are deliberately outside this official adapter's contract.

## Medium, 583. Delete Operation for Two Strings

[Official statement](https://leetcode.com/problems/delete-operation-for-two-strings/) | [Isolated Java](../05-strings/judge/transformation-deletions/Solution.java)

The Java entry point is int minDistance(String word1,String word2). Each input has length 1 through 500 and only lowercase English letters. A step deletes exactly one character from either input. Official examples are sea/eat giving 2 and leetcode/etco giving 4.

Hint 1: define a state using both prefix lengths. Hint 2: empty prefixes need the other prefix's entire length in deletions. Hint 3: keep equal final letters together; otherwise delete one side and compare both resulting costs. The [DP solution](../patterns/deletion-only-transformation.md) proves the recurrence, shows the table and relates the answer to retained subsequence length.

The isolated solution uses O(mn) time on these nonempty inputs and O(min(m,n)) auxiliary space. No replacement step is allowed. Test equal words, disjoint alphabets, repeated letters, one-letter words, unequal lengths and two length-500 disjoint words with answer 1000. The wider library's UTF16-unit behavior is not a broader official alphabet claim.

## Run the separate contracts

From the repository root with Java 17, run `mvn clean verify`. Then run `java -cp 05-strings/target/classes atlas.strings.StringTransformationDemo`. The demo prints a reachability result, an immutable swap-index plan, a deletion plan retaining ea and the deletion count four.

Compile each isolated Solution.java separately because both intentionally use the standard judge class name. Tests compare every LR pair through length five against a complete legal-move BFS and every binary-word pair through length five against enumerated common subsequences. They replay witness legality, check reconstructed subsequences, include seeded legal walks and exercise maximum official input lengths. Recheck the live statement before a later submission if the platform changes its contract.
