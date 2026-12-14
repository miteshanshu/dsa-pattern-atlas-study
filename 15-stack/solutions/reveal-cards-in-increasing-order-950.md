[Stack](../README.md) | [Repository root](../../README.md)

# 950. Reveal Cards In Increasing Order

## What the problem asks

A deck of cards with distinct values is face down. The reveal repeats two steps: take the top card and show it, then, if cards remain, move the next top card to the bottom. The problem asks for an ordering of the deck whose reveal shows the values in increasing order, with the first entry of the answer treated as the top of the deck.

The official contract is at https://leetcode.com/problems/reveal-cards-in-increasing-order/ and the examples are `17, 13, 11, 2, 3, 5, 7`, which answers `2, 13, 3, 11, 5, 17, 7`, and a two-card deck `1, 1000`, which answers `1, 1000`.

## Three hints, in order

- The reveal decides the positions in order: the first value shown is the top card, the second value shown is the card that was second from the top after one move, and so on.
- Running the reveal over positions instead of values gives the order in which positions are shown.
- The sorted values, placed into those positions in that order, produce the deck that reveals them in increasing order.

## The solution

The queue holds positions, not values. Each value, smallest first, takes the position at the front, and then the next position moves to the back, which is the same move the reveal makes with cards.

```java
    public static int[] deckRevealedIncreasing(int[] deck) {
        int[] sorted = deck.clone();
        Arrays.sort(sorted);
        Deque<Integer> slots = new ArrayDeque<>();
        for (int i = 0; i < sorted.length; i++) {
            slots.addLast(i);
        }
        int[] answer = new int[sorted.length];
        for (int value : sorted) {
            answer[slots.removeFirst()] = value;
            if (!slots.isEmpty()) {
                slots.addLast(slots.removeFirst());
            }
        }
        return answer;
    }
```

The guard before the move matters: on the last value the queue is empty, and a move with nothing left would be the reveal's step that only runs while cards remain.

## Complexity

Sorting costs `n log n`, and the placement loop does one removal and at most one move per value, so the loop is linear. The space is the sorted copy, the queue of positions and the answer, all linear.

## Where it goes wrong

- Moving the position before placing the value, which shifts every value one slot too far.
- Moving the position when the queue is already empty, which throws on the last value.
- Sorting the answer instead of the values, which loses the reveal order.
- Treating the last entry of the answer as the top of the deck, when the problem says the first entry is.

![Diagram: placing values into reveal positions](../diagrams/qs-solution-950.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the deck"]
 A --> B["Queue the empty slots"]
 B --> C["Place each value in the front slot"]
 C --> D["Move the next slot to the back"]
```

</details>
