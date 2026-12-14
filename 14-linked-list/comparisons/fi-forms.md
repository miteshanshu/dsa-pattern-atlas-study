[Linked List](../README.md) | [Repository root](../../README.md)

# Two routes and their costs

## The measured numbers

On seven nodes and five nodes sharing a tail of three, with the join at the node holding seven, the demo prints these numbers and the tests assert them.

- Alignment: eighteen moves, three comparisons, no switches.
- Switching: eighteen moves, eleven comparisons, two switches.

Both answer the node holding seven.

![Diagram: The two routes side by side](../diagrams/fi-compare.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Alignment: two counts then a walk"]
 A --> B["Switching: no count at all"]
 B --> C["Equal lengths favour switching"]
 C --> D["Unequal lengths cost it comparisons"]
```

</details>

## Equal lengths change the answer

Two chains of four nodes each, sharing a tail of two, take twelve moves and three comparisons by alignment and four moves and three comparisons by switching.

The reason is simple. Alignment always pays for the two counts, even when there is no difference to remove. Switching pays only for the walk, and when the lengths are equal the walk is short.

## Unequal lengths favour alignment in comparisons

On the lesson chains switching costs eight more comparisons than alignment, because each pointer walks the private part of both chains.

Both routes still cost the same moves there, which is the point that is easy to get wrong: switching saves the length pass, not the walking.

## Choosing between them

- Use switching when the lengths are unknown and no second pass is possible, or when the chains are known to be the same length.
- Use alignment when the chains are long, the difference is large, and the lengths are cheap to take.
- Use neither on a chain that can loop.
- Never compare values where the question is about shared nodes.

## What both routes share

Both are linear in the total length, both need constant extra space, and both answer by node identity. The comparison is about where the constant is spent, not about a different complexity class.
