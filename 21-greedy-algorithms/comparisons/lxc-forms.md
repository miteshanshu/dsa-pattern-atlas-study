# The readings side by side

Three readings build the same string. They differ in what they ask at each position and in what they can be adapted to.

| Reading | Decides | Cost |
| --- | --- | --- |
| Feasible prefix | the leftmost letter still completable | one pass, small letter search |
| Right to left | the leftover on the tail | one pass, no search |
| Every string | nothing | exponential |

| Reading | Shows |
| --- | --- |
| Feasible prefix | why the string is the smallest one that works |
| Right to left | what the smallest string looks like |
| Every string | that no smaller string works |

## When each one is the right one

The feasible prefix is the reading to reach for when the condition couples the positions, so that a letter can only be judged against what the rest has to do. It is the technique this row's label names.

The right-to-left reading is the reading to reach for when the condition is a total, such as a sum, because then the leftover can be pushed to the end and the front stays minimal. It is shorter and faster, and it is the one to explain first.

The enumeration is the reading the checks use. It is only usable for tiny cases, which is exactly what makes it a check rather than a method.

## What they share

All three agree on the lesson aay, on aaaaa for the smallest sum, on zz for the largest, on a single letter and on two hundred random cases. They also share the same invariant: every prefix the reading commits to is a prefix that some complete answer has.

That invariant is what separates a greedy construction from a greedy scan. In a scan the committed prefix is only ever extended; in a construction the committed prefix also has to remain completable, and that is the feasibility test's job.

## Where the agreement ends

The right-to-left reading stops working when the condition is not a total. A rule such as "no two adjacent letters equal" cannot be satisfied by pushing value to the tail, because the tail's letters then interact. The feasible prefix reading survives, with a different test, which is why it is the general technique and the tail-filling is a special case of it.

![Diagram: the readings side by side](../diagrams/lxc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Three readings of one build] --> B[Feasible prefix]
    B --> C[Leftover on the tail]
    C --> D[Every string, by search]
    D --> E[All three agree on every small case]
```

</details>
