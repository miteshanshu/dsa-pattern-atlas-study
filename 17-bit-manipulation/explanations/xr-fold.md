[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Folding the array with XOR

## What the fold is

Start at zero and XOR each value in turn into one running number. The running number is the answer once the last value has been read.

## Four, one, two, one, two

- Running zero, then XOR four gives four.
- XOR one gives five.
- XOR two gives seven.
- XOR one gives six.
- XOR two gives four.

The pairs did not have to be next to each other. Order does not matter, so each pair cancels wherever it sits.

## Why zero is the right start

Zero is the value that changes nothing under XOR, so starting there means the first value is the answer so far. Starting at the first element would work too, but then an empty array has no value to start from, and the code needs an extra guard.

## Where it goes wrong

- Writing the fold with OR or AND, which do not cancel pairs.
- Forgetting that XOR is its own inverse, so folding twice returns the original.
- Reporting the number of steps as the number of pairs, when each pair costs two steps.

![Diagram: the running value through five values](../diagrams/xr-fold.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Running zero] --> B[XOR four]
  B --> C[XOR one]
  C --> D[XOR two]
  D --> E[XOR one]
  E --> F[XOR two]
  F --> G[Four remains]
```

</details>
