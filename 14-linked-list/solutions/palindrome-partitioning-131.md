[Linked List](../README.md) | [Repository root](../../README.md)

# 131 Palindrome Partitioning

## What the problem asks

A string arrives and the answer is every way to cut it into pieces that are each a palindrome. The official statement is at https://leetcode.com/problems/palindrome-partitioning/ and the method name partition is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A partition is a list of pieces in order, so the search can build it from the left, one piece at a time.

</details>

<details>
<summary>Hint two</summary>

For a piece starting at a given place, every longer end is a candidate, and only the ends that make a palindrome may be placed.

</details>

<details>
<summary>Hint three</summary>

When a piece is placed, recurse from the character after it, and take the piece back off the list before trying the next end. A piece that reaches the end of the string is a complete answer.

</details>

## The approach

Walk the string from a start position and try every end for the next piece. Check that piece for being a palindrome, and if it is, place it and recurse from the next character. When the start position reaches the end of the string, the pieces on the list are one answer.

![Diagram: Cutting only where a piece mirrors](../diagrams/cp-solution-131.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the first letter"]
 A --> B["Try every end"]
 B --> C["Keep a cut only if it mirrors"]
 C --> D["Recurse on the rest"]
 D --> E["A cut at the end is an answer"]
```

</details>

## The code

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> out = new ArrayList<>();
        collect(s, 0, new ArrayList<>(), out);
        return out;
    }

    private void collect(String s, int start, List<String> sofar, List<List<String>> out) {
        if (start == s.length()) {
            out.add(new ArrayList<>(sofar));
            return;
        }
        for (int end = start + 1; end <= s.length(); end++) {
            if (isPalindrome(s, start, end - 1)) {
                sofar.add(s.substring(start, end));
                collect(s, end, sofar, out);
                sofar.remove(sofar.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
```

## Cost

Every character boundary is either cut or not, so there are two to the power of the length minus one candidate partitions, and the search visits the prefixes of them. The official constraint of at most sixteen characters is what makes that affordable. The recursion is as deep as the number of pieces, and the answers themselves take the rest of the space.

## What the tests check

Both official examples, a string of one repeated letter where every partition is valid, a hundred random strings checked for pieces that are palindromes and for rebuilding the string, and a hundred random strings against a reference that tries every cut mask.

## Where it fits the row

The row's comparison is used as a filter rather than as the answer: a cut is allowed only where the piece is a palindrome. The repository's version counts those checks, seven on aab, which is how the page can state the cost of the filter rather than guess it.
