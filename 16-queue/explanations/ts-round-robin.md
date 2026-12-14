[Queue](../README.md) | [Repository root](../../README.md)

# A Line That Replays the Clock

## What the line holds

The line holds job labels and nothing else, because a label is enough to find the job's remaining work in a table kept beside the line. That split is what makes the replay cheap: the line moves small numbers, and the state that changes every pass stays in one place.

## Why one slice is one pass

- A pass takes the oldest waiting job, which is the one that has waited longest.
- The pass runs it for the smaller of the quantum and its remaining work, so a job that needs less than a quantum finishes inside the pass.
- An unfinished job goes to the back, so every other waiting job is served before it is served again.
- The clock advances by the work done, not by the number of passes, which is why a short final slice does not cost a whole quantum.

## What the counters show

- One offer per job at the start, plus one per requeue, so the offers are the jobs plus the requeues.
- One poll per pass, which is one per completion plus one per requeue.
- One requeue per pass that leaves work behind.
- One completion per job, and the peak size of the line, which is the most work waiting at one moment.

## What the numbers say

On the lesson the line takes seven passes: four jobs offered at the start, three of them requeued once each, so seven offers and seven polls with three requeues and four completions. The widest the line ever gets is four, which is the start. The clock ends at eleven, which is the five, three, one and two ticks of the four jobs.

The waiting time of a job is its finish time minus its burst, so the lesson's jobs wait six, seven, four and five ticks: twenty-two in total, five and a half on average.

## Where it goes wrong

- Advancing the job by its whole burst, which finishes the first job before anyone else runs.
- Recording the finish before the remaining work is tested, so a job that still has work is reported as done.
- Requeuing a job that has just finished, which serves it a second time and reports a completion twice.
- Counting a pass as a whole quantum, which reports a clock that is larger than the work done.
- Forgetting the peak, which hides that the line can be as wide as every job at once.

![Diagram: the oldest job, one quantum, then the back](../diagrams/ts-round-robin.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the oldest job"]
 A --> B["Run one quantum"]
 B --> C["Send it to the back"]
```

</details>
