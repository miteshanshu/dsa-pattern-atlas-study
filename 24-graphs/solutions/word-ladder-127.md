# 127 Word Ladder

## The problem

Given two words and a list, find the number of words in the shortest chain from the first to the second, where each step changes exactly one letter and every word after the first is in the list. The official examples answer five words for a list that contains the ending word, and zero for the same list without it.

## The route

Treat each word as a vertex and a one-letter change as an edge. The chain length is the walk's layer number, so a breadth-first walk answers the fewest words. The graph is not stored: a word's neighbours are produced by replacing each letter in turn and keeping the results that are in the list.

## The pass

```java
        while (!queue.isEmpty()) {
            int size = queue.size();
```

## Why the answer counts words

The source is counted before the walk begins and each layer adds one word, so a chain of one step answers two words. Returning the number of steps instead is the mistake the official first example catches: it answers four steps and five words.

## The official examples

- The first list contains the ending word, and the chain runs through four one-letter changes, so the answer is five.
- The second list is the same without the ending word, so no chain ends there and the answer is zero.

## Costs

Each word is expanded once and each expansion tries every letter in every position, so the work is the number of words times their length times the alphabet. The seen set keeps a word from being expanded twice.
![Diagram: the ladder from hit to cog](../diagrams/spath-solution-127.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["hit"] --> B["hot"]
    B --> C["dot"]
    C --> D["dog"]
    D --> E["cog"]
```

</details>
