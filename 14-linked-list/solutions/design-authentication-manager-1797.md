[Linked List](../README.md) | [Repository root](../../README.md)

# 1797 Design Authentication Manager

## What the problem asks

A manager with a fixed token lifetime. A generate creates a token at a given time, a renew extends a token that is still alive and does nothing when it is not, and a count returns how many tokens are alive at a given time. A token that expires at time t is gone before anything else at time t. The official statement is at https://leetcode.com/problems/design-authentication-manager/ and the class and method names are the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The count only needs a number, so keep a map from token to its expiry and the count is the map's size after the dead tokens are gone.

</details>

<details>
<summary>Hint two</summary>

Deciding which tokens are dead needs an order by expiry, and a heap gives the earliest expiry first.

</details>

<details>
<summary>Hint three</summary>

A renewal changes a token's expiry, so the heap will hold entries that are out of date; when one comes out, check it against the map before removing anything.

</details>

## The solution

Two structures, exactly as the row teaches. A map from token to expiry answers whether a token is alive, and a heap ordered by expiry answers which token dies next. Every call purges first, so the map never holds a token that is already dead when the call is answered.

The purge pops expiries that are at or before the current time. Each popped entry carries the token and the expiry it was pushed with, and it is only acted on when the map still holds that same expiry for that token. A renewal pushes a new entry and leaves the old one in the heap, so the old one is skipped when it surfaces: the map's expiry no longer matches it. That is the stale entry trick, and it is what keeps a renewal constant time instead of a search through the heap.

The expiry rule is the detail that decides correctness. The comparison is at or before, not before, because a token that expires at time t must be gone before a renew or a count at time t. A renew of a token that expires exactly now is therefore ignored, which the second test checks.

![Diagram: A map of expiries and a heap of them](../diagrams/lru-solution-1797.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Generate stores an expiry"]
 A --> B["Renew only a live token"]
 B --> C["Purge before each call"]
 C --> D["Expiry beats the action"]
 D --> E["The heap drops stale stamps"]
```

</details>

## Complexity

A generate is a map insert and a heap push, which is logarithmic in the number of live and stale entries. A renew is a lookup, an insert and a push, also logarithmic. A count is the purge plus the map's size, and the purge is charged to the entries it removes, so across any sequence of calls the purging is linear in the entries pushed.

The space is one map entry per live token plus the heap entries, which include the stale ones a renewal leaves behind.

## Where it goes wrong

- Comparing with before instead of at or before, which lets a token live one instant too long.
- Renewing a token without checking that it is alive, which revives a dead token.
- Pushing the new expiry but never discarding the old heap entry, which makes the purge remove a live token when the stale entry surfaces.
- Removing a token when a stale entry surfaces without comparing the expiry it was pushed with, which is the same bug from the other side.
- Counting the map's size without purging first, which counts tokens that have already died.


