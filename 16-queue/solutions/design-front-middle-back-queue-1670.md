[Queue](../README.md) | [Repository root](../../README.md)

# 1670. Design Front Middle Back Queue

## What the problem asks

A queue has to answer seven calls: push at the front, at the middle and at the back, and pop from each of the three, with `size` for the count. The middle of an even sized queue is the frontmost of the two middle positions. Popping an empty queue answers `-1`.

The official contract is at https://leetcode.com/problems/design-front-middle-back-queue/ and its example pushes `1` at the back, `2` at the back, `3` at the middle, `4` at the middle, then pops front, middle, middle, back and front, for the answers `1`, `3`, `4`, `2` and `-1`.

## Three hints, in order

- One list plus an index answers the front and the back cheaply and the middle by scanning, which is linear per call.
- Two deques split the queue into a front half and a back half, so the middle is an end of one of them.
- Keep the front half one longer than the back half when the total is odd, and the frontmost middle is always the last value of the front half.

## The solution

```java
    public void pushMiddle(int val) {
        if (size() % 2 == 0) {
            back.addFirst(val);
        } else {
            back.addFirst(front.removeLast());
            back.addFirst(val);
        }
        balance();
    }

    public void pushBack(int val) {
        back.addLast(val);
        balance();
    }

    public int popFront() {
        if (size() == 0) {
            return -1;
        }
        int value = front.isEmpty() ? back.removeFirst() : front.removeFirst();
        balance();
        return value;
    }

    public int popMiddle() {
        if (size() == 0) {
            return -1;
        }
        int value = front.isEmpty() ? back.removeFirst() : front.removeLast();
        balance();
        return value;
    }
```

Every call ends in `balance`, so the two halves keep their sizes within one of each other and the middle is always at a boundary. A push at the middle into an odd sized queue first moves the front half's last value into the back half, which keeps the new value in the middle position rather than in front of it. A pop at the middle takes the front half's last value, and when the front half is empty the value comes from the back half's first position, which is the only value there is.

```java
    private void balance() {
        int total = size();
        int want = (total + 1) / 2;
        while (front.size() > want) {
            back.addFirst(front.removeLast());
        }
        while (front.size() < want && !back.isEmpty()) {
            front.addLast(back.removeFirst());
        }
    }
```

`balance` is the whole invariant: the front half holds `(total + 1) / 2` values and the back half holds the rest. The two loops move at most one value per call, so every operation stays constant time.

## What it costs

- Each push and each pop touches one end of one deque and then moves at most one value across the boundary.
- The space is one entry per value in the queue.
- The middle is never found by scanning, which is the point of the two halves.

## What the tests check

- The official example, in order, answering `1`, `3`, `4`, `2` and `-1`.
- The middle rule on its own: pushing into an odd sized queue, and popping the middle of an even one.
- Forty random sequences of forty calls against `QueueOracle`, which keeps a plain list and reads the middle by index.

![Diagram: two halves, one middle](../diagrams/qu-solution-1670.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep a front half and a back half"]
 A --> B["The middle is a boundary end"]
 B --> C["Rebalance after every call"]
```

</details>
