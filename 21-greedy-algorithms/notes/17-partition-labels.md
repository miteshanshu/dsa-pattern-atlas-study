# 17. Partition Labels

## The problem in one line

Split a string into as many parts as possible so that no character appears in two different parts.

## The two readings

A part can only end where every character inside it has had its last occurrence. So one pass records the last index of every character, and a second pass carries the furthest last index seen so far. The part ends exactly when the current index reaches that furthest index, because cutting earlier would leave a character that comes back later, and cutting later would only merge two parts that could have been separate.

The second reading closes each part from its first character. It looks up where that character last occurs, then walks forward extending the end for every character it meets until nothing inside reaches past the end. That is the same rule read as a closure rather than as a running maximum, and it explains why the cut is forced: the part grows until it contains the whole reach of everything it has swallowed.

## On the lesson runs

The lesson is ababcbacadefegdehijhklij, which parts into 9, 7 and 8. The first part runs to the last a, which is past the last b and the last c, so it closes at index 8; the next runs to the last e; the rest is the third part. All three readings print the same three sizes.

A single letter is one part. Four copies of one letter are one part of four, because the letter comes back to the end. Three letters that never return part into three of one each.

The case that shows the stretch is abac: the a returns at index 2, so the first part is three long and the c stands alone.

The other case is eccbbbbdec, where the e at the start returns at the very end, so the whole string is one part of ten.

Two hundred random words agree with the exhaustive search over every set of cuts, and a hundred letters built as twenty blocks of five part into twenty pieces.

## The code

The furthest-last-index reading, which is the one the row is built around:

```java
    /** The sizes of the parts, in order, from the furthest-last-index scan. */
    public static List<Integer> partition(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        List<Integer> sizes = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, last[s.charAt(i) - 'a']);
            if (i == end) {
                sizes.add(end - start + 1);
                start = end + 1;
            }
        }
        return sizes;
    }
```

## What it costs

Two passes over the string and one array of twenty-six counters, so the time is linear in the length and the extra space is constant apart from the list of sizes.

## Where to read next

- [Why the cut is forced](../explanations/plb-last-occurrence.md)
- [The closure reading](../explanations/plb-closure.md)
- [The readings side by side](../comparisons/plb-forms.md)
- [The ledger](../worked-examples/plb-ledger.md)
- [Practice](../problem-sets/plb-practice.md)
- [Last occurrence tracking](../../patterns/last-occurrence-tracking.md), the guide for this reading
- [Chapter 21](../README.md)

![Diagram: partition labels](../diagrams/17-partition-labels.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Record the last index of every character] --> B[Walk the string once more]
    B --> C[Carry the furthest last index]
    C --> D[Cut when the index reaches it]
    D --> E[Every part is as small as it can be]
```

</details>
