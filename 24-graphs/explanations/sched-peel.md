# The peel, one round at a time

## The rule

Count the prerequisites each course still waits on. Every course at zero goes into a queue. Take the whole queue as one round: for each course, lower the count of every course that names it, and whatever reaches zero joins the next round.

The round is the useful unit here, because a term is a round.

## Why a round is a term

Two courses in the same round wait on nothing outside it, so they can be taken together. A course in the next round waits on something in this one, so it cannot be taken earlier. The number of rounds is therefore the fewest terms, and no arrangement of the same courses beats it.

## The loop

```java
        while (!ready.isEmpty()) {
            int thisTerm = ready.size();
            terms++;
```
![Diagram: one round of the peel](../diagrams/sched-peel.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Count the prerequisites"] --> B["Round: every course at zero"]
    B --> C["Lower what they unlock"]
    C --> D["New zeros form the next round"]
```

</details>
