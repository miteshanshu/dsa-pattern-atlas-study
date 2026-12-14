[Stack](../README.md) | [Repository root](../../README.md)

# The encoded minimum

## The idea

One stack, one extra number. The stack holds ordinary values until a value arrives that is smaller than the current minimum; that value is stored as an encoded entry, and the encoded entry is negative, so it marks the position where the minimum changed.

## The rules

- If the stack is empty, push the value and make it the minimum.
- If the value is not below the minimum, push the value unchanged.
- If the value is below the minimum, push twice the value minus the old minimum, which is negative, and make the value the new minimum.
- A pop reads the entry; when the entry is negative the value being removed is the current minimum, and the old minimum is twice the current minimum minus the entry.
- `top` answers the current minimum when the entry is negative, and the entry otherwise.

## Why the encoding works

The encoded entry stores exactly enough to undo the change: it is the difference between the new minimum and the old one, written so that its sign says a change happened. Nothing else has to be remembered, which is why the second stack is not needed.

## The cost

One entry per value, one peek per query, and one arithmetic step per push and pop. The space is half of the auxiliary form, and the price is that a value has to fit the doubled range, which is worth stating in the code.

![Diagram: one stack with an encoded entry](../diagrams/ms-encoded.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One stack only"]
 A --> B["A new minimum is encoded"]
 B --> C["The entry turns negative"]
 C --> D["Pop recovers the old minimum"]
```

</details>

