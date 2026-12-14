[Queue](../README.md) | [Repository root](../../README.md)

# Where the Cost Lands

## One expensive call and one cheap one

The rotating stack has a cheap push and an expensive pop. The two-queue variant has the reverse. Choosing between them is choosing which call may be slow.

- The rotating stack pushes with one enqueue and pops with `size - 1` rotations, so a push is constant and a pop can be linear.
- The two-queue stack pushes by draining the full queue into the spare one, which is `size` moves, and pops with one dequeue, so a push can be linear and a pop is constant.
- A peek on the rotating stack costs `size` rotations, one more than a pop, because it has to put the value back.

## The total is the same shape

On a run of `n` pushes followed by `n` pops, the rotating stack does `0 + 1 + ... + (n - 1)` rotations, which is `n(n - 1) / 2`, and the two-queue stack does the same sum in moves at push time. Both are quadratic in `n` for the whole run, and both are linear for a single call in the worst case.

The lesson shows it at five values: seven rotations against four moves, because the script interleaves a peek and a second pair of pushes rather than a clean drain.

## Why this is not the amortised case

The row before this one had an amortised argument: a value crossed between the stacks at most once, so the expensive call paid for itself. Rotation has no such bound, because the same value is moved again by every later removal. Ten values drained one at a time move the last value nine times, the one before it eight times, and so on.

So the honest statement is a cost split, not an amortised one:

- Worst case for a single pop is linear.
- Total for `n` pops is quadratic.
- The average is not constant, and no amount of counting makes it constant.

## What to do instead

When the language allows a block, a deque or a stack, use it: the newest value is one index away and no rotation is needed. Rotation earns its place only when queue operations are all that is available, which is exactly the constraint this row is built on.


![Diagram: the cost moves, the total does not](../diagrams/rs-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A push costs one enqueue"]
 A --> B["A pop costs n-1 rotations"]
 B --> C["A peek rotates and puts it back"]
```

</details>
