[Stack](../README.md) | [Repository root](../../README.md)

# The lesson encoding, one character at a time

## The script

Nine characters: three, bracket, a, bracket, two, bracket, b, c, bracket. The stack holds one frame per open bracket, and each frame is a count and the part that was waiting.

## One character at a time

- Character zero, three. It is a digit, so the count becomes three.
- Character one, the first bracket. Push the count three with an empty part. Inside is empty and the count resets.
- Character two, a. Append to the inside. Inside is a.
- Character three, the second bracket. The count is still zero, because no digit was read since the first bracket. Push it with the part a waiting.
- Characters four and five, b and c. Append both to the inside. Inside is b c.
- Character six, the first closing bracket. Pop the frame, repeat b c twice and append to a, which gives a b c b c.
- Character seven, two. The count becomes two.
- Character eight, the third bracket. Push two with a b c b c waiting, and the inside is empty.
- The remaining characters repeat a three times, and the closing bracket joins it to the waiting part.

## What the ledger shows

- Nine reads, one per character.
- Two pushes, one per real bracket that opened a frame, and two pops, one per closing bracket.
- Nothing left waiting at the end, because every frame was closed.
- The answer a a a b c b c, which is the lesson's decoded string.

## The character worth noticing

The digit three is not consumed when the first bracket opens: it is saved with the frame, so the count can be reused for the next bracket. A parser that reset the count to zero without saving it would repeat the second group zero times.

## Where the counts come from

The reads are the length. The pushes and the pops are the number of brackets, and they are equal for a valid encoding. The waiting count is the pushes minus the pops, which is the number of brackets still open at the end.

![Diagram: Nine characters](../diagrams/dc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Nine characters"]
 A --> B["Two frames"]
 B --> C["Two closings"]
 C --> D["Gives aaabcbc"]
```

</details>

