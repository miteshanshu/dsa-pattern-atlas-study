[Stack](../README.md) | [Repository root](../../README.md)

# 2296. Design a Text Editor

## What the problem asks

A text editor starts empty with the cursor at the left end. Four operations are supported: add text at the cursor, delete up to `k` characters to the left of the cursor, move the cursor left by `k` characters, and move the cursor right by `k` characters. Both cursor moves return the last ten characters to the left of the cursor, or everything to the left if there are fewer.

The official contract is at https://leetcode.com/problems/design-a-text-editor/ and the examples run `leetcode`, a delete of four, `practice`, then cursor moves of three right, eight left, a delete of ten, two left and six right, answering `etpractice`, `leet`, `practi` in turn with deletes of four and four.

## Three hints, in order

- The text left of the cursor and the text right of it are two stacks, and the cursor sits between them.
- A cursor move is a transfer of one character from one stack to the other, repeated `k` times or until the source is empty.
- A delete is a pop of the left stack, and the answer is the last ten characters of the left stack read from its top.

## The solution

```java
    public void addText(String text) {
        for (int i = 0; i < text.length(); i++) {
            left.push(text.charAt(i));
        }
    }

    public int deleteText(int k) {
        int removed = 0;
        while (k > 0 && !left.isEmpty()) {
            left.pop();
            removed++;
            k--;
        }
        return removed;
    }

    public String cursorLeft(int k) {
        while (k > 0 && !left.isEmpty()) {
            right.push(left.pop());
            k--;
        }
        return lastTen();
    }

    public String cursorRight(int k) {
        while (k > 0 && !right.isEmpty()) {
            left.push(right.pop());
            k--;
        }
        return lastTen();
    }
```

`lastTen` reads ten characters off the left stack, records them, and pushes them back in the same order, so the answer is produced without disturbing the text.

```java
    private String lastTen() {
        StringBuilder out = new StringBuilder();
        int take = Math.min(10, left.size());
        Character[] tail = new Character[take];
        for (int i = 0; i < take; i++) {
            tail[i] = left.pop();
        }
        for (int i = take - 1; i >= 0; i--) {
            out.append(tail[i]);
            left.push(tail[i]);
        }
        return out.toString();
    }
```

## Complexity

Each character crosses from one stack to the other at most once per cursor move, so a move of `k` is `k` transfers and a delete of `k` is `k` pops. The text is stored once, one character per stack entry, so the space is linear in the text.

## Where it goes wrong

- Deleting from both stacks, which removes text that is ahead of the cursor.
- Building the last-ten answer by reading the left stack from its bottom, which reverses the characters.
- Moving the cursor without checking the source stack, which throws on a move past either end.
- Counting a delete of more characters than exist as the number asked for, when the answer is how many were actually removed.


![Diagram: text kept on both sides of the cursor](../diagrams/hs-solution-2296.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep text left of the cursor"]
 A --> B["Keep text right of it"]
 B --> C["A move shifts one character"]
 C --> D["A delete takes from the left"]
```

</details>
