[Stack](../README.md) | [Repository root](../../README.md)

# Worked Example: A Short Browsing Session

## The sequence

Start at `a`, visit `b`, visit `c`, then step back one, step back five, and step forward one. Every line below names the current page and the two stacks, with each stack written from its top to its bottom, so the left end is what a step would reach first.

## Before the steps

- Start: current `a`, behind empty, ahead empty.
- visit `b`: behind `a`, current `b`, ahead empty. One visit counted.
- visit `c`: behind `b a`, current `c`, ahead empty. Two visits counted.

## The steps

- back 1: push `c` onto ahead, pop `b` into current. Current `b`, behind `a`, ahead `c`. One step back counted.
- back 5: push `b` onto ahead, pop `a` into current, and the back stack is now empty, so the loop stops after one transfer even though five were asked for. Current `a`, behind empty, ahead `b c`. Two steps back counted.
- forward 1: push `a` onto behind, pop `b` into current. Current `b`, behind `a`, ahead `c`. One step forward counted.

## What the ledger shows

- The three pages that are reachable are `a` behind, `b` current and `c` ahead, which is three.
- The counts are two visits, two steps back and one step forward, and the demo prints exactly those numbers.
- The five-step request produced one transfer, which is the end of the history being reached rather than a failure.
- Nothing was lost: every page of the path is on one of the two stacks or is current, and no page appears twice.

## The same ledger for undo

- Start at `s0`, apply `s1`, apply `s2`. The undo stack holds `s1 s0` and the current state is `s2`.
- undo: push `s2` onto the redo stack, pop `s1` into current. The state is `s1`.
- redo: push `s1` onto the undo stack, pop `s2` into current. The state is `s2` again.

## Checking it against a plain list

The oracle keeps every page in one list and a position in it. A visit deletes everything after the position and appends, a back step subtracts from the position and clamps at zero, and a forward step adds to it and clamps at the last page. The tests run both forms over hundreds of random sequences of visits, back steps and forward steps, including steps larger than the history, and require the same page and the same reachable count after every operation.


![Diagram: the browsing session in four steps](../diagrams/hs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Visit a, b, c"]
 A --> B["Back 1 gives b"]
 B --> C["Back 5 stops at a"]
 C --> D["Forward 1 gives b"]
```

</details>
