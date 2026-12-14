# What is left is the cycle

## The rule

Peel until nothing is free. If every course was taken, there is no cycle. Whatever is left is waiting on something that is also waiting, and in a finite graph that closes a loop.

So the leftover set is not an error message; it is the answer to a different question, which is which courses are impossible.

## Why the leftover set is exactly the cycle

A leftover course has at least one prerequisite that was never taken, and that prerequisite has one too. Following those waits must revisit a course, because there are only finitely many, and the courses on that loop are all in the leftover set. A course outside the loop may be in it too, if it waits on the loop.

That is why the row's `stuck` names the leftover courses rather than a single cycle: the set is what the plan cannot do, not one loop inside it.

## The peel

```java
                    if (--waiting[next] == 0) {
                        ready.addLast(next);
                    }
```
![Diagram: what stays behind](../diagrams/sched-stuck.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Peel until nothing is free"] --> B["Taken: the plan is possible"]
    A --> C["Left: waiting on each other"]
    C --> D["Name them, not just no"]
```

</details>
