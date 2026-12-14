# Four recursive powers and a loop

[Recursion](../README.md) | [Repository root](../../README.md)

## Five shapes for the same power

- The linear form: `x` times the power at `e - 1`.
- The two-call form: the power at `e / 2` times the power at `e - e / 2`, as two calls.
- The reuse form: one call at `e / 2`, squared.
- The squaring form: the square of the base with the exponent halved.
- A loop: one running product over `e` steps.

All five give the same answer. The tests compare the three forms in `PowerDivideAndConquer` with a loop for every exponent from 0 to 300 under six moduli, and compare the reuse form and the squaring form with big integers on thousands of random inputs and at the largest exponent.

## Where each shape wins

The loop is the simplest and is fine for a small exponent. For an exponent of a billion it needs a billion steps, and only the reuse form and the squaring form finish. The linear form is the plain recursion to learn first. The two-call form shows that cutting the problem in two is not enough: the saving comes from solving a half once. The reuse form and the squaring form both make about `log n` calls. The reuse form is closer to divide and conquer, because it splits the exponent and combines two equal halves. The squaring form is closer to the binary digits of the exponent, and it is the one that becomes a loop over the bits.

## The cost

| Shape | Calls for e = 5 | Calls for e = 2^31 - 1 |
| --- | --- | --- |
| Linear | 6 | not accepted |
| Two calls | 9 | not accepted |
| Reuse | 4 | 32 |
| Squaring | 5 | 62 |

A loop makes 5 multiplications for the exponent 5, and a billion for an exponent of a billion.

![Diagram: the five shapes](../diagrams/power-calculation-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Linear: e + 1 calls"] --> B
 B["Two calls: 2e - 1 calls"] --> C
 C["Reuse: about log e calls"] --> D
 D["Squaring: digits plus ones"] --> E
 E["A loop: e steps"]
```

</details>

## Measured against the tests

The module tests also check the call counts of all four forms against counting the calls by running a plain recursion, for every exponent from 0 to 2000 and at the largest exponent. The problem tests compare each class with a different method: a loop for 326, listing every move of the monkeys for 2550, and listing every subsequence for 891. No timing is claimed.
