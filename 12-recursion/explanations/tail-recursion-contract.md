# The contract of the accumulator class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the contract](../diagrams/tail-recursion-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["AccumulatorPassing: sums, products, digits"] --> B
 B["Input: an int or a long in range"] --> C
 C["Output: the same value as the oracle"] --> D
 D["Bad input is rejected"] --> E
 E["Nothing outside is changed"]
```

</details>

## What AccumulatorPassing promises

- The methods `sumPlain`, `sumTail` and `sumLoop` take an int `n` from 0 upward and return `1 + ... + n` as a long. A negative `n` throws `IllegalArgumentException`.
- The method `factorialTail` takes `n` from 0 to 20 and returns `n` factorial as a long. Any other `n` throws `IllegalArgumentException`, because 21 factorial does not fit in a long.
- The method `reverseDigitsTail` takes a long from 0 to 999999999999999999 and returns the number made by its digits in reverse order, so 1200 gives 21. Any other value throws `IllegalArgumentException`, because a longer number can overflow when it is reversed.
- The method `trace` runs the sum by recursion, in the plain or the accumulator form, and returns the number of calls and the most calls waiting at one time. Both count the first call.
- The recursive forms use as many frames as `n + 1`. They are not safe for a large `n`. The loop form is.

## What the problem classes promise

- The method `getDecimalValue` of `BinaryListValue` takes the head of a linked list of bits, the most significant bit first, and returns its value in base 2. The official limit is 30 nodes, so the answer fits in an int. It does not change the list.
- The method `sumNumbers` of `RootLeafNumbers` takes the root of a binary tree of digits and returns the sum of the numbers that its root-to-leaf paths make. The official limits are 1 to 1000 nodes, digits from 0 to 9 and a depth of at most 10, and the answer fits in an int. It does not change the tree.
- The method `countOfAtoms` of `CountOfAtoms` takes a valid chemical formula and returns the atoms in sorted order, each followed by its count when the count is more than 1. The official limit is a length of 1 to 1000 and the counts fit in an int. It does not change the string.

## What the classes do not promise

- They do not check inputs outside the official limits. A formula that is not valid can give a wrong answer or throw an exception.
- The depth of `CountOfAtoms` is up to the number of tokens, so it is up to about the length of the formula, and the tests run a formula of 1000 characters on the ordinary stack.
- The method names follow the official problem names, but the saved official data has no Java method templates, so no online verdict is claimed.
- The standalone natives use no class of the module. The native for 1290 has its own list node class, and the native for 129 has its own tree node class.
