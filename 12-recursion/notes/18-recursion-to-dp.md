# Recursion to DP

[Recursion](../README.md) | [Repository root](../../README.md)

## The same question asked twice

A recursion asks a question about a state, and it can ask the same question many times. The PDF row is Recursion to DP and names one technique, Memoization of Repeated States. A state is everything that the answer of a call depends on. When two different paths of calls reach the same state, the second call repeats the work of the first. Memoization keeps the answer of a state the first time it is computed and returns it when the state is asked for again. This is the first step from a recursion to dynamic programming: the recursion stays as it is, and a table is added.

The lesson uses the binomial number C(n, k), the number of ways to choose k things from n. The rule is C(n, k) = C(n - 1, k - 1) + C(n - 1, k), and C(n, 0) and C(n, n) are 1. A state is the pair (n, k). The plain recursion for C(5, 2) makes 19 calls, and the calls ask for 11 different pairs. For example the pair (3, 1) is asked for twice, once through (4, 1) and once through (4, 2). With a table keyed by the pair the same answer needs 13 calls, which is 1 for the first call and 2 for each of the 6 pairs that are not base cases.

![Diagram: Recursion to DP](../diagrams/18-recursion-to-dp.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Plain recursion asks the same state twice"] --> B
 B["Name the state: every input the answer uses"] --> C
 C["Table keyed by the whole state"] --> D
 D["Ask the table first, store after computing"] --> E
 E["Each state is solved once"] --> F
 F["The table is the base of a bottom-up version"]
```

</details>

## What a state must contain

The key of the table has to name every value that the answer depends on, and nothing that it does not depend on. For C(n, k) both n and k change the answer. A table keyed by n alone looks like it works, since n goes down by one in each call, but the pair (6, 2) then gets the stored answer of some other pair of the row 6. The class has `binomialWrongKey` for this: it returns 10 for C(6, 2) when the right answer is 15. The calls would still be few, so only a check against an independent method shows the mistake.

The key must also leave out what does not matter. A call that carries the path it came by, for example the list of the choices so far, has a different value in every call, and then nothing repeats. The state should be the part of the call that decides the rest, and the path is kept outside of it.

## Counting states instead of calls

The cost of the memo version is the number of different states, times the work that one state does. For C(n, k) the states are at most (n + 1) times (k + 1), and each state that is not a base case makes two calls, so the memo makes 1 plus 2 times the number of such states. For C(24, 12) the plain recursion makes 5,408,311 calls. The memo makes 289. For C(60, 30), which is 118264581564861424, the memo makes 1801 calls on 960 different states, and the plain recursion would make more than 2 times 10 to the 17.

## What the lesson shows

The class `RepeatedStates` has the plain recursion with a count of calls and a set of the pairs asked for, the memo version, and the wrong key. The template `RepeatedStatesTemplate` is a table over a state of two indexes, a rule that says how a state is computed from other states, and counters of calls and of states.

## Three questions to ask a recursion

1. What is the state, and which of its parts change the answer?
2. Does the call tree ask for one state more than once? Draw a small case and look.
3. How many different states are there, and how much work does each one do?

## Where the table is used

In problem 1646 the state is an index of the generated array, and an index is asked for again by the next indexes. In problem 120 the state is a cell of the triangle, and a cell is reached by two paths from the row above. In problem 312 the state is an interval of balloons, and an interval is met after every order of the bursts that is made outside of it. The practice page says which of them really needs the table.

## Mistakes worth naming

- A key that leaves out a value that the answer depends on, so a wrong answer is reused.
- A key that includes the path, so no state repeats and the table only costs space.
- An empty mark that can be a real answer, for example 0 when 0 is possible, so the table treats a stored answer as missing or the other way round.
- Storing an answer before it is complete.
- Expecting the table to make a deep recursion safe: Java still keeps one frame for each call that waits.

## Habits that keep it correct

- Write the state and the empty mark in one sentence before the code.
- Compute a small case by hand and by the plain recursion, and compare with the memo.
- Count the different states and the calls, and see that the calls are about the number of states times the work of one.
- Check the memo against an independent method that does not use the same table.

## Questions to answer before moving on

- Which pairs does the plain recursion for C(4, 2) ask for twice?
- Why is a key made of n alone wrong for C(n, k)?
