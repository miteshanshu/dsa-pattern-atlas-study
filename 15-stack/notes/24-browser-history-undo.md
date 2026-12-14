[Stack](../README.md) | [Repository root](../../README.md)

# Browser History and Undo

## The row and what it asks

The row before this one reversed a stack with nothing but the stack itself. This row keeps a history: the pages a browser has visited, and the states an editor has been through, so that a step back can be taken and a step forward can follow it.

A history is not a single value that changes. It is the current state plus everything that led to it, and the only thing a user can do is step one place at a time. That is a stack's shape exactly: the most recent state is on top, and stepping back means taking it off.

The row has one mapped technique, [Stack-Based State Management](../../patterns/stack-based-state-management.md), and it had no guide before it, so this row creates the guide and its diagram.

## Why one stack is not enough

A single stack of visited pages can take a step back, because the previous page is the one underneath the current one. What it cannot do is take a step forward afterwards, because the page that was left behind is no longer anywhere.

The fix is a second stack for the pages ahead. A back step pushes the current page onto the forward stack and pops the previous page off the back stack. A forward step does the reverse, so the two stacks trade one page at a time and neither loses anything.

## Why a new visit clears the forward stack

Once a new page is visited, the pages that were ahead are no longer ahead of anything: the user has chosen a different branch. Keeping them would let a forward step jump into a branch that was abandoned, which no browser does.

Clearing the forward stack on every visit is the rule that makes the two stacks describe one path rather than a tree. The undo history has the same rule for the same reason, which is why both forms in this row share it.

## The four operations

- A visit pushes the current page onto the back stack, makes the new page current, and clears the forward stack.
- A back step moves one page from current to the forward stack and one page from the back stack to current, until the steps run out or the back stack is empty.
- A forward step does the same in the other direction, and stops when the forward stack is empty.
- A new change in the undo form pushes the old state, makes the new one current, and clears the redo stack.

Every one of them is a push, a pop or a clear on one of two stacks. Nothing scans, nothing searches, and nothing keeps a list of positions.

## What the row counts

- One push per visit, and one clear of the forward stack per visit.
- One transfer per step back, which is one pop and one push, and the same for a step forward.
- The number of pages still reachable, which is the back stack, the current page and the forward stack together.
- A step that runs past the end of a stack stops there instead of failing, so a request for five steps back on a history of three pages lands on the first page.

## The lesson sequence

Start at `a`, visit `b`, visit `c`, so the current page is `c` and the back stack holds `b` and `a`.

- One step back gives `b`, and the forward stack holds `c`.
- Five steps back gives `a`, and the forward stack holds `c` and then `b` above it.
- One step forward gives `b`, and the forward stack still holds `c`.
- The counts are two visits, two steps back, one step forward, and three pages reachable.

The undo form runs the same way: apply `s1`, apply `s2`, undo gives `s1`, and redo gives `s2` again.

## What the answer has to keep true

- The two stacks agree with a plain list and a position, which is the form the row's own oracle uses, on hundreds of random operation sequences.
- A new visit or a new change clears the forward side, so an abandoned branch never comes back.
- A step past the end stops at the end and leaves the current page alone.
- The counts of visits, steps back and steps forward are exact, not estimates.
- Nothing is ever lost: every page that is still reachable is on exactly one of the two stacks or is current.

## Where this goes next

The next row walks a graph with a stack of its own instead of the recursion, which is the last place in this chapter where a stack replaces a call frame rather than a history. The practice problems here keep text on either side of a cursor and hand values out of an ordered stream, both of which are state kept in order.


![Diagram: a browser history as two stacks](../diagrams/24-browser-history-undo.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Visits form a stack of pages"]
 A --> B["Back pops the last visit"]
 B --> C["Forward pushes it back"]
 C --> D["A new visit clears forward"]
```

</details>
