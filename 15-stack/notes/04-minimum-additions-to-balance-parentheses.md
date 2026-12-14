[Stack](../README.md) | [Repository root](../../README.md)

# Minimum Additions to Balance Parentheses

## The row and what it asks

This row keeps the matching pass from the last one and asks a different question about the same kind of string: not whether it balances, but how many characters have to be added before it does. The source maps the row to one technique label, Balance Counter / Stack.

The answer is a count of two kinds of missing character. A closer that arrives with nothing open needs an opener in front of it, and an opener still open at the end needs a closer after it. Adding exactly those characters, at those two places, balances the string, and the row shows that nothing smaller does.

Two routes reach the same count and the row compiles both. One keeps a single number, the balance of openers over closers, and records every dip below zero. The other keeps the stack of openers, records every closer that found it empty, and adds what is left on the stack at the end. The routes cannot disagree, and three hundred random strings check that they do not.

## Why one number is enough here

The last row needed a stack because three bracket types can have the right counts and the wrong order. This row has one bracket type, so there is no order left to get wrong: a string of round brackets is balanced exactly when no prefix has more closers than openers and the two totals are equal. That is a statement about one running number.

The row states the limit plainly. The counter is correct for one type and wrong for three, and the stack route is the one to keep when a string has more than one.

## The two needs

- A closer with nothing open. Nothing added after it can help, because the closer has already been read, so the missing character is an opener before it.
- An opener with nothing closing it. Nothing added before it can help either, so the missing character is a closer after it.

The two needs are counted apart and then added, because they are additions at different places. The row calls them the before count and the after count, and the demo prints them next to the total.

![Diagram: Count what is missing](../diagrams/04-minimum-additions-to-balance-parentheses.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count what is missing"]
 A --> B["A lone closer needs an opener"]
 B --> C["An opener left needs a closer"]
 C --> D["The two counts add up"]
```

</details>

## The lesson strings

Five strings, each read once by each route.

- Two characters, close then open: the first closer finds nothing open and the opener at the end is left, so two additions, one before and one after.
- Four characters, two closers then two openers: the same two needs twice over, so four additions, two before and two after.
- Three characters, open close close: the pass dips once at the last character, so one opener goes in front, and the repaired string is two nested pairs.
- Three openers: nothing dips, and three closers go after, so three additions.
- A balanced pair: nothing at all.

The counter reads every character once, so its read count is the length: two, four, three, three and two. The stack pushes one per opener and pops one per match, so the close then open string pushes once and never pops, and the open close close string pushes once and pops once.

## The dip and the balance

The counter records the lowest balance it reached as well as the number of dips, because the two numbers answer different questions. The dip count is how many openers have to go in front. The lowest balance is how far below zero the string went, which is minus one for a single dip and also minus one for two closers in a row, because the balance is reset after each dip.

That reset is the whole trick: once a closer has been paid for with an added opener, the balance returns to zero, so a later opener counts as an opener rather than as a repayment of the old debt.

## What the answer has to keep true

- The five lesson strings give two, four, one, three and zero, and both routes agree on every one.
- The before count plus the after count equals the total on every string.
- Random strings agree with a table that fills in both counts, on three hundred cases, for each route.
- Adding the characters the routes ask for, at the two places, leaves a string that needs nothing, on two hundred random strings.
- Taking one of those additions away leaves a string that needs at least one, on a hundred random strings, so the count is the least and not merely enough.
- The lowest balance is never above zero, and it is zero exactly when the pass never dipped.

## Where this goes next

The next row stops counting and starts waiting. The monotonic stack keeps the values that are still waiting for a later, larger value, which is the same structure with a rule about when to pop.
