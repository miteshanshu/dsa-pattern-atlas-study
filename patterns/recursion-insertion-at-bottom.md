[Patterns](../README.md) | [Repository root](../README.md)

# Recursion + Insertion at Bottom

## Central idea and why it works

A stack reaches its top and nothing else, so any operation on the bottom has to move everything above it out of the way. With no second structure allowed, the place to keep those values is the recursion: each call holds one value in its own frame while the call below it works on the rest.

Insertion at the bottom is the primitive. Lift the top off, insert the value at the bottom of what remains, then put the lifted value back. When the stack is empty the value is pushed, which is the bottom by definition.

Reversal is built from that primitive. Remove the top, reverse the rest, then insert the removed value at the bottom of the reversed remainder. The value that was on top ends up underneath everything else, and the recursion does the same for the rest.

The rules:

- Give every call a base case on the empty stack, and let it return without touching anything.
- Lift before inserting, and push back after, so the values already in the stack keep their order.
- Insert after the recursive call, never before, or the values land in the wrong order.
- Count a placement only when the value lands on an empty stack, which is once per value.

## Complexity and when to choose it

A single insertion costs one pop and one push per value above the bottom, so it is linear in the height, and a reversal costs the sum of those heights, which is quadratic. The depth of the recursion is the height of the stack, which is the real limit: a stack of a hundred values needs a hundred frames.

Choose it when the question forbids a second structure, when the insertion at the bottom is wanted in its own right, or when the same idea is used to sort or to build a nested order. Choose a list or a deque when extra space is allowed, because both reverse in linear time.

## Template implementation

The row's engine: the insertion that lifts the top, recurses, and puts the top back.

```java
    public void insertAtBottom(int value) {
        depth++;
        deepest = Math.max(deepest, depth);
        if (values.isEmpty()) {
            pushInternal(value);
            placements++;
            depth--;
            return;
        }
        int top = popInternal();
        pops++;
        insertAtBottom(value);
        pushInternal(top);
        depth--;
    }
```

## Where it goes wrong

- Inserting before the recursive call, which puts the value above the values it should sit under.
- Pushing the lifted values back in the order they were lifted, which reverses the stack on the way out.
- Forgetting the base case, which recurses until the stack overflows.
- Treating an empty stack as an error inside `reverse`, when it is the case that ends the recursion.
- Assuming the depth is bounded by something other than the height of the stack.

![Diagram: the pattern in four steps](diagrams/recursion-insertion-at-bottom.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A stack only reaches its top"]
 A --> B["Recursion holds the rest"]
 B --> C["Insert the value at the bottom"]
 C --> D["Unwind to rebuild"]
```

</details>
