# Recursion against a loop and a formula

[Recursion](../README.md) | [Repository root](../../README.md)

## Three shapes for the same question

The sum `1 + ... + n` can be written three ways. Recursion calls itself on `n - 1`. A loop adds the numbers one by one. A formula computes `n * (n + 1) / 2` at once. All three give the same answers, and the tests compare them for every `n` from 0 to 300.

## Where each shape wins

- A definition that is already recursive: the count-and-say rows and the bit strings of problem 1545 are defined from the previous row, so recursion is the direct copy of the definition.
- A large input with one call per step: a loop wins. Each recursive call holds a stack frame, and Java has no tail-call removal, so a loop over 100000 steps is safe and 100000 nested calls are not.
- A closed form: when a formula exists, it is O(1) and needs no stack. The sum has one. The digit sum does not.
- Teaching and reasoning: recursion lets you check only the base case and one step, with an induction argument. A loop needs an invariant for the same effect.
- Problems that branch into several smaller problems: recursion keeps the shape of the problem. This lesson has no branching, because each call makes at most one smaller call.

## The stack cost is small here

For `sumTo(n)` the stack holds `n + 1` frames. The class limits `n` to 5000, and the test runs `sumTo(5000)` once to show it completes. For problem 1837 the depth is at most 8 calls, counting the base case, since 100 in base 2 has 7 digits. For problem 1545 it is at most 20, and for problem 38 at most 30.

![Diagram: the three shapes](../diagrams/basic-recursion-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion: base case and smaller call"] --> B
 B["Loop: update a running value"] --> C
 C["Formula: compute at once"] --> D
 D["Same answers on every tested input"] --> E
 E["Choose by depth and by clarity"]
```

</details>


## Measured against the tests

Every claim here is checked by oracles, not clocks. The tests compare `sumTo` with the loop and the formula, compare `digitSum` with a digit loop on 3000 random values, compare the trace with a trace written by loops, and compare each practice class with a loop or a built string over the whole input range or on thousands of random cases.
