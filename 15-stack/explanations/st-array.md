[Stack](../README.md) | [Repository root](../../README.md)

# The array stack, write by write

## One index is the whole structure

An array stack is a block of slots, a size, and one rule: the top is the slot at the size. A push writes at the size and adds one. A pop takes one off the size and reads the slot it left. A peek reads the slot before the size.

That rule means the stack never needs to know where its bottom is, because the bottom is always index zero, and it never needs to know where its top is, because the top is always the size. Two numbers describe the whole structure, and both are constant time to read.

## What a growth does

When the size equals the capacity there is no slot at the size, so the array has to be replaced. The growth asks for a block twice as large, copies every value that exists, and keeps the new block. The order matters: allocate, copy, replace. A growth that replaces the block first and copies afterwards has nothing to copy from.

The copy is the only operation in the array stack whose cost depends on how much is already held, and it is why the counts in this lesson separate writes from copies. A hundred pushes make a hundred writes, because a push is always one write. The same hundred pushes copy a hundred and twenty six values, because the block doubles at two, four, eight, sixteen, thirty two and sixty four and the copies at those six growths are the values held before each one.

Doubling is what makes the total linear. The copies are two, four, eight and so on up to the size before the last growth, and their sum is less than the final capacity. Growing by one slot per push would copy everything on every push, and the total would be quadratic.

![Diagram: The block, the size and the growth](../diagrams/st-array.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An array and a size"]
 A --> B["Push writes at the size"]
 B --> C["Pop lowers the size"]
 C --> D["A full array doubles"]
 D --> E["Growth copies every value"]
```

</details>

## Size is not capacity

The size is how many values the stack holds and the capacity is how many it could hold. Every operation reads the size and none of them reads the capacity except the growth test. A stack of three values in a block of four is full of values and not full of slots, and a structure that reports the capacity as its size claims a value at every empty slot.

The lesson prints both, which is why the array's line ends with a capacity of four for three values. That number is not a cost, it is what the last growth bought.

## What the array does well

A push and a pop are one write each, and the write goes to a slot whose address is arithmetic, so the work is the same whether the stack holds one value or a million. Reading the values from the bottom to the top is a loop over a block, which is the cheapest walk there is.

That is why the array is the default implementation. For a stack of a few thousand values, six growths and a hundred and twenty six copies on the way are not a cost worth avoiding, and the memory is one slot per value rather than one node per value.

## Where the array stops being the answer

The array's weakness is not its speed but its copies. A structure that must never move its values cannot be an array, because a growth moves all of them. A structure that has to change in the middle pays a shift of everything after the change, which for a queue is every removal.

It also cannot be grown without a moment where two blocks exist, which matters when the block is large. The chain version in the next page has neither problem and pays for that with a node per value and two writes per push.

## What the tests check

The tests count the writes, copies and grows on the lesson and on the two hundred operation script, so the numbers on these pages are the numbers the code produces rather than a calculation done by hand. They also check that the capacity doubles at each growth, that the size is separate from the capacity, and that a pop or a peek on an empty stack is refused instead of returning a stale slot.
