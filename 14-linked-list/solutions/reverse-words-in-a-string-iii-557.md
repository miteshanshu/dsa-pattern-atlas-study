[Linked List](../README.md) | [Repository root](../../README.md)

# 557 Reverse Words in a String III

## What the problem asks

A sentence arrives and the answer reverses the letters of every word while keeping the words in their places and the spaces where they are. The official statement is at https://leetcode.com/problems/reverse-words-in-a-string-iii/ and the method name reverseWords is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The words keep their order, so only the letters inside each word move, and each word can be handled as soon as its end is known.

</details>

<details>
<summary>Hint two</summary>

A word ends at a space, so a walk that remembers where the current word started can reverse it when it meets a space.

</details>

<details>
<summary>Hint three</summary>

The last word has no space after it, so the walk has to go one past the end of the string to close it with the same test.

</details>

## The approach

Walk the characters and remember the start of the current word. When a space is found, or the end of the string is reached, reverse the word between the start and the character before, then move the start past the space.

![Diagram: Reversing each word where it stands](../diagrams/ro-solution-557.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk to the next space"]
 A --> B["Reverse the word behind it"]
 B --> C["Carry on after the space"]
 C --> D["The last word ends the walk"]
```

</details>

## The code

```java
class Solution {
    public String reverseWords(String s) {
        char[] letters = s.toCharArray();
        int start = 0;
        for (int i = 0; i <= letters.length; i++) {
            if (i == letters.length || letters[i] == ' ') {
                reverse(letters, start, i - 1);
                start = i + 1;
            }
        }
        return new String(letters);
    }

    private void reverse(char[] letters, int left, int right) {
        while (left < right) {
            char swap = letters[left];
            letters[left] = letters[right];
            letters[right] = swap;
            left++;
            right--;
        }
    }
}
```

## Cost

Every character is visited once by the walk and once by the reversal of its own word, so the time is linear in the length. The character array is a copy of the string, so the space is linear, which the official constraints allow at up to fifty thousand characters.

## What the tests check

Both official examples, a single word, a sentence whose words are already reversed to check the places are kept, and two hundred random sentences against a reference that reverses each word separately.

## Where it fits the row

This is the row's reversal step applied to one segment at a time, with the segments given rather than found. The row reverses the back half once; here every word is a back half of its own, and the walk that finds the boundaries is the middle walk of the row in miniature.
