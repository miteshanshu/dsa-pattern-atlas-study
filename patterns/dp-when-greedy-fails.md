[Patterns](../README.md) | [Repository root](../README.md)

# The table when greedy fails

![Diagram: fill the fewest coins for every amount](diagrams/dp-when-greedy-fails.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A greedy walk that can lose] --> B[Fill the fewest coins for every amount]
  B[Fill the fewest coins for every amount] --> C[Each amount asks every coin]
  C[Each amount asks every coin] --> D[The target carries the answer]
  D[The target carries the answer] --> E[Right on any system, at the cost of the table]
```

</details>

## Central idea and why it works

When a single greedy choice cannot be trusted, the answer is to stop choosing and start recording. Fill the fewest coins for every amount from one up to the target, and for each amount try every coin: one more than the fewest coins for what is left. The table never guesses, so it is right on any system, including the ones where the walk loses.

On 1, 5, 10 and 25 for 63 the table finds six, the same as the walk, and on 1, 3 and 4 for 6 it finds two where the walk finds three.

The same shape answers problems that are not about coins at all, where what a choice buys depends on where it sits rather than on what it costs: keep the best cost up to each index and let each index either pay for itself or be covered by an earlier choice that reaches it.

## Complexity and when to choose it

The amount times the number of coins, with a table of one entry per amount. Choose it when the system is unknown or known to defeat the walk, when the amount is small enough for the table, or when the problem has a reach that depends on position rather than on price. Where a system is known to suit the walk, the walk is cheaper by the factor of the amount.

## Template implementation

```java
    /** The fewest coins for the amount together with the work the table spent. */
    public static Run table(int[] coins, int amount) {
        int[] fewest = new int[amount + 1];
        Arrays.fill(fewest, Integer.MAX_VALUE);
        fewest[0] = 0;
        int steps = 0;
        for (int reach = 1; reach <= amount; reach++) {
            for (int coin : coins) {
                steps++;
                if (coin <= reach && fewest[reach - coin] != Integer.MAX_VALUE
                        && fewest[reach - coin] + 1 < fewest[reach]) {
                    fewest[reach] = fewest[reach - coin] + 1;
                }
            }
        }
        int answer = fewest[amount] == Integer.MAX_VALUE ? -1 : fewest[amount];
        return new Run(greedy(coins, amount), answer, steps);
    }
```

## Pitfalls

- Initialising the table to zero instead of to a sentinel, which makes every amount look reachable with no coins.
- Filling amounts downwards, so an entry is read before it is known.
- Reporting the sentinel as a number rather than as minus one when the amount cannot be made.
- Assuming the table is the cheaper reading. It is the safer one, and on a large amount it is the slower one.

## Where to read next

- [Greedy on suitable denomination systems](greedy-denomination-systems.md)
- [Minimum Coins](../21-greedy-algorithms/notes/12-minimum-coins.md)
- [2944 Minimum Number of Coins for Fruits](../21-greedy-algorithms/solutions/minimum-number-of-coins-for-fruits-2944.md)
