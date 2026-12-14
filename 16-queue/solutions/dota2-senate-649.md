[Queue](../README.md) | [Repository root](../../README.md)

# 649. Dota2 Senate

## What the problem asks

A string of `R` and `D` describes a senate in seating order. Each senator in turn may ban one senator of the other party, and a banned senator never acts again. The party with a senator still able to act at the end wins, and the answer is `Radiant` or `Dire`.

The official contract is at https://leetcode.com/problems/dota2-senate/ and its examples answer `Radiant` for `RD` and `Dire` for `RDD`.

## Three hints, in order

- Simulating the string with a ban array and rescanning from the front each round is correct and slow, because every round walks the whole string.
- Only the order of the positions matters, so each party can keep a queue of the positions of its own senators.
- Compare the two fronts: the smaller position acts first, bans the other, and moves to the back of its own queue with its position raised by the length of the string, which means the next round.

## The solution

```java
    public String predictPartyVictory(String senate) {
        Deque<Integer> radiant = new ArrayDeque<>();
        Deque<Integer> dire = new ArrayDeque<>();
        for (int i = 0; i < senate.length(); i++) {
            if (senate.charAt(i) == 'R') {
                radiant.addLast(i);
            } else {
                dire.addLast(i);
            }
        }
        int n = senate.length();
        while (!radiant.isEmpty() && !dire.isEmpty()) {
            int r = radiant.removeFirst();
            int d = dire.removeFirst();
            if (r < d) {
                radiant.addLast(r + n);
            } else {
                dire.addLast(d + n);
            }
        }
        return radiant.isEmpty() ? "Dire" : "Radiant";
    }
```

The two queues hold positions in seating order, and the front of each is the next senator of that party to act. Taking one from each and comparing them is the round: the earlier position acts, so the later one is banned and is never put back, while the acting senator goes to the back with `n` added to its position. Adding `n` is what turns a position into a position in the next round without a second counter, so the two queues keep one order for all rounds.

The loop ends when one queue is empty, and the empty one is the party that ran out of senators.

## What it costs

- Each senator is queued once and removed once, so the time is linear in the length of the string.
- The space is one position per senator across the two queues.
- No round is ever rescanned, because the queues carry the round order themselves.

## What the tests check

- The two official examples, `RD` and `RDD`.
- Two hundred random strings of up to twelve senators against a round by round simulation with a ban array, which is the slow but obvious form.
- Both parties winning, and strings of a single senator.

![Diagram: two queues of positions](../diagrams/qu-solution-649.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Queue every senator by position"]
 A --> B["The earlier position bans the later"]
 B --> C["The banned one is dropped"]
```

</details>
