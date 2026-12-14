[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Two routes to the absent value

| Route | Reads | Accumulator | Answers | When to use it |
| --- | --- | --- | --- | --- |
| Fold indices and array | Indices and values | One number | The absent value | The stated problem, and any value missing from a known range |
| Subtract the sum | Values | A wide sum | The absent value | When the range is small and a sum is already being kept |

## What separates them

The fold cannot overflow and needs one number. The sum needs a wider accumulator as the length grows, which is why the code keeps a `long` and casts at the end. Both read the array once.

## What they share

Both name the same value, which is what the tests check on every length up to sixty and on five hundred random arrays. Both depend on the same promise: every value lies inside zero up to the length, and exactly one is absent.

## Where it goes wrong

- Choosing the sum route on a long array and overflowing an `int`.
- Comparing the two by their steps, which read the same numbers.
- Using either route on an array that is missing two values.

![Diagram: fold or subtract, both name two](../diagrams/ms-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Values] --> B[Fold indices and array]
  B --> C[Subtract the sum]
  C --> D[Both name two]
```

</details>
