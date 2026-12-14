[Linked List](../README.md) | [Repository root](../../README.md)

# Add Two Numbers

## The row and what it asks

This row is the twenty first of the chapter and the fifteenth about moving along a chain. The source maps it to one technique, Digit-by-Digit Addition + Carry, and that is the whole route: walk both chains from their first nodes, add the two digits and the carry, write the last digit of the sum into a new node, pass the rest on as the next carry, and stop when both chains have run out and nothing is left to carry.

The question is two chains holding the digits of two numbers, least significant digit first, and the answer is a chain of the digits of their sum, in the same order. Nothing in either chain changes, and no value is read twice.

What makes the row its own technique is that the work is not a walk along one chain. Two chains are read at the same time, and the thing that ties them together is a single number carried from one column to the next. That number is the whole state of the route.

![Diagram: Two chains read together, one carry between them](../diagrams/21-add-two-numbers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two chains, least first"]
 A --> B["Read one digit each"]
 B --> C["Add digits and carry"]
 C --> D["Write the ones digit"]
 D --> E["Carry the tens"]
 E --> F["Carry out: one more node"]
```

</details>

## Why one digit at a time

The digits arrive in the order a person adds them, which is the order a pencil works in: the ones column first, then the tens, then the hundreds. Each column needs only the two digits in it and the carry out of the column before, so a chain that starts at the ones digit can be added in one walk with nothing held but the carry.

Doing it any other way means turning the numbers round first. Reading the digits into a number and adding the numbers is the shortcut that looks easiest, and it is the one that breaks: a chain of a hundred digits is a number far past what a machine holds, and the row's answer is expected to work for a chain as long as the input allows. So the route never builds the number, it builds the sum digit by digit.

## Why the carry is the state

A column's sum can be as large as nineteen, which is one digit too wide for a single place, so the extra ten is handed to the next column as a carry of one. That carry is the only thing the route has to remember between columns, which is why the loop needs no stack, no array and no second walk.

The carry also decides when the answer is longer than both inputs. A sum of two three digit numbers can be four digits, and that fourth digit is the carry left over after the last column. The loop therefore runs while either chain has a node left, or while a carry is still in hand, and that last condition is what writes the leading one.

## Where the carry comes out

The final carry is the one place the answer grows. On ninety nine plus one the two chains have three digits between them, and the answer has three nodes, the last of them the carry: zero, zero, one. Without the carry condition in the loop that node would never be written and the answer would read as nine.

The row measures the route on three hundred and forty two plus four hundred and sixty five: six moves, six writes and one pass. A move is one digit read off a chain, a write is one value stored in a new node, and the two writes per node are its digit and its link. The [worked example](../worked-examples/at-ledger.md) takes the same sum column by column, and the [comparison page](../comparisons/at-routes.md) sets the loop beside the array route and the recursion.

## The edges

- Both chains empty: there is nothing to add, and the loop writes nothing.
- One chain longer than the other: the missing digits are zeros, so the longer chain is walked to its end with the shorter one already spent.
- A carry after the last column: one more node, and the answer is one digit longer than the longer input.
- Both digits zero and no carry: the answer is a single zero node, not an empty chain.
- A digit outside zero to nine: refused, because the row is about digits and a chain that holds something else is not a number.

## Where it goes wrong

- Stopping when the shorter chain ends, which drops the rest of the longer one.
- Forgetting the carry in the loop condition, which loses the leading digit on a sum that grows.
- Writing the whole sum into the node instead of its last digit, which puts a two digit number where a digit belongs.
- Carrying the wrong part: the carry is the sum divided by ten, not the sum minus ten, or the next column is wrong for sums past nineteen.
- Building the answer in the order the digits are read and then forgetting that the chain already reads least significant first, which returns the sum backwards.
- Adding the numbers as numbers, which works on small examples and fails on a long chain.

## What to read next

- [The carry, column by column](../explanations/at-carry.md) takes the carry on its own and shows why one number is enough state.
- [Unequal chains and the last carry](../explanations/at-align.md) covers the two shapes that break a careless loop.
- [Three routes and their costs](../comparisons/at-routes.md) compares the loop, the array route and the recursion on measured numbers.
- [One sum, column by column](../worked-examples/at-ledger.md) walks three hundred and forty two plus four hundred and sixty five to the node.
- [Practice](../problem-sets/at-practice.md) holds two problems that carry digits without a chain.
- The shared guide [Digit addition and carry](../../patterns/digit-addition-carry.md) writes the technique once for any digit list.
- The earlier lesson [Add Two Numbers](../solutions/add-two-numbers-2.md) is this same problem solved by recursion, written when the chapter covered recursion.
