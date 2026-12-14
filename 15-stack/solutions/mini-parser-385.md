[Stack](../README.md) | [Repository root](../../README.md)

# 385 Mini Parser

## What the problem asks

A string that serializes a nested list, with brackets for a list, commas between elements, and integers that may be negative, and the answer is the deserialized structure. The official statement is at https://leetcode.com/problems/mini-parser/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

An opening bracket starts a new list, and a closing bracket ends the one that is open, so the open lists form a stack and the newest one is always the one receiving elements.

</details>

<details>
<summary>Hint two</summary>

Digits accumulate into a number, a minus sign sets the sign, and the number is only committed when a comma or a closing bracket ends it, because a number can be several digits long.

</details>

<details>
<summary>Hint three</summary>

A bare number is not inside any bracket, so it never gets a frame: it is the whole answer, which is why the number left over at the end becomes the result.

</details>

## The solution

One pass with a stack of lists and one number buffer.

```java
    public static NestedInt deserialize(String s) {
        Deque<NestedInt> stack = new ArrayDeque<>();
        NestedInt root = null;
        long number = 0;
        int sign = 1;
        boolean has = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '[') {
                NestedInt frame = new NestedInt();
                if (stack.isEmpty()) {
                    root = frame;
                } else {
                    stack.peek().add(frame);
                }
                stack.push(frame);
            } else if (c == ']') {
                if (has) {
                    stack.peek().add(new NestedInt((int) (sign * number)));
                    has = false;
                    number = 0;
                    sign = 1;
                }
                stack.pop();
            } else if (c == ',') {
                if (has) {
                    stack.peek().add(new NestedInt((int) (sign * number)));
                    has = false;
                    number = 0;
                    sign = 1;
                }
            } else if (c == '-') {
                sign = -1;
            } else {
                number = number * 10 + (c - '0');
                has = true;
            }
        }
        if (has) {
            root = new NestedInt((int) (sign * number));
        }
        return root;
    }
```

The root is recorded when the first bracket is read, and the final number is turned into a single integer element when the string ends with a number instead of a bracket.

## Complexity

One pass over the characters, so the time is the length of the string and the space is the nesting depth.

## Where it goes wrong

- Committing the number on every digit, which splits a multi digit value into several elements.
- Forgetting the minus sign, which turns every negative value positive.
- Adding the first list to itself instead of recording it as the root.
- Dropping the number before a closing bracket, which loses the last element of a list.
- Popping a frame that was never pushed, which fails on a bare number.

![Diagram: A frame per open bracket](../diagrams/ost-solution-385.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A bracket opens a frame"]
 A --> B["Digits build a number"]
 B --> C["A closer pops the frame"]
```

</details>

