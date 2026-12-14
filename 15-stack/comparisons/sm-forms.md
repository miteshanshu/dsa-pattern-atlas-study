[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to keep what is open

## The same question, three records

The pass is the same in all three forms: read one character, push on an opener, decide on a closer. What differs is what the stack holds, and each choice buys something the others do not.

![Diagram: Three ways to keep it](../diagrams/sm-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to keep it"]
 A --> B["A stack of characters"]
 B --> C["A stack of indices"]
 C --> D["A counter for one type"]
 D --> E["The pairs need the indices"]
```

</details>

## A stack of characters

The stack holds the opener characters themselves. A closer compares itself with the top and pops on a match.

- It answers the balance question in full, for any number of bracket types.
- It cannot report where the pairs are, because a character does not say which position it came from.
- Two identical openers are indistinguishable, which is fine for balance and useless for nesting.

## A stack of indices

The stack holds the position of each opener, and the character is read from the string when it is needed.

- It answers the balance question and hands back the matched pairs.
- The pairs are what the rest of the chapter builds on: nesting, depth and the score in this row's first practice problem.
- It costs the same as the characters, since an int and a char are both one slot.

The compiled matcher uses this form, and the row's lesson prints the pairs it produced.

## A counter for one type

With a single bracket type there is nothing to match but the count, so one int is enough: add one on an opener, subtract one on a closer, fail if it goes negative, and balance when it ends at zero.

- It uses constant memory rather than memory proportional to the depth.
- It is correct only while every closer has the same partner, so it is wrong the moment a second bracket type appears.
- It cannot report pairs, and it cannot tell a wrong order from a right one.

## How to choose

- Use the counter when the alphabet has one bracket type and only the answer yes or no is needed.
- Use a stack of characters when there are several types and only the answer is needed.
- Use a stack of indices when the pairs or the depth are needed, which is most of this chapter.
- Never use a counter for several types. It answers a different question, and it answers it wrongly.
