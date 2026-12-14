# Generate Subsets Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are my own, and no online verdict is claimed.

- [2706 Buy Two Chocolates](https://leetcode.com/problems/buy-two-chocolates/) (Easy): buy exactly two chocolates for the smallest total within the money, and return the money left.
- [1239 Maximum Length of a Concatenated String with Unique Characters](https://leetcode.com/problems/maximum-length-of-a-concatenated-string-with-unique-characters/) (Medium): join a subset of the words so that no letter repeats, as long as possible.
- [1601 Maximum Number of Achievable Transfer Requests](https://leetcode.com/problems/maximum-number-of-achievable-transfer-requests/) (Hard): choose the most transfer requests that leave every building with net change zero.

Honest edges. Problem 1239 is the clearest fit: the include side refuses a word that shares a letter, which is exactly the refusal of this lesson. Problem 1601 fits, but it has no refusal test, so it uses the plain form with an undo and a check at the end. Problem 2706 is a weak fit. Sorting the prices and adding the two smallest is simpler and faster, and I use that as the oracle. It is here only because I did not find a free, unused Easy problem that fits better, and the pairs it searches are the exactly-two case of the budget idea. I did not search beyond the lists I checked for tags and keywords. The standalone solutions do not call the module class. The labels Easy, Medium and Hard are the official ones. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/generate-subsets-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1239: refuse a word that shares a letter"] --> B
 B["1601: include, undo, check at the end"] --> C
 C["2706: weak fit, a sort is simpler"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 2706 Buy Two Chocolates (Easy)

<details>
<summary>Hint 1</summary>
You must buy exactly two chocolates. How many are still needed when a call starts?
</details>

<details>
<summary>Hint 2</summary>
What may the include side check before it takes a chocolate?
</details>

<details>
<summary>Hint 3</summary>
A call looks at one price and returns the smallest total of the chocolates still needed, from that price on. It stops when none are needed, and when fewer prices are left than are needed. It refuses a price above the money left. Return the money minus the smallest total, or the money when no pair fits.
</details>

### 1239 Maximum Length of a Concatenated String with Unique Characters (Medium)

<details>
<summary>Hint 1</summary>
Which words can never be used, whatever else is chosen?
</details>

<details>
<summary>Hint 2</summary>
How can you test in one step whether a word shares a letter with the words already chosen?
</details>

<details>
<summary>Hint 3</summary>
Turn each word into a mask with one bit per letter, and mark a word that repeats a letter as unusable. A call looks at one word and takes the better of leaving it out and including it. It may include the word only when its mask has no bit in common with the mask of the letters used so far. Add the length of the word.
</details>

### 1601 Maximum Number of Achievable Transfer Requests (Hard)

<details>
<summary>Hint 1</summary>
When is a set of requests achievable? What is true for each building?
</details>

<details>
<summary>Hint 2</summary>
Keep a net count for each building. What does including a request do to two of them, and what must happen when the call returns?
</details>

<details>
<summary>Hint 3</summary>
A call looks at one request. To include it, take one from the net count of the first building and add one to the net count of the second, call for the next request, and then undo both. At the end of the requests, the choice counts only if every net count is 0. Return the most included requests, or -1 when the choice is not achievable.
</details>

## Order

Do 1239 first, because it is the form with a refusal test. Then 1601, where the call undoes a change and checks at the end. Then 2706, which is a small exercise in a budget and in stopping a call early. The [ledger](../worked-examples/generate-subsets-ledger.md) works small cases by hand, and the three solutions ([2706](../solutions/buy-two-chocolates-2706.md), [1239](../solutions/concat-unique-1239.md), [1601](../solutions/transfer-requests-1601.md)) embed the byte-for-byte sources the harness checks.
