[Stack](../README.md) | [Repository root](../../README.md)

# 2390 Removing Stars From a String

## What the problem asks

A string of lowercase letters and stars. In one operation a star and the closest letter to its left are both removed, and the answer is the string left after every star has been used. The input is promised to make every star possible, so no star is ever left without a letter. The official statement is at https://leetcode.com/problems/removing-stars-from-a-string/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The letter a star removes is the closest one to its left, which is the most recent letter that has not already been removed.

</details>

<details>
<summary>Hint two</summary>

The most recent letter that has not been removed is the top of a stack of the letters kept so far, so the star is a pop and the letter is a push.

</details>

<details>
<summary>Hint three</summary>

One pass is enough: push every letter, pop on every star, and the stack at the end is the answer in order from the bottom to the top.

</details>

## The solution

The stack is a builder of characters, which is a stack whose top is its last character. A letter is appended, which is a push. A star removes the last character, which is a pop.

```java
    public static String removeStars(String s) {
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '*') {
                kept.deleteCharAt(kept.length() - 1);
            } else {
                kept.append(c);
            }
        }
        return kept.toString();
    }
```

Nothing is ever moved to make room, so the pop is at the end of the builder and costs constant time. The order of the letters is never disturbed, which is why the answer needs no sorting and no second pass.

![Diagram: A letter pushes and a star pops](../diagrams/ls-solution-2390.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk the string once"]
 A --> B["A letter is pushed"]
 B --> C["A star pops the top"]
 C --> D["Join what is left"]
```

</details>

## Complexity

One pass over the string, with one push or one pop per character, so the time is the length of the string. The space is the letters still held, which is at most the length of the string and is smaller whenever stars remove letters.

## Where it goes wrong

- Removing the first letter to the left of the star in the original string rather than the closest surviving one, which is wrong after an earlier removal.
- Building the answer by scanning leftwards for each star, which is quadratic on a string of letters followed by stars.
- Popping without checking the size when the input is not promised to be possible, which is the empty case this row warns about.
- Treating the star as a character to keep, which leaves stars in the answer.
- Reversing the builder at the end, which answers the letters backwards.
