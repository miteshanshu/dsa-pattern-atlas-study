# Why the memo gives the right answer and few calls

[Recursion](../README.md) | [Repository root](../../README.md)

This page proves that a table keyed by the whole state returns the same answer as the plain recursion, and that the calls are at most 1 plus the work of the states.

![Diagram: the invariant](../diagrams/repeated-states-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Claim: a stored answer is the answer of its state"] --> B
 B["Answer depends only on the state"] --> C
 C["Store only after computing"] --> D
 D["So a later call may reuse it"] --> E
 E["Calls: 1 + work of the solved states"]
```

</details>

## What the plain recursion promises

Let f(s) be the answer of state s given by the rule: f(s) is a base value, or a combination of f(s1), f(s2) and so on for states that are smaller by some measure that goes down in every call. The recursion stops since the measure cannot go down forever. For C(n, k) the measure is n.

## The invariant

At every moment, each entry of the table that is filled holds f(s) for its own state s. The table is empty at the start, so the claim holds. A call for the state s that finds an entry returns it, and the claim says that it is f(s). A call that finds none computes the value by the rule from calls on smaller states. By induction on the measure, those calls return f(s1), f(s2) and so on, so the value is f(s). It is stored after it is computed, and the claim holds again. So the first call returns f(s) for the state that it was asked.

## Why the key has to be the whole state

The proof used that the answer of a call depends only on its state. A key that names fewer values than the answer depends on merges two states s and t with different answers. A stored f(s) can then be returned for t, and the claim fails. A key that names more values than the answer depends on only splits one state into many, and the answer stays right, but the table is larger and the calls repeat.

## The count of calls

Each state is computed once, because after that its entry is filled. A computed state makes as many calls as its rule has parts, which is 2 for C(n, k) unless it is a base case. Every call except the first one is made by a computed state. So the calls are 1 plus the sum of the parts of the computed states, which is 1 plus twice the number of computed states for C(n, k). The tests compare this number with a count of the states made by a queue and not by a recursion, for 800 random pairs with n up to 24.

## The plain count

The plain recursion has a leaf for every unit that adds up to the answer, since each base case returns 1. So C(n, k) has C(n, k) leaves, and a binary tree with L leaves has 2L - 1 nodes. The plain recursion makes 2 C(n, k) - 1 calls, which the tests check against a product of fractions for 800 random pairs. For C(24, 12) that is 2 times 2704156 minus 1, which is 5408311.

## What the proof does not prove

It does not prove the three practice solutions. They have their own arguments on their pages. It does not show that the number of states is small: that is a fact about each problem. And it does not apply to a rule that reads something that changes between calls, such as a list that is changed and not restored.
