# Practice: a ladder and two colours

## 127 Word Ladder

A beginning word, an ending word and a list of words. Each step changes one letter, and every word used after the first must be in the list. How many words are in the shortest chain?

The graph is never built. A word's neighbours are the words of the list one letter away, and the walk generates them as it needs them. The answer counts words rather than steps, so the source is counted before the walk starts.

## 1129 Shortest Path with Alternating Colors

Nodes numbered from zero, some edges red and some blue, and a walk whose edges take turns by colour. For every node, how few edges reach it?

The state is not the node alone. A node reached by a red edge can leave by a blue one and the other way round, so a node is reachable twice and both arrivals have to be kept. That is the row's distance array with a second index, and the queue carries the colour along with the node.

## What each one adds

The ladder is the row's walk over a graph that exists only as a rule. The colours are the row's walk over a graph whose state is larger than its vertices. Neither changes the walk; both change what a state is.
![Diagram: a ladder and two colours](../diagrams/spath-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Words one letter apart"] --> B["Chain hit to cog"]
    B --> C["Nodes with red and blue edges"]
    C --> D["Colours must alternate"]
```

</details>
