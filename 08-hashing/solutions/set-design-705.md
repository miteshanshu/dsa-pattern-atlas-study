# Design HashSet with a bounded universe

[Practice route](../problem-sets/hashset-basics-practice.md) | [HashSet note](../notes/02-hashset-basics.md) | [Repository](../../README.md)

[LeetCode 705](https://leetcode.com/problems/design-hashset/description/) forbids built-in hash-table libraries but limits keys to zero through one million. A direct-address Boolean array is therefore a complete exact representation. Index key is true exactly when that key is present. Different keys have different cells, so there are no collisions to resolve.

![Diagram: set-design-705](../diagrams/set-design-705.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Allowed key: 0 through 1000000<br/>Allocate one cell per key"] --> B["Add 2: cell 2 becomes true"]
 B --> C["Add 2 again<br/>Cell 2 remains true"]
 C --> D["Remove 2<br/>Cell 2 becomes false"]
 D --> E["Contains 2 reads false<br/>No other cell changes"]
```

</details>

The constructor creates 1000001 false cells. Add writes true even when the cell was already true. Remove writes false even when it was already false. Contains reads the cell without changing it. These transitions preserve the membership invariant from the initially empty set. The extra range check rejects inputs outside the official domain rather than accidentally indexing another location.

```java
/** Direct addressing is valid because the official key universe is bounded. */
public class MyHashSet {
    private final boolean[] present = new boolean[1000001];
    public MyHashSet() { }
    private void check(int key) {
        if (key < 0 || key >= present.length) throw new IllegalArgumentException("key outside0through1000000");
    }
    public void add(int key) { check(key); present[key] = true; }
    public void remove(int key) { check(key); present[key] = false; }
    public boolean contains(int key) { check(key); return present[key]; }
}
```

For the official history, add 1 and 2 sets both cells. Contains 1 is true and contains 3 is false. Repeating add 2 leaves one true cell, not a second occurrence. Contains 2 is still true. Removing 2 clears its cell, and the next contains 2 is false. Zero and one million are valid endpoints; allocate both.

Each valid method uses worst-case constant algorithmic work after construction. Construction time and auxiliary storage are O(U), where U is the universe size 1000001 here. This is not O(number of inserted keys) space. A sparse huge or unbounded universe would need a different representation, such as the original chained set in the main note. A Boolean array is not a general replacement for hashing arbitrary objects.

Tests replay the official history and compare 200000 seeded operations with an independent TreeSet model, including universe endpoints and invalid range checks. The native form is separately retained; online acceptance is not claimed.
