[Backtracking](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The methods

The lesson class holds three entry points. One returns the whole walk with its strings and its four counters, one returns the strings alone, and one returns how many there are.

The walk starts with an empty builder and both counters at zero. It places an opening bracket while the openings are under the number of pairs, and a closing bracket while the closings are under the openings. When the builder holds two n brackets it copies the string into the answer and returns at once, so the two choices at that call are not counted as refusals.

The counters are the number of calls, the number of brackets placed, the number of choices refused, and the depth, which is the longest builder the walk ever holds and is always two n.

![Diagram: What a call promises](../diagrams/balanced-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pairs from zero to eight"] --> B["Walk returns strings and counters"]
 B --> C["Strings returns the list alone"]
 C --> D["Count returns how many"]
 D --> E["A size outside the range is refused"]
 E --> F["Counters: calls, placements, refusals, depth"]
```

</details>

## The limits

The number of pairs must be between zero and eight. Zero pairs is allowed and gives the one empty string, because an empty text closes nothing it has not opened. A negative number and a number above eight are refused rather than answered, because eight pairs already give a thousand four hundred and thirty strings and a caller who asks for more is asking for a list nobody reads.

## The order

The opening bracket is tried before the closing one at every call, so the strings arrive in the order a dictionary would put them when the opening bracket sorts first. Three pairs give the five strings of the lesson page in that order, and the tests compare the whole list, so the order is part of what is promised rather than a detail of the implementation.

## What is not promised

The counters are not promised to be small, and a reader should not read the call count as a formula. The walk counts a call for every prefix it holds, and a prefix that dies at both choices still counts as one call. The strings are promised as copies, so a caller may change the list it receives without changing any other answer.

## The practice classes

The three practice classes carry their own promises. The depth class answers the deepest nesting of a bracket expression and refuses a null text. The repair class answers how many brackets have to be added to make an expression valid, and refuses a null text and a text with a character that is not a bracket. The boolean class answers the value of a nested expression of and, or and not, and refuses a null text, an empty text and a text with characters left over.
