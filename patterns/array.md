# Array

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/01-stack-implementation.md) | [Root](../README.md)

## Central idea and why it works

An array is one block of slots and a rule that turns an index into a slot. Reading or writing a slot is constant time because the address is arithmetic, and that is the whole reason an array is the first structure anyone reaches for: the k th thing is one step away, not k steps.

The price is that the block has a fixed length. Growing means asking for a larger block and copying every value into it, and a change in the middle means moving everything after the change. A structure built on an array is therefore cheap wherever the work happens at one end and expensive wherever it happens in the middle or at the front.

![Diagram: A block, a size and a doubling](diagrams/array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A block and a size"]
 A --> B["Index arithmetic finds a slot"]
 B --> C["Growth doubles and copies"]
 C --> D["Writes are constant"]
```

</details>

## Recognition and preconditions

Use an array when the number of slots is known, or when the structure only ever adds and removes at one end, or when the values have to be read in order with no gaps.

- The size has to be kept separately from the capacity, or the structure reports values that were never written.
- A growth has to copy exactly the values that exist, which is the size and not the capacity.
- The order of a growth matters: allocate, copy, then replace, or a failed allocation loses the block.
- A removal from the middle costs a shift of everything after it, which is why a queue built on an array needs a circular index rather than a shift.

## Template implementation

The template is the stack's push from this chapter: write at the size, and grow before the write when the block is full.

```java
    public void push(int value) {
        if (size == data.length) {
            grow();
        }
        data[size] = value;
        writes++;
        size++;
    }
```

## Complexity and when to choose it

A read or a write at a known index is constant time. An append at the end is constant until the block fills, and a growth copies every value, so a sequence of appends costs linear work in total even though one append is occasionally expensive. A removal or an insert in the middle is linear in what follows it.

Choose an array when the access pattern is by index, when the structure is small and fixed, or when locality matters and the values are read in order. Choose a chain when the structure changes in the middle and the position is already in hand.

## Where it goes wrong

- Growing after the write instead of before it, which writes past the end of the block.
- Copying the capacity instead of the size during a growth, which copies values that were never written.
- Reporting the capacity as the size, which makes an empty structure look full.
- Removing from the front by shifting, which turns every removal into linear work.
- Growing by a fixed amount rather than by a factor, which turns a sequence of appends into quadratic work.
