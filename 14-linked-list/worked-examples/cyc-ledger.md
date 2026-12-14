[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one looped chain

## The chain

The chain holds three, one, four, one, five, and its last node points back at the second node. Its size is five and the loop holds four nodes. The chain is rebuilt before each call, because a call that walked it would otherwise start from wherever the last one stopped.

## The detection walk

Both references start on the three, the chain's first node. Round one: the tortoise steps to the one and the hare steps twice, to the four. Round two: the tortoise steps to the four and the hare steps from the four to the second one and then to the five. Round three: the tortoise steps to the second one, which is a different node from the first one even though both hold a one, and the hare steps from the five round the loop to the one and then to the four. Round four: the tortoise steps to the five and the hare steps from the four to the second one and then to the five. Both stand on the five, and the walk stops with a positive answer.

Four tortoise steps and eight hare steps, which is what the demo prints. The two nodes holding a one are worth noticing: the walk compares nodes, not values, so the tortoise standing on the second one in round three is not the same event as the hare passing the first one in round one.

The straight chain prints two tortoise steps, four hare steps and five tests for a negative answer, because the hare leaves the chain at that point and the test stops it before any reference is followed past the end.

![Diagram: The ledger](../diagrams/cyc-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Chain three, one, four, one, five"]
 A --> B["Loop at one: four tortoise steps"]
 B --> C["Eight hare steps"]
 C --> D["Meeting after five tests"]
 D --> E["Start is the one"]
 E --> F["Length is four"]
```

</details>

## The start and the length

The meeting node is inside the loop but it is not the loop's first node. Putting one reference back at the head and walking both one step at a time brings them together on the one, which is the second node of the chain and the first node of the loop. The printed count for that call is five tortoise steps and nine hare steps, counting both phases.

Standing on the meeting node and walking round until it comes back counts four nodes. That is the loop, and it is one node shorter than the chain, because the chain's first node is not part of it. The demo prints the same pair of answers for a loop placed at each of the five positions: the loop's first value and its length are three and five at the head, one and four at the second node, four and three at the third, one and two at the fourth, and five and one at the last.

## The three practice problems

The same walk answers two of them in disguise. On 202 the successor is the sum of the squares of the digits, and the walk stops when the number one comes back or a number repeats. On 565 the successor is the array itself, index to value, and every chain of indices closes into a loop. On 645 the walk is not needed at all: the values are used as seats, and the sign of a seat tells you it has been taken.
