[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one walk

The three problems on this page each read a chain once and answer something about its values: how many runs of wanted values it holds, which two nodes sit at matching distances from the two ends, and where its peaks and valleys are. All three are Medium, and the page says where each fits the row and where it does not.

![Diagram: The practice route](../diagrams/sel-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Search a chain by value"] --> B["817: a membership set"] --> C["1721: two positions at once"] --> D["2058: compare each node with its neighbours"] --> E["Each checked against a reference"]
```

</details>

## Medium: 817, Linked List Components

A chain of unique values and an array that is a subset of them are given. The answer is the number of maximal runs of nodes whose values are all in the array. The work is one walk with a set built from the array, and one boolean that says whether the previous node was wanted: a wanted node that follows an unwanted one starts a run. The official cases answer two from zero to three with zero, one and three wanted, and two from zero to four with zero, three, one and four wanted.

This is the row's search with a set instead of a comparison, and it fits well. The page states its method: the answer is checked against a reference that marks each node as wanted or not and counts the starts of runs, on the official examples and on four hundred random chains with random subsets.

## Medium: 1721, Swapping Nodes in a Linked List

The values of the kth node from the beginning and the kth node from the end are swapped, and the head is returned. One walk finds the first of them and a second walk with a gap of k minus one steps finds the second, which is the same gap the previous row's problem 19 used to remove a node from the end. Here nothing is removed: only two values are written.

This fits the row weakly, and the page says why: the search is by position, not by value, so the walk counts nodes instead of comparing them. The page states its method: the answer is checked against an array whose two positions are swapped, on the official examples and on four hundred random chains with every valid k.

## Medium: 2058, Find the Minimum and Maximum Number of Nodes Between Critical Points

A critical point is a node that is larger than both of its neighbours or smaller than both. The answer is the smallest and the largest distance between critical points, or minus one and minus one when there are fewer than two. One walk does it with three references, previous, current and the next of current, and it keeps the position of the first critical point, the position of the last, and the smallest gap seen.

This is the row's walk with a comparison that looks at three nodes at once, and it fits well. The page states its method: the answer is checked against a reference that records the positions of all critical points and reads the two distances off that list, on the official examples and on four hundred random chains of values between one and nine.

## What the three do not do

None of them is solved by copying the lesson class. The first needs a set rather than a comparison, the second searches by position with two pointers, and the third compares a node with both of its neighbours. The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which each page describes.

## Why there is no Easy problem

Every free Easy problem about reading a chain is already used by one of the two repositories: 1290 in the Atlas, 876 in both, 203 and 234 in the Handbook, and 237 in this chapter. The three picks above were checked against both repositories' practice records and solution files, and the page says so rather than reaching for a problem that is already taken.

## How to work through them

Start with 817 and write down what has to be remembered between two nodes before writing any code. Then do 2058 and note that the walk needs the node after the current one as well as the one before. Leave 1721 last, and before reading the solution ask why the second pointer starts at the head rather than at the first node.
