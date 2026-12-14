[Linked List](../README.md) | [Repository root](../../README.md)

# One removal, call by call

## The lesson chain

The chain is one through nine and the third node from the end is dropped, so n is three and the answer must be one, two, three, four, five, six, eight, nine. The node dropped is the seven.

![Diagram: The ledger of the lesson chain](../diagrams/rn-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Nine nodes, remove the third from the end"]
 A --> B["Two pass: 15 moves, 2 passes"]
 B --> C["Gap: 16 moves, 1 pass"]
 C --> D["Values: 9 moves, 8 writes"]
```

</details>

## The gap route, step by step

The dummy sits in front of the one. The lead starts on the dummy and moves four steps, because n plus one is four: dummy, one, two, three. The lead now names the node with value three.

The trail starts on the dummy. From here both move together:

- Step one: lead four, trail one.
- Step two: lead five, trail two.
- Step three: lead six, trail three.
- Step four: lead seven, trail four.
- Step five: lead eight, trail five.
- Step six: lead nine, trail six.

The lead then moves once more and leaves the chain, and the trail stays on six. Six nodes moved by each pointer is twelve moves, plus the four that set the gap, which is sixteen. The trail's next reference is set to the node after it, which drops the seven and writes once.

The trail's next node was seven, and the node after seven was eight, so the answer is one, two, three, four, five, six, eight, nine.

## The two-pass route on the same chain

The count pass moves nine times and finds a length of nine. The position to drop is length minus n, which is six, so the walk from the dummy stops after six moves on the node with value six. One write drops the seven.

Nine plus six is fifteen moves, and the chain is read from end to end twice.

## The edge rows the demo prints

- Head removal: chain one, two, three with n three, answer two, three, four moves and one write. The lead leaves the chain on the fourth move and the trail never leaves the dummy.
- Tail removal: chain one, two, three, four with n one, answer one, two, three, eight moves and one write.
- Single node: chain seven with n one, empty answer, two moves and one write.
- Duplicates: one, two, one, two, one with n two, answer one, two, one, one, nine moves and one write.

## The two practice problems by hand

Problem 1052 with customers one, zero, one, two, one, one, seven, five and grumpy zero, one, zero, one, zero, one, zero, one and minutes three. The calm minutes give one, one, one, one and one, which is five. The best window of three covers the last three minutes, where the grumpy minutes add seven and five, so the gain is twelve and the answer is sixteen. The demo prints sixteen and six windows.

Problem 2134 with the circular array zero, one, zero, one, one, zero, zero. There are three ones, so the window is three long. The best window holds two ones, so one swap is enough. The demo prints one and seven windows.

## What the numbers mean

The ledger is the row's evidence that the gap is set by counting, not by luck. The same six steps that walk the trail walk the lead, and the gap stays at four the whole way.
