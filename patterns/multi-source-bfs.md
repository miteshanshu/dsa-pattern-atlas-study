[Patterns](../README.md) | [Repository root](../README.md)

# Multi-Source BFS

## Central idea and why it works

A breadth-first walk spreads outwards one layer at a time. The usual form starts from one cell, but nothing in the walk requires that: put every source in the queue before the first pass and the walk spreads from all of them at once. The first source to reach a cell is the nearest one, so the layer a cell comes out in is its distance to the nearest source, with no comparing and no second walk.

That is the whole of it. A grid of oranges with several rotten cells, a grid of land with many land cells, the shore of an island that has to be bridged: each is the same walk with a different set of starting cells. The queue does the comparing because the rings it spreads are one layer apart, so the ring that arrives first is the closest.

The rules:

- Queue every source before the first pass, and mark each one as it is queued so nothing queues it again.
- Read the queue's width at the top of each pass, and spread exactly one layer from that many cells.
- Mark a cell as it is queued, not as it is taken, so each cell enters the queue once.
- Count the passes that reach something new, because each of them is one step of distance.
- Answer from what is left at the end: a cell that was never reached is the case that turns a number into `-1`.

## Complexity and when to choose it

Each cell is queued once and taken once, and each take looks at four neighbours on a grid or a degree's worth on a graph, so the walk is linear in the cells plus their links. The space is one mark per cell plus a queue no wider than one layer, and no distance table at all when the layer count is the answer.

Choose it when the question is about the nearest of many things: minutes until everything is turned, the farthest cell from any of them, or the gap between two regions. Choose the single-source form when there is one start and the answer is a distance from it, and relaxation when the walk has to be written without a queue at all. Choose a stack when the question is about one path rather than the nearest source.

## Template implementation

The row's walk: queue every rotten cell, then spread one layer per minute and answer `-1` when a fresh cell is left.

```java
    public static int minutes(Grid grid, RottingStats stats) {
        if (grid == null) {
            throw new IllegalArgumentException("grid must not be null");
        }
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        boolean[] seen = new boolean[grid.size()];
        IntQueue frontier = new IntQueue();
        int fresh = 0;
        for (int cell = 0; cell < grid.size(); cell++) {
            int value = grid.at(cell);
            if (value == FRESH) {
                fresh++;
            } else if (value == ROTTEN) {
                seen[cell] = true;
                frontier.offer(cell);
                stats.recordSource();
                stats.recordEnqueue();
            } else if (value != EMPTY) {
                throw new IllegalArgumentException("a cell is empty, fresh or rotten");
            }
        }
        stats.recordFresh(fresh);
        int[] around = new int[4];
        int minutes = 0;
        while (!frontier.isEmpty()) {
            int width = frontier.size();
            for (int i = 0; i < width; i++) {
                int cell = frontier.poll();
                stats.recordDequeue();
                int found = grid.neighbours(cell, around);
                for (int k = 0; k < found; k++) {
                    int next = around[k];
                    if (seen[next] || grid.at(next) != FRESH) {
                        continue;
                    }
                    seen[next] = true;
                    fresh--;
                    frontier.offer(next);
                    stats.recordEnqueue();
                }
            }
            stats.recordLayer(width);
            if (!frontier.isEmpty()) {
                minutes++;
            }
        }
        return fresh == 0 ? minutes : -1;
    }
```

## Where it goes wrong

- Walking from one source and calling it the answer, which reports the distance to that source rather than to the nearest one.
- Forgetting to mark the sources, so the first layer queues them again and they are counted twice.
- Adding a source after the first pass has started, which gives it a head start in a walk that has already counted a layer.
- Counting the sources' pass as a step of distance, which reports every answer one too large.
- Counting the last pass, which reached nothing, as a step of its own.
- Testing whether anything is left before the walk instead of after it, so a grid that can never be finished answers zero.
- Answering the number of minutes even when a cell was never reached, which hides the case the question asks about.
- Comparing distances against zero rather than against unknown, so a cell at distance zero is treated as unreached.

![Diagram: the pattern in three steps](diagrams/multi-source-bfs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Many starts at once"]
 A --> B["One queue, one layer"]
 B --> C["First arrival wins"]
```

</details>
