[Patterns](../README.md) | [Repository root](../README.md)

# Queue-Based Simulation

## Central idea and why it works

A simulation that slides a window keeps the items of the window in a queue and the window's balance in one number. Offering the next item adds its value to the balance, and while the balance is wrong the front of the queue is dropped and its value taken back out. The queue is therefore not a record of what happened: it is the state that makes the drop possible, because the item that leaves is the oldest one in the window.

The rules:

- Keep the window's items in a queue and the window's balance beside it, and update both on every offer.
- Offer the next item, add its value to the balance, and test the balance.
- While the balance is wrong, drop the front and take its value back out, which restores the balance of the smaller window.
- Stop when the window is the size the question needs, or when the items run out.

## Complexity and when to choose it

Each item is offered once per pass and dropped at most once, so the offers and polls together are linear in the items, whatever the number of drops. A pass over two laps offers each item twice, which is still linear.

Choose it when the answer is a window that has to stay valid rather than a single value, and when the drop is what moves the window forward. Choose a running sum alone when the window is fixed in size, and a heap when the item that leaves is the smallest rather than the oldest.

## Template implementation

The row's engine: the window's loop, which offers the next stop, drops the front while the tank is dry, and answers when the window is the whole ring.

```java
        while (next < 2 * stops) {
            int stop = next % stops;
            window.offer(stop);
            stats.recordOffer(window.size());
            tank += tour.net(stop);
            next++;
            while (tank < 0 && !window.isEmpty()) {
                int dropped = window.poll();
                stats.recordPoll();
                tank -= tour.net(dropped);
                stats.recordReset();
            }
            if (window.size() == stops) {
                stats.recordStart();
                stats.recordStep();
                return new TourResult(window.peek(), stops);
            }
        }
```

## Where it goes wrong

- Dropping the front without taking its value back out of the balance, which leaves the window and the balance disagreeing.
- Adding the new item's value after testing the balance, so a window that has just gone wrong is reported as valid.
- Offering the item again after it has been dropped, which counts it twice and can hide the drop.
- Testing the window's width before the drops, which reports a window that is not yet valid.
- Reading the answer from the last item offered rather than from the front of the queue.

![Diagram: a window, its balance, the drop](diagrams/queue-based-simulation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Stops wait in a line"]
 A --> B["The window keeps its balance"]
 B --> C["A dry tank drops the front"]
```

</details>
