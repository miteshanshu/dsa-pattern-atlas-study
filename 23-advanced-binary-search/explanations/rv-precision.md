# Stopping on precision

## Why the loop cannot look for a match

An integer search can find the value it was looking for and stop. A real search cannot: between any two candidates there is another real number, so a candidate is wrong unless it is the answer exactly, and the answer is reached only in the limit. The loop therefore has to stop on something other than equality.

## The width rule

The obvious rule is to stop when the interval is narrower than an error the answer can tolerate: halve while the difference between the ends is above the error, then report the passing end. It matches how problem statements talk, since they usually accept any answer within a stated tolerance.

The rule has a failure mode. If the requested error is below what the arithmetic can represent at the scale of the answer, the difference between the two ends stops changing and the loop never ends. A real search that waits for a fixed number of halvings cannot have that problem.

## The count rule

The other rule fixes the number of halvings in advance. Halving a range of width W takes it below W divided by two to the k after k halvings, so the width after k halvings depends only on the starting width. A range of a hundred million units is below one part in a billion after thirty-seven halvings, and a hundred halvings takes any range a double can hold far below that.

The row uses the count rule because it is exact about its own error and cannot hang. The tolerance the answer is judged on is then a consequence of the count rather than an input to it.

## What a double costs

A double holds about sixteen decimal digits, so it can resolve a range of a billion units down to about one part in ten million of a unit, and no further. Halving past that point produces candidates that are equal to their neighbours, which is why a count rule with a hundred halvings is safe on a range this problem allows and a rule that waits for one part in ten to the twentieth would not be.

## Reading the reported end

The passing end is the narrower side. After the last halving the two ends are within the final width of each other, and the passing end is a width the budget can reach, so it is the answer the test accepts. The failing end is a width the budget could not reach, and reporting it would report a gap that cannot be delivered, even though the difference is below the tolerance.

## The same rule in the practice problems

[3453 Separate Squares I](../solutions/separate-squares-i-3453.md) states its tolerance in the statement and still benefits from the count rule, because the areas involved reach a trillion square units. [1515 Best Position for a Service Centre](../solutions/best-position-for-a-service-centre-1515.md) narrows two ranges at once and needs the count rule for the same reason: a width rule on the outer range would stop before the inner range had converged.

![Diagram: two ways to stop](../diagrams/rv-precision.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A real answer is never hit exactly] --> B[Stop when the interval is narrower than an error]
    A --> C[Stop after a fixed number of halvings]
    B --> D{Range wider than the error?}
    D -->|yes| E[Halve again]
    D -->|no| F[Report the passing end]
    C --> G[Count the halvings]
    G --> H[Report the passing end]
    B --> I[Error below the arithmetic never ends]
```

</details>

## Where to read next

- [The row itself](../notes/19-minimise-maximum-distance.md)
- [Halving a width, not an index](rv-halving.md)
- [Four forms of the same search](../comparisons/rv-forms.md)
- [Chapter 23](../README.md)
