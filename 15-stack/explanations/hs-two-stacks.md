[Stack](../README.md) | [Repository root](../../README.md)

# Two Stacks, One Path

## The shape

`BrowserHistory` holds three things: a stack of pages behind the current one, a stack of pages ahead of it, and the current page itself. Both stacks are read from their top, so the page pushed most recently is the one a step reaches first.

The back stack's top is the page visited just before the current one, and the forward stack's top is the page that was left just after it. A step is therefore a transfer of one page from current to the opposite stack and one page from the other stack back to current.

## A visit

A visit does three things in order: it pushes the current page onto the back stack, it makes the new page current, and it clears the forward stack.

The clear is what makes the two stacks describe one path. Without it, a forward step could jump to a page from a branch the user has already left, which would be a page the browser never showed.

## A step back

A step back repeats one transfer until the steps run out or the back stack is empty: push the current page onto the forward stack, then pop the back stack into current.

Asking for more steps than there are pages is not an error. The loop stops on the empty back stack and the first page of the history stays current, which is what every browser does when the back button is held.

## A step forward

A step forward is the same loop with the two stacks exchanged. It stops when the forward stack is empty, which happens either at the newest page of the path or immediately after a visit cleared it.

## The cost

Every operation is a constant number of pushes, pops and clears, so a visit and a single step are constant time and a step of `k` is `k` transfers. The space is one entry per page on the path, split between the two stacks and the current page, so it is linear in the history and nothing is stored twice.

A list with a position gives the same answers in the same time. The stacks are worth choosing when the path is all that matters, because a stack cannot be indexed into by mistake and the clear is a single operation rather than a truncation.

## Where it goes wrong

- Forgetting to clear the forward stack on a visit, which lets an abandoned branch come back.
- Pushing the new page before pushing the old one, which loses the page the step should return to.
- Treating an empty back stack as an error instead of the end of the history.
- Counting the current page twice when reporting the reachable pages, once on a stack and once as current.
- Returning the new current page only when the steps were enough, which reports the wrong page after a short step.


![Diagram: the back stack and the forward stack](../diagrams/hs-two-stacks.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Back stack keeps the past"]
 A --> B["Forward stack keeps the future"]
 B --> C["Back moves one across"]
 C --> D["Forward moves it back"]
```

</details>
