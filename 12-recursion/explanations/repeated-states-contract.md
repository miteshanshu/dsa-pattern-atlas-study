# The contract of the lesson class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the contract](../diagrams/repeated-states-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["RepeatedStates: plain, memo, wrong key"] --> B
 B["Input: n and k in range"] --> C
 C["Output: value, calls, states"] --> D
 D["Bad input is rejected"] --> E
 E["Nothing outside is changed"]
```

</details>

## What RepeatedStates promises

- The method `binomialPlain` takes n from 0 to 24 and k from 0 to n and returns the value, the calls and the different pairs asked for, base cases included. Any other input throws `IllegalArgumentException`, since the plain calls are 2 C(n, k) - 1 and grow fast.
- The method `binomialMemo` takes n from 0 to 60 and k from 0 to n and returns the same three numbers for the table version. C(60, 30) is the largest value of a row and fits in a long. Any other input throws `IllegalArgumentException`.
- The method `binomialWrongKey` takes the same input as the memo and returns the answer of a table keyed by n alone. It exists to be wrong, and the tests check that it is wrong for some pairs.

## What RepeatedStatesTemplate promises

- The constructor takes the number of rows and columns of the table and a rule. It throws `IllegalArgumentException` for a size below 1 or a missing rule.
- The method `get(i, j)` returns the answer of the state (i, j). It stores the answer the first time. A state outside the table throws `IllegalArgumentException`.
- The empty mark is `Long.MIN_VALUE`, so a rule must not return it.
- The methods `calls()` and `states()` count the calls of `get` and the states that were computed.

## What the problem classes promise

- The method `getMaximumGenerated` of `GeneratedArrayMax` takes n from 0 to 100 and returns the largest value of the generated array of length n + 1. It does not change its input.
- The method `minimumTotal` of `TriangleMinPath` takes a triangle of 1 to 200 rows with values from -10000 to 10000 and returns the smallest sum of a path from the top to the last row. It does not change the triangle.
- The method `maxCoins` of `BurstBalloons` takes 1 to 300 balloons with values from 0 to 100 and returns the most coins. It does not change the array.

## What the classes do not promise

- They do not check inputs outside the official limits.
- The depth is at most the number of rows, at most the number of balloons plus 2, and at most the n of the array, so the tests run the official limits on the ordinary stack.
- The method names follow the official problem names, but the saved official data has no Java method templates, so no online verdict is claimed.
- The standalone natives use no class of the module.
