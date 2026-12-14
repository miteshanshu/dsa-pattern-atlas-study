[Linked List](../README.md) | [Repository root](../../README.md)

# 917 Reverse Only Letters

## What the problem asks

A string holds letters, digits and punctuation, and the answer reverses the order of the letters while every other character keeps its position. Case is kept: a capital letter stays a capital letter and only moves among the letters. The official statement is at https://leetcode.com/problems/reverse-only-letters/ and the method name reverseOnlyLetters is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Only the letters move, so the answer is the letters read backwards and put back into the letter positions in order.

</details>

<details>
<summary>Hint two</summary>

Two references can walk inwards from the two ends, and each of them can skip whatever is not a letter.

</details>

<details>
<summary>Hint three</summary>

Swap only when both references are standing on letters, then move both inwards by one. If one reference passes the other, the letters have all been placed.

</details>

## The approach

Two references start at the two ends of the string and walk inwards. Each one skips characters that are not letters. When both are on letters, the two are swapped and both move inwards. When they meet or cross, every letter has been placed.

The skipping is what keeps the punctuation still: the references never swap with a non-letter, they only step over it.

![Diagram: Two ends, skipping non-letters](../diagrams/kg-solution-917.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two ends of the string"]
 A --> B["Skip non-letters"]
 B --> C["Swap two letters"]
 C --> D["Close in until they meet"]
```

</details>

## The code

```java
class Solution {
    public String reverseOnlyLetters(String s) {
        char[] letters = s.toCharArray();
        int left = 0;
        int right = letters.length - 1;
        while (left < right) {
            while (left < right && !isLetter(letters[left])) {
                left++;
            }
            while (left < right && !isLetter(letters[right])) {
                right--;
            }
            if (left < right) {
                char swap = letters[left];
                letters[left] = letters[right];
                letters[right] = swap;
                left++;
                right--;
            }
        }
        return new String(letters);
    }

    private boolean isLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }
}
```

## Cost

One pass with two references, so the time is linear in the length of the string and the space is the character array the string is already copied into. The official constraint is at most a hundred characters, and the class counts its swaps: the first official example costs two, because only two letters are involved.

## What the tests check

All three official examples, a string with no letters at all, and two hundred random strings over letters, digits and punctuation against a reference that collects the letters, reverses them and puts them back.

## Where it fits the row

This is the row's idea that a sequence can be reversed in parts chosen by a rule rather than by a count. In the row the rule is "a full group of k"; here the rule is "a letter", and the members are found by skipping rather than by counting. The two references that walk inwards are the same shape as the row's borrowed references, and the swap is the row's single write applied to a pair of positions instead of to a next reference.
