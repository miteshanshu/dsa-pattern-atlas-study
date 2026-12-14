# Plain recursion, the memo and the table

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the methods](../diagrams/repeated-states-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain recursion: every call computes"] --> B
 B["Memo: ask the table first"] --> C
 C["Table: fill states in order"] --> D
 D["Same answers on every case"] --> E
 E["Calls follow the states"]
```

</details>

## Three ways to get C(n, k)

- Plain recursion. Every call computes, so a state that is reached again is computed again.
- The memo. The recursion is the same, with a lookup before the work and a store after it. Each state is computed once.
- The table. A loop fills the states from the smallest to the largest, so there are no calls. The class does not have it as a method, and the product of fractions in `StatesOracle` is a different way again.

## Same answers

The plain and the memo return the same value for 800 random pairs with n up to 24, and both agree with a product of fractions in BigInteger. The memo agrees with the product for 200 random pairs with n from 30 to 60.

## Where each wins

- The plain recursion wins when no state repeats, since the table then costs space and gains nothing. Problem 1646 is close to that case, and the practice page says so.
- The memo wins when the recursion is the clearest way to say the problem and the states that are asked for are far fewer than the paths. The triangle has 2 to the power 199 paths and 20100 states.
- The table wins when every state is needed anyway, since it has no calls and no stack. The memo wins when only some states are asked for.

## The cost

The calls and the table are counted, and the lesson claims no times. The plain recursion for C(24, 12) makes 5,408,311 calls, and the memo makes 289. The memo of C(60, 30) uses a table of 61 by 31 longs.

## Measured against the tests

The tests compare the plain recursion, the memo, a product of fractions and a queue of states, and check the wrong key. The practice problems are compared with a loop, every path of a triangle and every order of bursting.
