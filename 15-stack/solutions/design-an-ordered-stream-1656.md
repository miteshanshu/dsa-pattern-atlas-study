[Stack](../README.md) | [Repository root](../../README.md)

# 1656. Design an Ordered Stream

## What the problem asks

A stream is created with `n` positions. Values then arrive with an id between one and `n`, not necessarily in order, and each insert has to return every value the stream can now hand out, in id order, starting from the smallest id that has not been returned yet.

The official contract is at https://leetcode.com/problems/design-an-ordered-stream/ and the example inserts at ids three, one, two, five and four with five positions, answering an empty list, then one value, then two values, then empty, then two values.

## Three hints, in order

- A value that arrives early is not lost; it waits until every value before it has been returned.
- A pointer marks the next id the stream owes, and it only ever moves forward.
- When an insert lands on the pointer, hand out every waiting value the pointer can reach, one after another.

## The solution

```java
    public List<String> insert(int idKey, String value) {
        waiting.put(idKey, value);
        List<String> out = new ArrayList<>();
        while (waiting.containsKey(next)) {
            out.add(waiting.remove(next));
            next++;
        }
        return out;
    }
```

The map holds only the values the pointer has not reached, so a value is removed from it the moment it is returned. The pointer is what makes the answer ordered: the loop cannot skip an id, because it stops at the first id that has not arrived.

## Complexity

Each id is inserted once and removed once, so the total work over all inserts is linear in the number of values, and any single insert is constant time plus the values it hands out. The map holds at most one entry per id, so the space is linear in `n`.

## Where it goes wrong

- Returning a value that is not next in order, which breaks the contract for every later insert.
- Advancing the pointer without removing the value, which returns it twice.
- Storing values for ids the pointer has already passed, which can never be returned.
- Building the answer by sorting the map on every insert, which is more work for the same result.


![Diagram: values waiting for their slot](../diagrams/hs-solution-1656.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value waits for its slot"]
 A --> B["The pointer moves forward"]
 B --> C["Waiting values come out in order"]
 C --> D["The stream empties again"]
```

</details>
