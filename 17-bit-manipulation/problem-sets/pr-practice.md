[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: choosing bits

Two problems, both Medium, both free, neither used earlier in this repository.

## 2429. Minimize XOR

[Solution](../solutions/minimize-xor-2429.md)

Two numbers are given, and the answer is the value with the same number of set bits as the second that is closest by XOR to the first. The greedy answer keeps the high bits the first already has and fills the low bits it lacks, which is the row's bit selection done in order.

## 2683. Neighboring Bitwise XOR

[Solution](../solutions/neighboring-bitwise-xor-2683.md)

A derived array is given, and the question is whether any binary original could produce it. The answer is the parity of the derived values: an even number of ones closes the ring, an odd number cannot. The official examples answer true, true and false.

## How to work them

- For 2429, write the bits of both numbers and count how many bits the answer needs.
- For 2683, try to build an original of length three by hand and see where it breaks.
- Then read both solutions and say which bits each one chooses and why.

![Diagram: the practice route](../diagrams/pr-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[2429 Minimize XOR]
  B --> C[2683 Neighboring XOR]
  C --> D[Both read set bits]
```

</details>
