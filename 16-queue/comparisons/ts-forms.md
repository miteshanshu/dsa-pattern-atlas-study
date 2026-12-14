[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Choose What Runs Next

## A line with a quantum

- The oldest waiting job runs for a fixed slice and goes to the back if it has work left.
- Every job gets a turn before any job gets a second one, so no job can be starved by a long one.
- The cost is one pass per slice, and the line is never wider than the number of jobs.
- This is the form the guide's template implementation writes, and the one a fair scheduler uses.

## A heap with a key

- The most urgent ready job runs first, and a tie is broken by the label.
- The cost is the logarithm of the number of waiting jobs per offer and per poll, so arrivals can keep coming and the smallest key is still found quickly.
- A non-preemptive run over jobs that are all ready at the start is a sort, and a heap over them is a sort done slowly.
- This is the form to reach for when the work arrives over time and the choice has to be made again after every arrival.

## A replay with no container at all

- When the line never changes, the whole state is the item being served and the direction it is moving in.
- One pass of the replay advances that state by one step, and the answer is where it ends.
- It costs one step per tick and no memory beyond two numbers, which beats both containers when the question is only where the clock stops.

## Which is which

- The line answers who waited least, and it is the only one of the three that can guarantee a turn for every job.
- The heap answers who matters most, and it is the one that keeps working when the work keeps arriving.
- The bare replay answers where a fixed order ends up, and it is the one to write when the container would only ever hold the same items.

## What all three keep

All three advance a clock by work done rather than by passes, so the total ticks equal the work in every case. The lesson's two containers both end at eleven ticks and differ only in the order and the waiting, and the tests compare each container with a replay that uses neither a line nor a heap.

![Diagram: a line, a heap, and a bare replay](../diagrams/ts-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A line gives turns"]
 A --> B["A heap gives urgency"]
 B --> C["A replay needs neither"]
```

</details>
