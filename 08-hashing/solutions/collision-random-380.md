# 380 Insert Delete GetRandom O(1)

[Hashing](../README.md) | [Practice](../problem-sets/collision-practice.md) | [Official statement](https://leetcode.com/problems/insert-delete-getrandom-o1/)

Medium. Official statement, difficulty and Java starter checked.

The official RandomizedSet must insert, remove and choose a uniformly random live value in average O(1). Values span the full signed-int range. At most 200000 calls occur, and getRandom is called only while nonempty. A set alone answers membership, but choosing a random element by walking it takes linear work.

## Recognition and baseline

This is a composite application of hashing, not a direct implementation of a collision policy. A simple list supports random index access but needs O(n) search/removal. A hash set supports expected membership, but iteration to a random rank still takes O(n). Combine a dense array with a value-to-index map.

The invariant is that every live value appears exactly once in values and positions maps that value to its current index. There are no holes. The array and map contain the same live set.

## Insert and remove

Insert rejects an existing key. Otherwise it maps the new value to the old array size and appends. Remove first erases the requested value from positions. If absent, return false. Save the old position, remove the last array value, and, when the removed position is not already past the shortened array end, move that last value into the hole and update its map position.

The last-element case matters. Removing the tail needs no move or reinserted map entry. For a singleton, the shortened array is empty and the map stays empty. Swapping avoids shifting every following element.

## Correctness and uniformity

Insert creates one new array slot and exactly one matching map entry. Successful removal deletes the chosen value. If it was not last, the moved tail value keeps one array slot and receives its new index. All other positions are unchanged, so the invariant is preserved.

getRandom chooses a uniform index from 0 inclusive to size exclusive. The invariant gives a bijection between those indices and live values. Each value therefore has probability 1/size. Hash collisions do not affect the sampling distribution because randomness selects an array index, not a hash bucket. A frequency smoke test can catch obvious mistakes but cannot prove uniformity; the bijection does.

## Costs and ownership

Hash lookups/updates are expected constant time under suitable dispersion. Array append is amortized constant time. Removal and sampling use constant array operations, so the overall claims are expected/amortized rather than unconditional worst-case per call. Two O(n) logical collections are retained. Java ArrayList and HashMap may keep capacity after deletion, so allocated capacity need not shrink to current n. Occasional growth allocates extra backing storage.

## Trace and checks

For values 10,20,30, remove 20 moves 30 to index 1 and changes positions[30] to 1. Remove 30 now deletes the last slot without putting 30 back. Removing 10 leaves empty. Reinsert an extreme signed value and verify every random call returns that singleton.

The independent TreeSet oracle checks one million operations across 200 streams, insert/remove results, random-output membership, empty/refill and extreme values. A 100000 draw, five-value smoke test uses a wide tolerance and is not a claimed statistical proof. Each native class compiles separately. No online acceptance is claimed. Do not shift the array, forget the moved value's index, sample a stale capacity slot, or repair the map after tail removal by accidentally reinserting the deleted value.

## Visual explanation

![Diagram: collision random 380](../diagrams/collision-random-380.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Dense values:10,20,30<br/>index map:10 to 0,20 to 1,30 to 2"] --> B["Remove 20<br/>save removed index 1"]
 B --> C["Pop last 30<br/>move 30 to index 1"]
 C --> D["Update map 30 to 1<br/>erase 20"]
 D --> E["Choose uniform index 0 or 1<br/>each live value has one slot"]
```

</details>

[Editable source](../diagrams/collision-random-380.mmd).

## Exact ordinary native class

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

class RandomizedSet {
    private final ArrayList<Integer> values = new ArrayList<>();
    private final Map<Integer, Integer> positions = new HashMap<>();
    public RandomizedSet() { }
    public boolean insert(int val) {
        if (positions.containsKey(val)) return false;
        positions.put(val, values.size());
        values.add(val);
        return true;
    }
    public boolean remove(int val) {
        Integer index = positions.remove(val);
        if (index == null) return false;
        int last = values.remove(values.size() - 1);
        if (index < values.size()) {
            values.set(index, last);
            positions.put(last, index);
        }
        return true;
    }
    public int getRandom() {
        return values.get(ThreadLocalRandom.current().nextInt(values.size()));
    }
}
```

Read the [main lesson](../notes/16-hash-collisions.md) and [cost comparison](../comparisons/collision-costs-and-assumptions.md) to separate correct collision handling from performance assumptions.
