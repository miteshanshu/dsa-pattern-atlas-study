[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why one number is enough

## The question

Whether the end can be reached sounds like a question about sequences of jumps: which index to jump to, then which one from there, and so on. The row answers it with a single number and no choices at all, and the reason is a fact about the shape of the reachable set.

## The stretch

From an index you may land on any index from there up to that index plus its jump. So if the first index promises three places, the first four indexes are reachable, and nothing in between can be skipped. That is the base of the argument.

The step is the same fact applied again. If every index up to some point is reachable, then from each of those indexes the reading can land anywhere up to that index plus its jump, so the reachable set grows to the furthest of those promises and stays a stretch. By induction the reachable indexes are always all the indexes up to some point, and that point is the furthest reach.

## One number, then

Once the reachable set is known to be a stretch, its end describes it completely. The walk keeps that end and raises it whenever an index inside the stretch promises more. When the walk reaches an index past the end, the stretch has been left behind and no sequence of jumps can bring it back, because every index that could have helped was inside the stretch and has already been read.

## Why the walk does not need to choose

The walk visits every index in order, not only the ones a particular sequence of jumps would visit. That is not a mistake, it is the reason the reading is correct: an index inside the stretch is reachable, so whatever it promises is available to the answer, and reading it costs one step and can only raise the reach. The walk therefore computes the same reach as a search that tries every jump, in one pass and with one number.

## Where the argument stops holding

Every part of it uses the fact that a jump can land anywhere inside a stretch. Give the jumps a smallest length and that stops being true: from an index the reading may land on some indexes and skip the ones in between, so the reachable set becomes a set with holes in it. A single number cannot describe a set with holes, and the practice's second problem is exactly that case.

![Diagram: The reachable indexes are a stretch](../diagrams/jmp-reach.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every jump lands inside a stretch] --> B[So the reachable indexes are a stretch]
  B[So the reachable indexes are a stretch] --> C[One number marks its end]
  C[One number marks its end] --> D[The walk raises it]
  D[The walk raises it] --> E[The walk stops when it passes it]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/07-jump-game-i.md)
- [When the reachable set is not a stretch](jmp-window.md)
- [Maximum Reach Tracking](../../patterns/maximum-reach-tracking.md)
- [The ledger of this row](../worked-examples/jmp-ledger.md)
