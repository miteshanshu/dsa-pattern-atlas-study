# Why the count is the most there is

The walk produces a number, and the number is only the answer if no assignment of cookies to children feeds more children. The proof is the usual two halves: the walk never makes an impossible choice, and no plan can beat it.

## The walk stays ahead

After the k-th child is fed, the walk has used the k smallest cookies that could feed anyone, in the sense that no other plan has fed k children while using smaller cookies. That is the invariant, and it holds by the exchange in the first explanation: any plan can be turned into one whose first k decisions match the walk's without feeding fewer children.

## Nothing beats it

Take any assignment of cookies to children and sort the children it feeds from least to most greedy, and the cookies it uses from smallest to largest. The i-th fed child receives a cookie at least as large as its greed, and the walk's i-th fed child has greed no larger than that, using a cookie no larger than that one. By induction the walk has fed at least as many children as the assignment by the time the assignment runs out of cookies.

So the walk's count is a lower bound on itself and an upper bound on every other plan at once, which is what makes it the maximum.

## The same argument in the practice

Boats to Save People uses it in the opposite direction: the heaviest person left must travel in some boat, so pairing them with the lightest person who still fits is never worse than any other pairing, because the lightest person is the easiest to fit alongside anyone. Array Partition uses it in a third form: the smallest value is a minimum whatever it is paired with, so pairing neighbours gives up every other value and no pairing gives up less.

![Diagram: the count is the most there is](../diagrams/asg-optimal-count.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the fed children and the cookies used"] --> B["The walk's i-th child is no greedier"]
 B --> C["And uses no larger cookie"]
 C --> D["So the walk is never behind"]
 D --> E["It feeds at least as many as any plan"]
 E --> F["Its count is the maximum"]
```

</details>

[Editable diagram](../diagrams/asg-optimal-count.mmd).

## What the check adds

The exhaustive search agrees with the walk on two hundred random small rows and on every lesson case. That is not the proof, and it is the reason to trust the proof: a wrong invariant usually breaks on the smallest rows, and the search covers all of them.

## Where to read next

- [Why the smallest cookie that fits](asg-smallest-that-fits.md)
- [The three readings](../comparisons/asg-forms.md)
- [The practice](../problem-sets/asg-practice.md)
