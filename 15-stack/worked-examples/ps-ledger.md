[Stack](../README.md) | [Repository root](../../README.md)

# The lesson array, position by position

## The script

Eight values: six, two, seven, four, one, five, three, eight. Each is read once, and the stack holds the candidates in increasing order of value.

## One position at a time

- Six, position zero. The stack is empty, so nothing is answered. Push zero. Stack from the bottom: six.
- Two, position one. Six is not smaller than two, so six is popped and answers nothing. The stack is empty. Push one. Stack: two.
- Seven, position two. Two is smaller, so seven is answered with position one. Push two. Stack: two, seven.
- Four, position three. Seven is popped, then two is smaller, so four is answered with position one. Push three. Stack: two, four.
- One, position four. Four is popped, then two is popped. The stack is empty. Push four. Stack: one.
- Five, position five. One is smaller, so five is answered with position four. Push five. Stack: one, five.
- Three, position six. Five is popped, then one is smaller, so three is answered with position four. Push six. Stack: one, three.
- Eight, position seven. Three is smaller, so eight is answered with position six. Push seven. Stack: one, three, eight.

## What the ledger shows

- Eight pushes, one per position.
- Five pops, at positions one, three, four and six.
- Three positions left waiting, four, six and seven, which are the one, the three and the eight, the only values nothing smaller follows.
- The answers are none, none, one, one, none, four, four and six.

The two pops at position four are the case worth noticing: the one cleared four and two, and it answered neither of them, because being popped is not the same as being answered.

## Where the counts come from

The pushes are the length, because every position is pushed. The pops are the positions that meet a smaller value later, which is five of the eight. The three left are the ones nothing smaller follows.

The direct scan reads twelve pairs: position zero none, position one one, position two one, position three two, position four four, position five one, position six two, and position seven one. The stack reads eight, which is the length and no more.

![Diagram: Eight values](../diagrams/ps-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight values"]
 A --> B["Eight pushes"]
 B --> C["Five pops"]
 C --> D["Three left waiting"]
```

</details>

