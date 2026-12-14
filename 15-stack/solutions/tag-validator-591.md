[Stack](../README.md) | [Repository root](../../README.md)

# 591 Tag Validator

## What the problem asks

A snippet of tags and CDATA, and the answer is whether it is exactly one valid closed tag, where a tag name is one to nine capital letters, every tag's content is non-empty, and every start tag has a matching end tag in the right order. The official statement is at https://leetcode.com/problems/tag-validator/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Read left to right and keep the open tags on a stack. A start tag pushes its name, and an end tag must match the name on top.

</details>

<details>
<summary>Hint two</summary>

A CDATA block is text, not structure, so skip from its opening marker to its closing marker before looking at any bracket inside it.

</details>

<details>
<summary>Hint three</summary>

A tag whose content is empty is invalid, so remember whether each open tag has seen any content, and check that flag when the tag closes.

</details>

## The solution

One pass with a stack of names and a flag per name.

```java
    public static boolean isValid(String code) {
        if (code.isEmpty() || code.charAt(0) != '<') {
            return false;
        }
        Deque<String> names = new ArrayDeque<>();
        Deque<Boolean> filled = new ArrayDeque<>();
        int i = 0;
        int n = code.length();
        while (i < n) {
            if (i > 0 && names.isEmpty()) {
                return false;
            }
            if (code.startsWith("<![CDATA[", i)) {
                int end = code.indexOf("]]>", i + 9);
                if (end < 0) {
                    return false;
                }
                if (!filled.isEmpty()) {
                    filled.pop();
                    filled.push(true);
                }
                i = end + 3;
            } else if (code.startsWith("</", i)) {
                int end = code.indexOf('>', i + 2);
                if (end < 0) {
                    return false;
                }
                String name = code.substring(i + 2, end);
                if (names.isEmpty() || !names.peek().equals(name) || !filled.peek()) {
                    return false;
                }
                names.pop();
                filled.pop();
                i = end + 1;
            } else if (code.charAt(i) == '<') {
                int end = code.indexOf('>', i + 1);
                if (end < 0) {
                    return false;
                }
                String name = code.substring(i + 1, end);
                if (name.isEmpty() || name.length() > 9) {
                    return false;
                }
                for (int k = 0; k < name.length(); k++) {
                    char c = name.charAt(k);
                    if (c < 'A' || c > 'Z') {
                        return false;
                    }
                }
                if (!filled.isEmpty()) {
                    filled.pop();
                    filled.push(true);
                }
                names.push(name);
                filled.push(false);
                i = end + 1;
            } else {
                if (!filled.isEmpty()) {
                    filled.pop();
                    filled.push(true);
                }
                i++;
            }
        }
        return names.isEmpty();
    }
```

The first check is the root: the code must start with a tag and nothing may follow the tag that closes it, which is why the loop refuses any character after the stack empties.

## Complexity

One pass over the code, with each character examined once and each tag pushed and popped once, so the time is the length of the code and the space is the nesting depth.

## Where it goes wrong

- Accepting code that starts with text instead of a tag.
- Accepting more than one root tag, which the empty-stack check prevents.
- Allowing a lowercase or too long tag name.
- Accepting an empty tag, which the content flag catches.
- Reading the brackets inside a CDATA block as tags.
- Comparing an end tag with the whole stack instead of the top.

![Diagram: A tag opens, a closing must match](../diagrams/dc-solution-591.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A tag opens"]
 A --> B["CDATA is text"]
 B --> C["A closing must match"]
```

</details>

