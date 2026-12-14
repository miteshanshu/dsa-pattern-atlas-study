[Stack](../README.md) | [Repository root](../../README.md)

# 1910. Remove All Occurrences of a Substring

## What the problem asks

Two strings are given, `s` and `part`. The leftmost occurrence of `part` is removed from `s`, and the removal is repeated until `part` no longer appears, and the final string is returned.

The official contract is at https://leetcode.com/problems/remove-all-occurrences-of-a-substring/ and the examples are `daabcbaabcbc` with part `abc`, which answers `dab`, and `axxxxyyyyb` with part `xy`, which answers `ab`.

## Three hints, in order

- Removing an occurrence can only create a new one that ends where the removal happened, so a single left-to-right pass can settle everything.
- Keep the letters read so far on a stack, and check the end of the stack after every letter.
- When the top of the stack is exactly `part`, cut it off; the letters before it are untouched.

## The solution

```java
    public static String removeOccurrences(String s, String part) {
        StringBuilder kept = new StringBuilder();
        int need = part.length();
        for (int i = 0; i < s.length(); i++) {
            kept.append(s.charAt(i));
            if (kept.length() >= need && kept.substring(kept.length() - need).equals(part)) {
                kept.setLength(kept.length() - need);
            }
        }
        return kept.toString();
    }
```

The `StringBuilder` is the stack: appending is a push, and shortening the length is a pop of as many characters as the part holds. The length check before the comparison is what keeps the call from asking for a suffix that does not exist yet.

## Complexity

One pass over `s`, with a comparison of at most `part.length()` characters after each letter, so the time is the length of `s` times the length of `part` in the worst case. The space is the kept prefix, which is at most the length of `s`.

## Where it goes wrong

- Removing the leftmost occurrence by rebuilding the string each time, which is quadratic in the number of removals rather than one pass.
- Comparing before there are enough characters kept, which reads a suffix that does not exist.
- Cutting only one character instead of the whole part.
- Stopping after the first removal, which leaves the occurrences that the removal created.

![Diagram: cutting the part off the top of the stack](../diagrams/rs-solution-1910.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Append each letter"]
 A --> B["Compare the end with the part"]
 B --> C["Cut the part off"]
 C --> D["Repeat to the end"]
```

</details>
