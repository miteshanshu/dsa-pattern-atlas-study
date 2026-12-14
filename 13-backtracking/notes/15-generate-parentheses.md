[Backtracking](../README.md) | [Repository root](../../README.md)

# Generate Parentheses

## The row and what it asks

The row of the PDF is Generate Parentheses and its technique is Balanced State Tracking. A number of pairs is given, and the question is which strings of that many opening brackets and that many closing brackets never close more than they have opened.

Three pairs give five strings:

```text
((()))  (()())  (())()  ()(())  ()()()
```

The walk carries two numbers, the brackets opened so far and the brackets closed so far. An opening bracket may be placed while the first number is under three, and a closing bracket may be placed while the second is under the first. The two numbers decide every choice on their own, so no string that breaks the rule is ever built and nothing has to be taken back. The five strings arrive in twenty two calls, after twenty one brackets are placed and thirteen choices are refused, at a depth of six brackets.

Four pairs give fourteen strings in sixty four calls with sixty three placements and thirty seven refusals at a depth of eight, and five pairs give forty two strings in a hundred and ninety six calls with a hundred and ninety five placements and a hundred and thirteen refusals at a depth of ten.

![Diagram: Generate Parentheses](../diagrams/15-generate-parentheses.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two counters: opened, closed"] --> B["Open while opened is under n"]
 B --> C["Close while closed is under opened"]
 C --> D["Both counters reach n: record"]
 D --> E["A choice the counters refuse is skipped"]
 E --> F["So no string is ever repaired"]
```

</details>

## Why nothing is taken back

Every other lesson in this chapter makes a choice, walks on, and then removes the choice before it returns. This one does not need that removal for correctness, because a choice is tested before it is made: the counters are read first, and a bracket that would close more than it opened, or a sixth opening bracket at three pairs, is never placed at all. The refusal is the whole of the undo.

The string being built is still a builder that grows and shrinks, so the code removes the last character on the way out of a call. That removal only restores the string for the next branch. It never repairs a wrong answer, because a wrong answer is never in the string.

## What the two numbers are worth

The first number is bounded above by the number of pairs, and the second by the first. Between them they hold one fact about the prefix that has been built: how far it is from being finished, and how many closings it still owes. That is enough to answer three questions at once, which is why the same walk can list the strings, count them, and stop at the first one.

The count is the Catalan number of the pairs. One pair gives one string, two give two, three give five, four give fourteen, five give forty two, and the tests hold the walk to that number for every size from one to six by computing it separately.

## The same two numbers elsewhere

The chapter's other rows carry a partial answer that has to be undone. This row carries a measurement that can only go one way, which puts it closer to the three practice problems than to its neighbours: the deepest nesting of a bracket expression is the largest value the first number reaches, the brackets missing from an expression are the closings with nothing open plus the openings left at the end, and a nested boolean expression is read by keeping the position and the brackets around it. The [comparison](../comparisons/balanced-forms.md) page puts those four uses of the same pair of numbers side by side.

## Cost

The calls grow a little faster than the answers. Each answer costs two n placements, and each dead end costs a refusal, so the work follows the number of legal prefixes and not the number of strings alone. For eight pairs that is a thousand four hundred and thirty strings, which is why the class refuses a size above eight rather than answering a walk nobody asked for.

The memory is the builder, whose length is at most two n, plus the recursion, whose depth is two n. Nothing else is kept, because the answers are copied into a list at the leaf and the walk holds no other state.

## What to read next

The [invariant](../explanations/balanced-invariant.md) page argues why every balanced string appears exactly once and why the counters remove no answer, the [contract](../explanations/balanced-contract.md) page states what the lesson code promises, and the [comparison](../comparisons/balanced-forms.md) page puts the four uses of the same two numbers side by side. The [ledger](../worked-examples/balanced-ledger.md) follows two pairs through the walk call by call, and the [practice set](../problem-sets/balanced-practice.md) reads the same counters as a depth, a repair cost and a nested expression.
