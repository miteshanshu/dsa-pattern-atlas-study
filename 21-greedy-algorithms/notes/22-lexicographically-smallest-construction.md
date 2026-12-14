# 22. Lexicographically Smallest Construction

## The problem in one line

Build the alphabetically smallest string that still satisfies a numeric condition, where every letter is chosen knowing what the rest of the string has to achieve.

## The two readings

A lexicographic greedy takes the smallest next character that still leaves the rest completable. The word that matters is "still": a smaller letter is only useful if the remaining positions can reach whatever the condition demands, so each choice needs a feasibility test as well as a preference.

For the row's problem the condition is a sum. A string of n lowercase letters has a value, the sum of the letter positions, and the task is the smallest string of length n with a given value k. At a position with r positions left after it, the rest can contribute anything from r to twenty-six times r, so a letter of value v is feasible exactly when k minus v lies in that window. The reading takes the smallest v that passes.

The second reading fills from the right. Start with every letter at its smallest, which gives the smallest possible sum, and hand out the remaining value from the right end, twenty-five at a time. The positions on the left keep their smallest letters, which is what makes the string smallest, and the right end absorbs the rest.

The two readings agree because both express the same rule: improve a letter only while the completion stays possible.

## On the lesson runs

The lesson is length 3 with value 27. The feasibility reading takes a for the first position, because the remaining two positions can still reach 26; then a for the second, because the last position can still reach 25; then y, since 25 is left. The result is aay, and the right-to-left reading gives the same string: three a's are worth 3, the remaining 24 goes to the last position as y.

Length 5 with value 5 gives aaaaa, which is the smallest possible sum for that length. Length 2 with value 52 gives zz, which is the largest. One letter takes its own value, so value 26 is z.

Two hundred random cases agree with a search over every string of that length and value.

## The code

The feasibility reading, which is the one the row is built around:

```java
    /** The same string, choosing the smallest feasible letter at each position from the left. */
    public static String numericValueByFeasibility(int n, int k) {
        StringBuilder out = new StringBuilder();
        int rest = k;
        for (int position = 0; position < n; position++) {
            int remaining = n - position - 1;
            int lowest = 1;
            for (int value = lowest; value <= 26; value++) {
                int left = rest - value;
                if (left >= remaining && left <= remaining * 26) {
                    out.append((char) ('a' + value - 1));
                    rest = left;
                    break;
                }
            }
        }
        return out.toString();
    }
```

## What it costs

One pass over the positions and at most twenty-six letters tried at each, so the time is linear in the length with a small constant, and the extra space is the string being built. The right-to-left reading is one pass with no search at all.

## Where to read next

- [The feasible prefix rule](../explanations/lxc-feasible.md)
- [Filling from the right](../explanations/lxc-right-to-left.md)
- [The readings side by side](../comparisons/lxc-forms.md)
- [The ledger](../worked-examples/lxc-ledger.md)
- [Practice](../problem-sets/lxc-practice.md)
- [Lexicographical greedy with a feasible prefix](../../patterns/lexicographical-feasible-prefix.md), the guide this row reuses
- [Chapter 21](../README.md)

![Diagram: lexicographically smallest construction](../diagrams/22-lexicographically-smallest-construction.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Walk the positions from the left] --> B[Try the smallest next letter]
    B --> C[Ask whether the rest can still reach the sum]
    C --> D[Keep the first letter that can]
    D --> E[Carry the remaining sum forward]
```

</details>
