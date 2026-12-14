# The contract of the decision tree class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the contract](../diagrams/multiple-recursive-choices-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["DecisionTree lists words and counts calls"] --> B
 B["Input: letters, a length, a rule flag"] --> C
 C["Output: words in alphabet order"] --> D
 D["Bad input is rejected"] --> E
 E["Nothing outside is changed"]
```

</details>

## What DecisionTree promises

- The method `words` takes an alphabet, a length and a flag. It returns every word of that length over the letters, in alphabet order. When the flag is true, no two neighbouring letters of a word are equal.
- A length of 0 gives a list with one empty word. An alphabet with one letter and a flag of true gives no word for a length of 2 or more.
- The method `callsByRunning` runs the same search and counts the calls. The first call is for position 0, and a letter that the rule forbids makes no call.
- An empty or missing alphabet and a negative length throw `IllegalArgumentException`.
- The letters are taken in the order of the alphabet string, and a repeated letter in the alphabet is treated as another choice.
- The size of the answer is the number of allowed words, which can be very large. The class does not limit it.

## What the problem classes promise

- The method `binaryTreePaths` of `BinaryTreePaths` takes the root of a binary tree and returns every root-to-leaf path as text such as `1->2->5`, with the left subtree first. The official limits are 1 to 100 nodes and values from -100 to 100. It does not change the tree.
- The method `letterCombinations` of `LetterCombinations` takes a string of digits from 2 to 9 and returns every letter combination in the order of the digits and of the letters on each key. The official limits are 1 to 4 digits. The empty string gives an empty list, which the official limits do not allow but the class handles.
- The method `addOperators` of `ExpressionAddOperators` takes a string of digits and a target and returns every expression that puts plus, minus, times or nothing between the digits and reaches the target, with no number that has a leading zero. The official limits are 1 to 10 digits and a target in the range of an int. It computes with `long`.
- The order of the answers is the order in which the search finds them. The official statements accept any order, so the tests compare sorted lists where the order is free.

## What the classes do not promise

- They do not read the answers from text or limit the size of the answer.
- The problem classes do not check inputs outside the official limits. Letters and digits other than 2 to 9 are not handled by `LetterCombinations`.
- The method names follow the official problem names, but the saved official data has no Java method templates, so no online verdict is claimed.
- The standalone natives use no class of the module, and the native for 257 has its own tree node class.
