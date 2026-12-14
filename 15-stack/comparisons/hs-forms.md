[Stack](../README.md) | [Repository root](../../README.md)

# Three Records Kept in Order

## The same shape, three records

A browser history, an undo history and an ordered stream all keep state in order and all answer with the most recent thing first. They differ in what the record is and in how a step is taken.

The browser keeps page addresses, the editor keeps whole states, and the stream keeps values that are waiting for their turn. Two of them use two stacks and one uses a pointer with a map, which is the useful contrast.

## The browser form

- Two stacks: pages behind and pages ahead, plus the current page.
- A visit pushes and clears; a step moves one page between the stacks.
- A step of `k` is `k` transfers, and stops at the end of the history.
- The forward stack is cleared by a visit, so an abandoned branch cannot come back.

## The undo form

- Two stacks: states behind and states undone, plus the current state.
- An applied change pushes and clears; an undo or a redo moves one state.
- There is no `k`, because the operation asks for a single step.
- An undo on an empty stack returns the current state rather than failing.

## The ordered stream form

- One pointer marks the next value the stream owes, and a map holds the values that arrived early.
- An insert stores its value and then hands out every value the pointer can reach, in order.
- There is no step back at all: the pointer only moves forward, so nothing is kept after it passes.
- It is the same idea with one stack's worth of memory instead of two, because the question never asks to go back.

## What the three share

- The most recent thing kept is the first thing reached.
- The state that is current is kept apart from the state that is waiting.
- A new arrival changes what can be reached next, and nothing else.
- The answer after any operation is the state, not a count of operations.

## Choosing between them

Choose the two-stack form when the question allows steps in both directions and forbids a list. Choose the pointer and map form when the direction is one way only, because it does less work per operation and keeps less. Choose a list with a position when extra space is free and index arithmetic reads more clearly, which is why this row's tests use one as the oracle.

## What all three must keep true

- Every reachable item is stored once, in the order it will be reached.
- An operation that cannot move leaves the state alone instead of failing.
- The counts of what happened match the operations that were asked for.
- The answers agree with a plain list built the same way, which the tests check on hundreds of random sequences.


![Diagram: three records kept in order](../diagrams/hs-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A stack of pages"]
 A --> B["A stack of states"]
 B --> C["A stack of waiting values"]
 C --> D["Same rules, different records"]
```

</details>
