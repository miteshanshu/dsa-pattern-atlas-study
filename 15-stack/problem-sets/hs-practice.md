[Stack](../README.md) | [Repository root](../../README.md)

# Practice: Two Problems That Keep State in Order

## How these were chosen

Both problems are free on LeetCode, neither had been used in either repository, and both keep a current state plus the state around it in the order the operations need.

2296 is the two-stack form with a cursor in the middle, which is the closest thing on the site to this row's browser history. 1656 is the same shape with a pointer that only moves forward, and it is the contrast that shows what the second stack buys.

## 2296. Design a Text Editor

Text is typed at a cursor, deleted to the left of it, and the cursor moves left or right. Every cursor move returns the last ten characters to the left of the cursor.

Keeping the text left of the cursor on one stack and the text right of it on the other makes every operation a transfer or a pop, which is the row's shape with characters instead of pages.

- The official examples answer `etpractice` after moving right three, `leet` after moving left eight, and `practi` after moving right six at the end of the sequence.
- A delete removes characters from the left stack only, so it can never remove text that is ahead of the cursor.

Read the solution: [2296. Design a Text Editor](../solutions/design-a-text-editor-2296.md).

## 1656. Design an Ordered Stream

Values arrive with an id and have to be handed out in id order. A value that arrives early waits until the pointer reaches its id.

A pointer marks the next id the stream owes, and a map holds the values that arrived ahead of it. When an insert lands on the pointer, every waiting value the pointer can now reach is handed out in one answer.

- The official examples answer an empty list for the first insert, then one value, then two values, then empty again, then two more.
- Nothing is ever handed out twice, because the pointer only moves past values it has already returned.

Read the solution: [1656. Design an Ordered Stream](../solutions/design-an-ordered-stream-1656.md).

## How to work them

- Write the two stacks, or the pointer and the map, after every operation before writing any code.
- For 2296, decide what a cursor move does when the side it moves from is empty.
- For 2296, keep the last-ten answer to the left of the cursor only, which is what the problem asks for.
- For 1656, check the case where a value arrives for an id the pointer has already passed.


![Diagram: what each problem practises](../diagrams/hs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2296 keeps text and a cursor"]
 A --> B["1656 keeps waiting values"]
 B --> C["Both are state kept in order"]
```

</details>
