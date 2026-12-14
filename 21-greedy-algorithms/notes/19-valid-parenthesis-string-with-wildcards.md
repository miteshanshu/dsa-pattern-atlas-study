# 19. Valid Parenthesis String With Wildcards

## The problem in one line

A string of brackets and stars is valid if some reading of the stars, each one an opening bracket, a closing bracket or nothing, makes the brackets balance.

## The two readings

A wildcard is not a choice to make now, it is a range of choices still open. So the reading keeps two numbers: the smallest and the largest count of brackets that could still be open after the characters read so far. An opening bracket raises both, a closing bracket lowers both and never goes below zero on the small side, and a wildcard lowers the small side and raises the large side, because it can close or open.

Two things can go wrong, and each has its own test. If the large count ever drops below zero, then even reading every wildcard as an opening bracket leaves a closing bracket with nothing to close, so no reading works. If the small count is above zero at the end, then even reading every wildcard as a closing bracket leaves an opening bracket open, so no reading works. Every count between the two is reachable, which is what lets a range stand in for the whole set of possibilities.

The second reading keeps those possibilities as a set rather than a range, and a third reads the string once from each end with a plain counter. They reach the same verdict, which is the point of the row: the range is a compression of a set that never has holes in it.

## On the lesson runs

The lesson is `(*)`. The range runs 1 to 1 after the opening bracket, then 0 to 2 after the star, then 0 to 1 after the closing bracket, so the small side reaches zero and the string balances. The star is read as a closing bracket there.

`(*))` balances too, and its range shows the star being read as an opening bracket without the reading having to decide: the counts run 1 to 1, then 0 to 2, then 0 to 1, then 0 to 0.

`(*` balances with the star as a closing bracket, and `**` balances with both stars read as nothing.

`)` fails at once, because the large count goes to minus one on the first character.

`((*` fails at the end, because the small count is still one after the last character, so the star cannot close both openings.

Two hundred random strings over brackets and stars agree with the search that tries every reading of every star, and the two-pass counter reading agrees on the same two hundred.

## The code

The range reading, which is the one the row is built around:

```java
    /** True when some reading of the wildcards makes the string valid, from the range of open counts. */
    public static boolean checkValid(String s) {
        int low = 0;
        int high = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                low++;
                high++;
            } else if (c == ')') {
                low = Math.max(0, low - 1);
                high--;
            } else {
                low = Math.max(0, low - 1);
                high++;
            }
            if (high < 0) {
                return false;
            }
        }
        return low == 0;
    }
```

## What it costs

One pass over the characters and two counters, so the time is linear in the length of the string and the extra space is constant. The set reading costs time proportional to the length times the number of reachable counts, and the search costs three to the number of stars.

## Where to read next

- [Why a range is enough](../explanations/vpw-range.md)
- [The set reading and the two-pass reading](../explanations/vpw-reachable.md)
- [The readings side by side](../comparisons/vpw-forms.md)
- [The ledger](../worked-examples/vpw-ledger.md)
- [Practice](../problem-sets/vpw-practice.md)
- [Greedy min-max balance](../../patterns/greedy-min-max-balance.md), the guide for this reading
- [Chapter 21](../README.md)

![Diagram: valid parenthesis string with wildcards](../diagrams/19-valid-parenthesis-string-with-wildcards.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read a bracket or a star] --> B[Track the smallest and largest open counts]
    B --> C[An open raises both ends]
    C --> D[A close lowers both ends]
    D --> E[A star widens the range]
    E --> F[The largest below zero fails]
    F --> G[The smallest at the end decides]
```

</details>
