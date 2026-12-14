# Practice route for Combination Sum III

[Backtracking](../README.md) | [Repository root](../../README.md)

## Why these three problems

The row is about a search that knows two numbers at every call: how many slots are left and how much of the target is left. The three problems below take that idea to a range of numbers, to the combinations a design class hands out in order, and to a repair that deletes as few brackets as it can. All three are free problems, and none of them appeared in the earlier rows of either repository.

![Diagram: Practice route](../diagrams/combination-sum-iii-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["728 walk a range"] --> B
 B["1286 hand out combinations"] --> C
 C["301 repair brackets"] --> D
 D["Bounds at every call"] --> E
 E["Three sizes of pruning"]
```

</details>

## 728 Self Dividing Numbers, Easy

A self dividing number is divisible by each of its own digits and holds no zero. Given a range, return every self dividing number in it.

The walk is the width of the range, and the bound is inside each number: the first digit that is zero or that does not divide the number ends the test. The official examples are 1 to 22, which gives 1 to 9 and 11, 12, 15 and 22, and 47 to 85, which gives 48, 55, 66 and 77.

<details>
<summary>Hint 1</summary>

Walk every number in the range once; the range is at most ten thousand wide.

</details>

<details>
<summary>Hint 2</summary>

Take the digits from the right with a remainder, and stop the number as soon as one digit is zero or does not divide it.

</details>

<details>
<summary>Hint 3</summary>

The number itself is not changed by the digit loop, so the division test uses the original value, not the shrinking one.

</details>

## 1286 Iterator for Combination, Medium

Design a class that hands out every combination of a fixed length from a sorted string of distinct letters, one at a time, in lexicographic order.

The bound here is the length: a position is appended only while the letters left can still fill the slots left, which is the same slots bound as the row, written as a loop condition. The official example is the letters a, b and c with a length of 2, which hands out ab, then ac, then bc.

<details>
<summary>Hint 1</summary>

Build every combination once, in order, when the object is created, and keep an index for the one to hand out next.

</details>

<details>
<summary>Hint 2</summary>

Choose the next letter from the position after the one just taken, and stop the loop when the letters left are fewer than the slots left.

</details>

<details>
<summary>Hint 3</summary>

Undo the appended letter before the next turn of the loop, and let hasNext answer whether the index has reached the end.

</details>

## 301 Remove Invalid Parentheses, Hard

Given a text of lower case letters and brackets, delete the fewest brackets that leave a valid text, and return every distinct result.

The bound is a budget of deletions. One pass counts the brackets that have to go, and the search then either keeps or deletes a bracket only while its budget lasts, so every branch spends exactly that many deletions and no branch spends more. The official examples are the text ()())() with two answers, the text (a)())() with two answers, and the text )( whose only answer is the empty text.

<details>
<summary>Hint 1</summary>

Count the brackets that cannot be matched with one pass: every closing bracket that arrives with nothing open, and every opening bracket left open at the end.

</details>

<details>
<summary>Hint 2</summary>

In the search, a bracket may be deleted only while its own budget lasts, and a closing bracket may be kept only while the running balance is positive.

</details>

<details>
<summary>Hint 3</summary>

Collect the results in a set, because two different deletions can leave the same text.

</details>

## How the practice code is checked

Each problem has a standalone class in the native folder and a judge adapter with the exact signature the problem asks for. The tests run the official examples, and they compare the code against an independent oracle on random cases: a loop over the digits for 728, a mask over the characters for 1286, and a search over every set of removals for 301.

The oracle for 301 is exponential, so it runs only on texts with at most twelve brackets. The tests add one full size case of 301 with twenty brackets in twenty five characters, where the answers are checked for validity, for the right length after the fewest deletions, and for the count of deletions the search reports, and not against the oracle. The practice page says that 728 and 1286 are bounds on a walk and on a length, that 301 is a budget of deletions, and that no online verdict is claimed.
