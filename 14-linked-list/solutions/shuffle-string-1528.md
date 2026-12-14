[Linked List](../README.md) | [Repository root](../../README.md)

# 1528 Shuffle String

## What the problem asks

A string of lowercase letters comes with an array of the same length, and the array is a permutation: the value at position i is the position where the character at position i belongs. The answer is the string rebuilt in that order. The official statement is at https://leetcode.com/problems/shuffle-string/ and the method name restoreString is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Every character already knows where it goes, so the answer can be written one position at a time.

</details>

<details>
<summary>Hint two</summary>

Read the character at position i and write it into the answer at the position the index array names for i.

</details>

<details>
<summary>Hint three</summary>

Write into a new array rather than into the input string, because the indices move characters in both directions and an in place write would overwrite a character that has not been read yet.

</details>

## The approach

One pass reads each character and writes it into the answer at the position its index names. Because the indices are a permutation, every position of the answer is written exactly once and none is left empty, so no second pass is needed to check the result.

![Diagram: Each index names a slot](../diagrams/kg-solution-1528.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read each character"]
 A --> B["Its index names a slot"]
 B --> C["Write it there"]
 C --> D["Every slot filled once"]
```

</details>

## The code

```java
class Solution {
    public String restoreString(String s, int[] indices) {
        char[] out = new char[s.length()];
        for (int i = 0; i < s.length(); i++) {
            out[indices[i]] = s.charAt(i);
        }
        return new String(out);
    }
}
```

## Cost

One pass over the string, so the time is linear in its length, and the answer array is the only extra space. The official constraint is at most a hundred characters, with the indices a permutation of the same length.

## What the tests check

Both official examples, the identity order, a reversed order, a check that every character lands at the position its index names, and two hundred random strings with random permutations against a reference that writes by index.

## Where it fits the row

This is the row's rewiring with the boundary taken out. In the row, a node's new place is decided by where its group ends; here, a character's new place is decided by the index that travels with it. The write is the same single write per element, and the reason the route is safe is the same reason the row's join is safe: nothing is written until the destination is known, and no destination is written twice.
