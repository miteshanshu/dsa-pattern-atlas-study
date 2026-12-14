[Backtracking](../README.md) | [Repository root](../../README.md)

# Ledger for two pairs

## The text

Two pairs, and two strings:

```text
(())   ()()
```

![Diagram: Ledger of two pairs](../diagrams/balanced-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two pairs, empty text"] --> B["Open, then open"]
 B --> C["Close, then close: record"]
 C --> D["Back up and open after the close"]
 D --> E["Record the second string"]
 E --> F["Eight calls, five refusals"]
```

</details>

## The walk call by call

- Call one, empty text. It places an opening bracket, because one opening is under two. The closing bracket is refused, because nothing is open.
- Call two, holding one opening. It places an opening bracket and then a closing bracket, so it makes two placements and refuses nothing.
- Call three, holding two openings. It refuses a third opening, because two is not under two. It places a closing bracket.
- Call four, holding two openings and one closing. It refuses a third opening again, and places the second closing bracket.
- Call five, holding both pairs. The builder is full, so the string is recorded and the call returns without refusing anything.
- Call six, holding one opening and one closing. It places an opening bracket, and refuses a second closing bracket, because one closing is not under one.
- Call seven, holding two openings and one closing. It refuses a third opening and places the second closing bracket.
- Call eight, holding the second string. It records the string and returns.

## The counters

Eight calls, seven placements, five refusals and a depth of four brackets. The seven placements are the two at call two and one at each of the other calls that placed something, and the five refusals are the closing bracket at call one, the third opening at calls three, four and seven, and the second closing bracket at call six.

The published case of three pairs gives twenty two calls, twenty one placements, thirteen refusals and a depth of six. The refusals sit where a call has already used up one of its two choices: at three pairs the walk refuses a fourth opening at every prefix that already holds three, and it refuses a closing at every prefix that holds none.

## What the ledger shows

The refusals are not errors. Each one is a choice that would have broken the rule, and each one is cheaper than building the string and testing it later. The count of refusals is therefore a count of the work the two counters saved, and it grows with the number of prefixes rather than with the number of answers.
