[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the postfix evaluation row

## What the row already holds

The row's own question is the value of a postfix string, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks use a stack of values in two other settings: a boolean tree read children first, and a bracket string split into two halves.

## Pick one: 2331 Evaluate Boolean Binary Tree, Easy

A full binary tree whose leaves are zero or one and whose inner nodes are two for OR or three for AND, and the answer is the value of the root. The official examples are a tree that evaluates to true and a single leaf that evaluates to false. The official statement is at https://leetcode.com/problems/evaluate-boolean-binary-tree/ and the method name evaluateTree follows the official template. The platform supplies a TreeNode; the repository mirrors it as BoolNode so the evaluation can be checked here.

The lesson is the row's order without a string: a parent can be evaluated only after both children, which is exactly the postfix order, so one stack of values holds the finished children and a node's value is one pop or two.

## Pick two: 1111 Maximum Nesting Depth of Two Valid Parentheses Strings, Medium

A valid bracket string, and the answer is a labelling of its characters into two subsequences that are both valid and whose larger depth is as small as possible. The official examples are `(()())` and `()(())()`. The official statement is at https://leetcode.com/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/ and the method name maxDepthAfterSplit follows the official template.

The lesson is the row's counting with two stacks instead of one: the depth of a bracket is the size of the open stack, and sending the odd depths to one side and the even depths to the other halves the peak, which is the best possible because some bracket has to reach the deepest level.

## How the two fit the row

- 2331 needs a value stack because a parent waits for two children, which is the row's operator and its two pops.
- 1111 needs the depth of the open stack, which is the row's stack with the values replaced by a count.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Write the postfix order of the nodes in the first official 2331 example and evaluate it with one stack.
2. Say why a leaf is evaluated the moment it is reached and an inner node is not.
3. Trace 1111 on `(()())` and write the depth of every bracket.
4. Say why no labelling can keep the larger depth below half of the deepest level.

![Diagram: Two stacks of values](../diagrams/ev-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2331 reads a tree"]
 A --> B["1111 counts a depth"]
 B --> C["Both keep one stack"]
```

</details>

