[Stack](../README.md) | [Repository root](../../README.md)

# The array and the chain side by side

## The same four operations

Both implementations answer push, pop, peek and size, and both answer them identically. What separates them is where the top lives and what the structure does when it has no room.

- In the array the top is the slot at the size, so a push writes at the size and a pop lowers the size.
- In the chain the top is the head, so a push is a new node in front of the head and a pop moves the head along.
- The array has a capacity and can be full. The chain has no capacity and is never full.
- The array copies everything when it grows. The chain never copies anything.

## On the six operation lesson

A write is one assignment into the array or to a link, and a copy is one element moved during a growth.

- The array makes four writes and one growth, and the growth copies two values. It ends with three values in a block of four.
- The chain makes nine writes, two for each of the four pushes and one for the pop, and holds four nodes.

The array is cheaper here, and the reason is the size of the script rather than the structure: one growth that copies two values is a small price, and the chain's two writes per push are more than the array's one.

## On two hundred operations

A hundred pushes followed by a hundred pops is where the difference in kind shows.

- The array makes a hundred writes, because a push is one write and a pop is none. It copies a hundred and twenty six values across six growths, and it ends holding a capacity of a hundred and twenty eight for a stack that is empty again.
- The chain makes three hundred writes, two per push and one per pop, and holds a hundred nodes, none of which the empty stack can reach.

Neither number is a mistake. The array's writes are the pushes and its copies are the growths; the chain's writes are the pushes and the pops and it has no copies. The array holds capacity it no longer uses and the chain holds nodes it no longer uses, and both are the price of the structure.

## What each cost depends on

- An array push is constant, and the total copying over a sequence of pushes is linear because the block doubles.
- An array pop is constant and touches nothing else.
- A chain push is two writes whatever the size, and a chain pop is one.
- The array's memory is one slot per capacity, whether or not it holds a value there.
- The chain's memory is one node per value ever pushed and not yet popped.

## How to choose

Choose the array unless a copy is a problem. It is smaller per value, it reads in order faster, and its one expensive operation happens rarely enough that doubling keeps the total linear.

Choose the chain when the values must not move, when the block would have to be large, or when the stack's size is unknown and could be very small. The chain is also the answer when a structure has to give back a node to something else, which an array cannot do because it has no nodes.

There is a third option in a library: a deque, which is both. It is the right answer in production and the wrong answer in an interview that asks what is inside one.

![Diagram: Same answers, different costs](../diagrams/st-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two implementations"]
 A --> B["Array stack"]
 B --> C["Linked stack"]
 C --> D["Same answers"]
 D --> E["Different costs"]
```

</details>
