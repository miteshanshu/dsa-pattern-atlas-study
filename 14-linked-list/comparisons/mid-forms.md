[Linked List](../README.md) | [Repository root](../../README.md)

# Three ways to find the middle

## The forms

- The count first. A walk counts the length, then a second walk stops at the middle. On the five node chain that is seven steps, five to count and two to walk, and it needs no extra reference.
- The count carried. A single walk keeps a count and then the same walk again from the head, which is the same cost written twice.
- Slow and fast together. One pass, one reference of extra space, and the middle is where slow stands when fast can no longer move two steps. On the five node chain that is two slow steps and four fast steps.

![Diagram: Three forms](../diagrams/mid-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk and count first"]
 A --> B["Two passes, one length"]
 B --> C["Slow and fast together"]
 C --> D["One pass, no count"]
 D --> E["Both answer the middle"]
```

</details>

## What the forms agree on

All three answer the same node for the same chain, and all three leave the chain unchanged. Each is checked against an array reference on random chains, so the agreement is not a claim on one example.

## What the forms do not agree on

They do not agree on the number of reads. The two-pass form reads every node once to count and then reads the first half again, so a chain of n costs n plus n over two. The one-pass form reads each node once, and it reads a node twice only in the sense that the fast reference visits the same node slow will later visit. The two-pass form needs no extra reference; the one-pass form needs one.

## Which one to write

Write the one-pass form when the chain is long or when the middle is needed in the middle of a larger walk, which is what the next two rows of this chapter do. Write the two-pass form when the length is needed anyway, because then the count is not extra work.

## The array form is not this form

The shared guide for this technique is written for arrays, where the two references are a read position and a write position and neither has a fixed speed. This row's form has fixed speeds, one step against two. The idea they share is that two references can carry different amounts of progress in one pass; the details do not carry over, and the lesson says so.
