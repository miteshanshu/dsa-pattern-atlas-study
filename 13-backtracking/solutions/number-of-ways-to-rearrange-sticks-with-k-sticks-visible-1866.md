[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1866. Number of Ways to Rearrange Sticks With K Sticks Visible

Hard. Sticks of distinct lengths from one to n are lined up in some order, and a stick is visible when it is taller than every stick in front of it. The question is how many orders leave exactly k sticks visible, modulo one billion and seven.

## The examples

```text
n = 3,  k = 2   ->  3
n = 5,  k = 5   ->  1
n = 20, k = 11  ->  647427950
```

For three sticks the orders that show exactly two are 1 3 2, 2 3 1 and 2 1 3. With five sticks and five visible the only order is one to five in increasing length.

## The solution

A table over sticks and visible sticks. The shortest stick is the one to reason about. If it stands at the very front it is visible, and taking it out leaves the other n minus one sticks to show k minus one visible sticks. If it stands anywhere else, one of the n minus one positions behind another stick, it is hidden, and taking it out leaves the other n minus one sticks to show all k visible sticks.

That gives the table: the row for n sticks and k visible is the row for n minus one sticks and k minus one, plus n minus one times the row for n minus one sticks and k.

This one fits the row weakly. It is a count over a table rather than a search over a graph, and the page says so rather than dressing it up as backtracking. What it shares with the row is the case split at each step, which is the same shape the row's search makes at every vertex: take one element out, ask where it can go, and add up what each case leaves.

## What it costs

The table has n rows and k columns, and the statement keeps both at a thousand, so the work is about a million cells and the memory is the same. Only two rows are needed if the table is rolled, which is the version worth writing after the plain one.

## How it relates to the row

The row counts nothing; it answers whether a colouring exists. This problem counts arrangements, and the honest relation is that both split a case by where one chosen element goes. The row's search does the same at every vertex: place the colour, then look at what is left.

![Diagram: Counting visible sticks](../diagrams/graph-backtracking-solution-1866.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Shortest stick"] --> B["At the front: it is visible"]
 B --> C["Elsewhere: hidden, n minus one places"]
 C --> D["Add the two counts"]

```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

Reason about the shortest stick, not the tallest. The shortest stick is visible only when it stands at the very front of the line.

</details>

<details>
<summary>Hint 2</summary>

If the shortest stick stands at the front it is visible, and the rest of the line is the same question with one fewer stick and one fewer visible stick.

</details>

<details>
<summary>Hint 3</summary>

Otherwise the shortest stick stands behind one of the other n minus one sticks, where it is hidden, and the rest of the line is the same question with one fewer stick and the same number visible. Add the two counts.

</details>

## The accepted source

```java
class Solution {
    private static final int MOD = 1_000_000_007;

    public int rearrangeSticks(int n, int k) {
        if (k < 1 || k > n) {
            return 0;
        }
        long[][] ways = new long[n + 1][k + 1];
        ways[0][0] = 1;
        for (int sticks = 1; sticks <= n; sticks++) {
            int reach = Math.min(sticks, k);
            for (int visible = 1; visible <= reach; visible++) {
                long hidden = (sticks - 1) * ways[sticks - 1][visible] % MOD;
                long standing = ways[sticks - 1][visible - 1];
                ways[sticks][visible] = (hidden + standing) % MOD;
            }
        }
        return (int) ways[n][k];
    }
}
```

The same class is kept in the chapter at [native/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/VisibleCount.java](../native/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/VisibleCount.java), and the judge adapter is [judge/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/Solution.java](../judge/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/Solution.java).
