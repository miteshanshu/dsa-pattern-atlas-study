[Queue](../README.md) | [Repository root](../../README.md)

# 2351. First Letter to Appear Twice

## What the problem asks

A string of lowercase letters is known to contain at least one repeat, and the question is which letter's second occurrence comes first.

The official contract is at https://leetcode.com/problems/first-letter-to-appear-twice/ and its examples answer `c` for `abccbaacz` and `d` for `abcdd`.

## Three hints, in order

- The answer depends on second occurrences, so count letters rather than compare positions.
- A letter's second occurrence is exactly the moment its count becomes two.
- So the first letter whose count reaches two while walking from the left is the answer.

## The solution

```java
    public char repeatedCharacter(String text) {
        int[] counts = new int[26];
        for (int i = 0; i < text.length(); i++) {
            int slot = text.charAt(i) - 'a';
            counts[slot]++;
            if (counts[slot] == 2) {
                return text.charAt(i);
            }
        }
        throw new IllegalArgumentException("no letter appears twice");
    }
```

The walk stops at the first count of two, which is why the letters after it are never read. The refusal at the end covers an input that breaks the stated guarantee.

## What it costs

- One pass over the string, so linear time.
- Twenty-six counters, so constant space.
- No sorting and no position map, because the counts answer the question directly.

## What the tests check

- Both official examples.
- A string of two identical letters and a string where the repeat is the second letter.
- A string with no repeat, which must be refused.


![Diagram: stop at the second](../diagrams/fn-solution-2351.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count each letter"]
 A --> B["Stop at the second"]
 B --> C["Return that letter"]
```

</details>
