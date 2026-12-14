[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Practice: the single value and the duplicates

Two problems, both Easy, both free, neither used earlier in this repository.

## 136. Single Number

[Solution](../solutions/single-number-136.md)

Every value appears twice except one, and the answer is that one, in linear time and constant space. The fold is the whole solution. The official examples answer one, four and one.

## 3158. Find the XOR of Numbers Which Appear Twice

[Solution](../solutions/xor-of-numbers-which-appear-twice-3158.md)

Every value appears once or twice, and the answer is the XOR of those that appear twice. The same identity read backwards: the values seen twice are the ones that do not cancel. The official examples answer one, zero and three.

## How to work them

- Fold 136 by hand on `4 1 2 1 2` and say which pair cancelled first.
- For 3158, count a small array by hand and then ask which values survived to be XOR-ed.
- Then read both solutions and say what each one does with a value the second time it is seen.

![Diagram: the practice route](../diagrams/xr-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Practice route] --> B[136 Single Number]
  B --> C[3158 XOR of duplicates]
  C --> D[Both read one fold]
```

</details>
