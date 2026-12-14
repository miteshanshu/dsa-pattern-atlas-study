# Deletion-only equality with prefix DP

[Main guide](../05-strings/notes/22-string-transformation.md) | [Repository root](../README.md)

![Diagram: transformation deletion state](../05-strings/diagrams/transformation-deletion-state.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["D i,j: deletion cost for two prefixes"] --> B["Empty prefix?
Delete the other prefix"]
 B --> C["Otherwise compare final units"]
 C --> D["Equal: keep both
Use previous diagonal"]
 D --> E["Different: one plus minimum
Delete left or delete right"]
 E --> F["Fill shorter prefixes first"]
```

</details>

## Define a state that keeps both choices

One operation deletes one unit from either input. No insertion, replacement or adjacent swap is allowed. D(i,j) is the minimum number of deletions making left[0..i) and right[0..j) equal. If either prefix is empty, delete every unit of the other. These are exact answers, not sentinel values.

When the last units differ, at least one must be deleted because the two retained sequences must have the same last unit. Deleting left's last unit gives 1+D(i-1,j); deleting right's gives 1+D(i,j-1). Both operations are legal and cover every possible final result, so the smaller is optimal.

When the last units match, some optimal common subsequence can keep them together. To see this, view the retained result as a common subsequence. If an optimal retained sequence uses neither final position, appending their equal unit would make it longer, a contradiction. If it uses just one final position, its last match can be shifted to the matching final position in the other input without changing its length or order. Thus an optimal longest retained sequence ends at both final positions. Retaining both reduces to the two shorter prefixes with no deletion cost.

Induction on i+j proves the recurrence. Each recursive transition decreases that sum, proving termination separately. A row-major table follows the same dependency order without recursive frames.

## Work sea against eat

|Left prefix / right prefix|Empty|e|ea|eat|
|---|---|---|---|---|
|Empty|0|1|2|3|
|s|1|2|3|4|
|se|2|1|2|3|
|sea|3|2|1|2|

At se/e, the final e matches so the value is D(1,0)=1. At sea/ea, a matches so the value is D(2,1)=1. At sea/eat, a differs from t, so take one plus min(3,1)=2. Deleting t leads to sea/ea, then retaining a and e reaches s/empty and deletes s.

The [table implementation and reconstruction](../05-strings/src/main/java/atlas/strings/StringTransformation.java) return operations=2 and retained=ea. On a mismatch, the reconstruction follows a neighbor whose cost is one smaller. On a match, it takes the diagonal and records that unit. Every step decreases i+j. Any unconsumed prefix is deleted. The resulting units appear in both inputs in their original order.

## Relate the cost to LCS, without changing the allowed operations

If a common retained sequence has length k, exactly m-k units are deleted from the left and n-k from the right. Minimising m+n-2k is therefore equivalent to maximising k. This gives the independent formula m+n-2*LCS(left,right). It does not allow replacing a mismatched pair in one step. For a and b, deletion-only cost is two, while unit-cost replacement distance would be one.

The [earlier LCS lesson](../05-strings/notes/14-longest-common-subsequence.md) provides another perspective. This source row teaches the transformation contract and deletion transitions. It does not mark the later Edit Distance row complete.

## Storage and exact units

The full table has (m+1)(n+1) int cells and O(mn+m+n) time including boundaries. Reconstruction adds O(m+n) traversal time and O(min(m,n)) temporary/output units. A count-only rolling row needs O(min(m,n)+1) words and O(mn+m+n) time; for nonempty inputs this is O(mn). The library accepts empty strings and at most 500 UTF16 units each. Nulls and larger inputs are rejected. A direct baseline with total length at most eighteen exposes the branching before the repeated prefix pairs are removed.

The library counts UTF16 units. Deleting a surrogate half can produce an unpaired surrogate, which is allowed by this narrow unit contract. It does not claim to edit user-visible characters safely. The official problem uses only lowercase English letters and so does not face this distinction. Tests include reversed surrogate halves to catch accidental unit reordering during reconstruction.

Use the [comparison](../comparisons/string-transformation-matching-vs-dp.md) to decide whether a transformation is a reachability problem or an optimisation over competing prefix choices. The [practice guide](../problem-sets/string-transformation-practice.md) links the verified statement and isolated judge.


## Template implementation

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

The deletionDomain helper rejects null inputs and lengths above 500 UTF16 units. Empty input is allowed. The shorter input is put on the row dimension. Save the old above value before overwriting it, because the next column needs it as its diagonal. This count-only template does not retain a reconstruction table.
