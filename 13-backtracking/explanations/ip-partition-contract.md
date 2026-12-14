[Backtracking](../README.md) | [Repository root](../../README.md)

# What the lesson code promises

## The methods

The lesson class holds four entry points. One returns the whole walk with its addresses and counters, one returns the addresses, one returns how many there are, and one answers whether a piece of the text passes the rule.

The walk starts at the first digit with no pieces placed. It tries piece lengths from one to three digits, refuses a piece that breaks the rule, refuses a branch whose digits left cannot fill the slots open, and records an address when four pieces have used every digit.

The counters are the number of calls, the number of pieces examined, the number of pieces refused, the number of branches pruned by the digit count, and the depth, which is the number of pieces on the longest path.

## The limits

The text must be non-empty and made of digits only. Its length must be between four and twelve, because four pieces need at least one digit each and at most three. A null text, an empty text, a text with another character or a text of the wrong length is refused rather than answered.

The walk never changes the text. A string cannot be changed in Java, and the walk only reads it, so a caller can walk the same text again and get the same answer.

![Diagram: What a call promises](../diagrams/ip-partition-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Digits only, four to twelve of them"] --> B["Pieces of one to three digits"]
 B --> C["No leading zero, at most 255"]
 C --> D["Addresses, calls, pieces, refusals, prunes"]
 D --> E["The text is unchanged"]
```

</details>

## What is not promised

The order of the addresses is not part of the promise; it follows the piece lengths. The count form keeps no addresses, so it is the form to use when only the number matters. The existence form answers yes or no and does not say which address it found.

## The practice classes

The three practice classes carry their own promises. The email class answers how many addresses receive mail after the local part is normalised, and refuses a null list, an empty entry or an entry without both parts. The coordinate class answers every way to write the digits as two numbers, and refuses a text shorter than four characters. The additive class answers whether the digits form an additive sequence, and refuses a null text or fewer than three digits.
