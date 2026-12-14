[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one search

## The list

The chain holds three, one, four, one, five, and it is never changed by this lesson. Its size is five, its tail is the five, and every number below is a count of nodes read and values compared during one call.

## Finding the value four

The walk starts at the head with the position at zero. It reads three, which is not four; it reads one, which is not four; it reads four, which is the match, and stops. Three nodes read, three values compared, and the answer is position two. The two nodes after the match are never touched, which is the whole saving of a search that may stop early.

## Finding a value that is not there

The value nine is searched for. The walk reads three, one, four, one and five, compares each with nine, reaches nothing and answers minus one. Five nodes read, five comparisons, and the cost is the length of the chain. This is the case that sets the worst case of the lesson: an absent value costs the whole chain however the loop is written, unless the chain is in order.

## Counting the ones

The value one appears twice, at position one and at position three. Neither a count nor a last match may stop at the first of them, so the walk reads all five nodes and compares all five, answers two for the count and three for the last position. The two calls cost exactly what the absent search cost, which is the point: the answer depends on the whole chain.

## Starting part way in

A search from position two for the value one reads the first two nodes without comparing them, then compares from the third. It reads four nodes in all and compares two, and the answer is position three. The two extra steps are the price of not copying the tail of the chain into a second list.

## The smallest and the largest

The smallest is one, at position one, and the largest is five, at position four. Each call reads all five nodes, and each compares four times, because the first node is the starting best and is not compared with anything. A tie is answered by the first position that holds the extreme, which is why the smallest is position one and not position three.

## The sorted chain

On one, two, four, seven, nine the search for seven reads four nodes and stops on the match. The search for five reads one, two, four and then seven, which is larger than five, so it stops and answers minus one after four visits rather than five. The search for nine reads all five, because the match is the last node. The early stop is worth one visit here and would be worth far more on a long chain.

## The sentinel

The search for four with a sentinel reads three nodes and stops on the match, exactly as the ordinary search does. The search for nine reads the five real nodes and then the sentinel, so six visits and six comparisons, and answers minus one because the node it stopped on is the sentinel and not a node of the chain. The chain is restored before the call returns: its size is still five, its tail is still the five, and nothing follows the tail.

![Diagram: The ledger](../diagrams/sel-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Build three, one, four, one, five"] --> B["Find four"] --> C["Find nine"] --> D["Count the ones"] --> E["Find the smallest"] --> F["Search the sorted chain"] --> G["Search with a sentinel"]
```

</details>

## What the ledger says

Every number in the demo is a count of nodes read and values compared, and the shape of the cost is the stopping rule. A search that may stop early costs the position of the match plus one. A search whose answer depends on the whole chain costs the length. A search that starts part way in costs the start plus the position. A search of a sorted chain costs at most the length and can cost less. The sentinel costs one visit more than the ordinary walk when nothing matches, and the same when something does.
