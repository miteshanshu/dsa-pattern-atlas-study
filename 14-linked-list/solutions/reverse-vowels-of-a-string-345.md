[Linked List](../README.md) | [Repository root](../../README.md)

# 345 Reverse Vowels of a String

## What the problem asks

A string arrives and the answer is the same string with only its vowels reversed, in both cases. The official statement is at https://leetcode.com/problems/reverse-vowels-of-a-string/ and the method name reverseVowels is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Only ten characters move, so the walk can ignore everything else and look for the next vowel from each end.

</details>

<details>
<summary>Hint two</summary>

Two pointers close in from the two ends. Each one advances past the characters that are not vowels, then the pair is swapped and both move inwards.

</details>

<details>
<summary>Hint three</summary>

The two skips must each be guarded by the same condition as the outer loop, or the pointers cross and the swap moves a character twice.

</details>

## The approach

One pointer on the first character and one on the last. Each pointer skips forward to its next vowel, the two vowels are swapped, and both move inwards. The loop ends when the pointers meet, which leaves the middle character alone whether it is a vowel or not.

![Diagram: Two pointers closing on the vowels](../diagrams/cp-solution-345.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Left and right pointers"]
 A --> B["Skip the non vowels"]
 B --> C["Swap two vowels"]
 C --> D["Meet in the middle"]
```

</details>

## The code

```java
class Solution {
    public String reverseVowels(String s) {
        char[] letters = s.toCharArray();
        int left = 0;
        int right = letters.length - 1;
        while (left < right) {
            while (left < right && !isVowel(letters[left])) {
                left++;
            }
            while (left < right && !isVowel(letters[right])) {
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

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) >= 0;
    }
}
```

## Cost

One pass, so the time is linear in the length and each character is visited at most once by each pointer. The character array is a copy of the string, so the space is linear in the length, which the official constraints allow at up to three hundred thousand characters.

## What the tests check

All three official examples, a string with no vowels, a string that is all vowels, and two hundred random strings against a reference that collects the vowels, reverses them and puts them back.

## Where it fits the row

This is the row's mirror walk with a filter. The row compares the pair it finds and stops at the first mismatch; here the pair is swapped and the walk continues, so the same two ended movement produces a different answer. The counters in the repository's version show two swaps and seven steps on IceCreAm.
