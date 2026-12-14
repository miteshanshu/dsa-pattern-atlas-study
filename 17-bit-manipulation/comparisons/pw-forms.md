[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Three forms of the same check

| Form | Cost | Answers | When to use it |
| --- | --- | --- | --- |
| And with one less | One step | Power or not | The check itself, and the cheapest count of ones |
| Shift and count | One step per bit | The number of ones | Teaching, and small values |
| Built-in count | No steps | The number of ones | Code that ships |

## What separates them

The clearing form is the one to reach for, because it answers the question and costs one step for a power. The shift form is the one to teach with, because it shows what the bits are. The built-in count is the one to ship, because it is one instruction and cannot be got wrong at the call site.

## What they share

All three answer the same number on every value, which is what the tests check on a thousand values and on five hundred random ones. The counters are the only difference, and the counters are what the teaching pages show.

## Where it goes wrong

- Choosing the shift form for a large value, where the clearing form is far cheaper.
- Comparing the three by their counters as though the counters measured the same thing.
- Using the built-in count before the loop is understood, which hides the trick.

![Diagram: three checks, one answer](../diagrams/pw-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Value n] --> B[Three checks]
  B --> C[Clearing: one step per one]
  C --> D[Shifting: one step per bit]
  D --> E[Built in: no steps]
  E --> F[Same answer]
```

</details>
