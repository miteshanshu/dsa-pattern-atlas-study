# 2039. The Time When the Network Becomes Idle

## The statement

A network of servers joined by channels, a master at nought, and a patience per data server. Each data server sends at second nought and resends every patience seconds until the reply to its first message comes back. Say the first second in which no message is travelling.

The official examples answer eight for a line of three servers with patience nought, two and one, and three for a triangle of three servers with patience nought, ten and ten.

## Hints

Every message takes the shortest route, so the first thing the problem needs is the distance from the master to every server.

The reply to a message sent at second t arrives at t plus twice the distance, so a server at distance d stops sending once its round trip of twice d has passed.

The last send is the largest multiple of the patience that is still below the round trip, and the answer is one more than the latest reply over every server.

## The solution

The channels are undirected, so each pair adds one entry to each of its two rows, and the walk from the master gives the distance to every server in one pass.

The per-server arithmetic is the problem's own, and the row keeps it to three lines.

```java
            int trip = 2 * distance[i];
            int sent = idle(trip, patience[i]);
            int arrival = sent + trip;
```

The last send is the largest multiple of the patience below the round trip, and it is written once so the loop stays readable.

```java
    private static int idle(int trip, int wait) {
        return ((trip - 1) / wait) * wait;
    }
```

Subtracting one before dividing is what keeps a send that lands exactly on the round trip from counting, because a reply that arrives at that second means the server has already stopped.

The answer is the latest arrival over all servers, plus one, because the network is idle in the second after the last reply lands.

## What it costs

One pass to build the lists, one walk for the distances, and one pass over the servers for the arithmetic, so the whole answer is linear in the servers and the channels. The space is the lists, one distance per server and the queue.

![Diagram: from channels to distances to the idle second](../diagrams/bfs-solution-2039.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Channels] --> B[Undirected lists]
    B --> C[Walk from master]
    C --> D[Distance per server]
    D --> E[Round trip is twice d]
    E --> F[Last send below it]
    F --> G[Latest reply plus one]
```

</details>

## Where to read next

- [The row itself](../notes/04-breadth-first-search.md).
- [The other practice problem](count-the-number-of-complete-components-2685.md).
- [The practice route](../problem-sets/bfs-practice.md).
- [Chapter 24](../README.md).
