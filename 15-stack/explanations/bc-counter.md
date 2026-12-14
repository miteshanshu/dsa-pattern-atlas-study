[Stack](../README.md) | [Repository root](../../README.md)

# The counter, character by character

## One number and one reset

The counter holds the balance: plus one for an opener, minus one for a closer. A balance of zero means every closer read so far has had an opener. A balance above zero is that many openers still waiting.

The only decision in the pass is what to do when the balance would go below zero. The row pays for that closer with an added opener, adds one to the before count, and sets the balance back to zero. Setting it back is not bookkeeping, it is the repair: the added opener is the one this closer closed, so the rest of the string starts from level.

## Why the total is the dips plus the final balance

Every dip below zero is one closer with no opener, and each of those needs exactly one opener in front of it. At the end, the balance is the number of openers still waiting, and each of those needs exactly one closer after it. The two groups do not overlap, because a character that was paid for by a before addition cannot also be an opener waiting at the end.

That is the argument. The tests check the arithmetic on every string rather than trusting the argument alone.

## What the pass records

- The before count, which is the number of dips.
- The final balance, which is the after count.
- The lowest balance, which is how far below zero the string went before any reset.
- The reads, which is always the length.

The lowest balance is kept because it separates two strings that both have one dip. A single closer at the start dips to minus one. Two closers in a row also dip to minus one, because the first one is paid for and the balance returns to zero before the second is read.

## What it costs and what it cannot do

One read per character and four integers, so the time is the length and the space is constant. That is as small as a pass over the string can be.

What it cannot do is the last row's question. With three bracket types a string can never dip below zero and still be broken, because open round, open square, close round, close square has no dip and is not balanced. A single number cannot see the type of the opener a closer took, and that is exactly why the previous row needed a stack.

![Diagram: One number runs along](../diagrams/bc-counter.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One number runs along"]
 A --> B["An opener adds one"]
 B --> C["A closer takes one away"]
 C --> D["A dip below zero is recorded"]
 D --> E["The dip is an insertion"]
```

</details>

## When the counter is the right tool

Choose the counter when the string has one bracket type and the question is a count rather than a structure: how many to add, how many to remove, how many swaps, how deep the nesting went. Choose the stack when a closer has to be matched to a particular opener.

Both practice problems on this row use the counter, one of them with a step of two characters, and the solution pages show the two adjustments.
