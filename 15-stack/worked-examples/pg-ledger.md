[Stack](../README.md) | [Repository root](../../README.md)

# The lesson array, position by position

## The script

Eight values: two, five, one, six, three, eight, four, seven. Each is read once, and the stack holds the positions still able to answer a later value.

## One position at a time

- Two, position zero. The stack is empty, so nothing is answered. Push zero. Stack from the bottom: two.
- Five, position one. Two is not greater than five, so two is popped and answers nothing. The stack is empty, so nothing is answered. Push one. Stack: five.
- One, position two. Five is greater, so one is answered with position one. Push two. Stack: five, one.
- Six, position three. One is popped, then five is popped, and neither is greater. The stack is empty. Push three. Stack: six.
- Three, position four. Six is greater, so three is answered with position three. Push four. Stack: six, three.
- Eight, position five. Three is popped, then six is popped. The stack is empty. Push five. Stack: eight.
- Four, position six. Eight is greater, so four is answered with position five. Push six. Stack: eight, four.
- Seven, position seven. Four is popped, then eight is greater, so seven is answered with position five. Push seven. Stack: eight, seven.

## What the ledger shows

- Eight pushes, one per position.
- Six pops, at positions one, three, five and seven.
- Two positions left waiting, five and seven, which are the eight and the seven, the only values nothing to their right exceeds.
- The answers are none, none, one, none, three, none, five and five.

The two pops at position five are the case worth noticing: one arrival cleared three and six, and it answered neither of them, because being popped is not the same as being answered.

## Where the counts come from

The pushes are the length, because every position is pushed. The pops are the positions that meet a greater value later, which is six of the eight. The two left are the ones nothing greater follows.

The direct scan reads fourteen pairs: position zero none, position one one, position two one, position three three, position four one, position five five, position six one, and position seven two. The stack reads eight, which is the length and no more.

![Diagram: Eight values](../diagrams/pg-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight values"]
 A --> B["Eight pushes"]
 B --> C["Six pops"]
 C --> D["Two left waiting"]
```

</details>

