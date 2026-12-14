[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to remove k digits

## The three forms

- Try every subset: keep every combination of digits that leaves the length minus k in place, and take the smallest, which is exponential in the number of digits.
- Remove one digit at a time: scan for the first digit larger than its right neighbour, drop it, and repeat k times, which is quadratic because every pass rescans the whole number.
- One pass with a stack and a budget: evict a larger top while the budget lasts, then drop the tail, which is linear.

## On the lesson number

- One four three two two one nine with three removals gives one two one nine by both of the last two routes.
- The repeated scan walks the number three times, once per removal, and each walk can be as long as the number.
- The stack reads seven digits, pushes seven and pops three, so its whole work is bounded by the length.
- The subset route is the definition written out, and it is the only one that can name every candidate the other two are choosing between.

## What separates them

The repeated scan is the greedy rule applied one removal at a time, and it is the easiest to argue: each pass finds the earliest place the number can shrink and shrinks it. The stack applies the same rule to all the removals at once, because the digits that a later removal would drop are already sitting on the stack when the budget arrives.

The subset route is different in kind. It never uses the fact that a larger digit before a smaller one is bad, so it treats every kept set as equally likely and pays for that blindness.

## When each is the answer

- A short number, or a proof of the definition, where the subset route is easiest to trust.
- A number with a small k, where the repeated scan is simple and fast enough.
- A long number, or a stream of digits, where the single pass is the only route that fits.
- A question that asks which digits to keep and in what order, where the stack already holds the answer as it stands.

![Diagram: Three routes to the same number](../diagrams/kd-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Try every choice"]
 A --> B["A greedy stack"]
 B --> C["One pass with a budget"]
```

</details>

