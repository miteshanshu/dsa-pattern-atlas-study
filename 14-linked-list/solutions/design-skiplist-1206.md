[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 1206. Design Skiplist

Hard. A skiplist is a stack of sorted chains. The bottom chain holds every value; each chain above holds some of the values of the chain below, and a search starts at the top chain, moves right while the next value is smaller than the target, and drops a layer when it is not. Adding a value joins it into the bottom chain and into as many chains above as its height reaches. Erasing a value removes it from every chain it appears in. The class has to answer search, add and erase, and duplicates may exist.

## The examples

- Adding one, two and three, then searching zero answers false, adding four and searching one answers true, erasing zero answers false, erasing one answers true, and searching one afterwards answers false.

## The solution

Three layers of work. A search descends: at each layer it moves right while the next value is smaller, and returns true when the next value is equal. An add descends once and records, at each layer, the node the new node has to be joined after; then it builds the new node's tower from the bottom up and joins each layer. An erase descends the same way, finds the topmost layer that holds the value, and then removes the tower layer by layer, each time by walking to the node before it in that layer.

The height comes from a generator seeded with a fixed constant, so the same calls always build the same structure. A value already present is added at the bottom layer only, which keeps one tower per distinct value and makes duplicates a matter of counting.

## What it costs

A search costs one step per node visited and one per layer dropped. An add costs the same descent plus one write per layer of the new tower. An erase costs the descent plus one walk and one write per layer of the removed tower. The expected height is logarithmic in the number of values, and the memory is linear.

![Diagram: The tower](../diagrams/insert-solution-1206.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value arrives"] --> B["Descend and record each place"] --> C["Pick a height"] --> D["Join one node per layer"] --> E["Search descends the layers"] --> F["Erase removes the tower"]
```

</details>
## How it relates to the row

This is the row's insertion applied once per layer: the bottom layer is the middle insert of a sorted chain, and every layer above is the same insert on a shorter chain. It is the row's hardest case because the joins are found once and written many times, and because a removal has to take the whole tower rather than one node.

## Three hints

<details><summary>Hint 1</summary>

One chain cannot be searched faster than a walk. Ask what a second chain above it buys, and what has to be true of the values it holds.

</details>

<details><summary>Hint 2</summary>

The descent that finds the place for an add also finds the place for each layer above, if it records where it stopped on the way down. Ask why the walk is not repeated.

</details>

<details><summary>Hint 3</summary>

A value with several layers is a tower, so an erase has to remove every node of that tower, one per layer, each found by walking to the node before it in that layer.

</details>


## The accepted source

The class is kept in the chapter at native/design-skiplist/Skiplist.java, and the judge adapter is judge/design-skiplist/Solution.java.

```java
class Skiplist {
    private static final int MAX_LEVEL = 16;
    private static final class Node {
        final int value;
        Node right;
        Node down;

        Node(int value) {
            this.value = value;
        }
    }

    private final Node[] levels = new Node[MAX_LEVEL];
    private int level = 1;
    private long seed = 0x9E3779B97F4A7C15L;

    public Skiplist() {
        levels[0] = new Node(Integer.MIN_VALUE);
    }

    public boolean search(int target) {
        Node current = levels[level - 1];
        while (current != null) {
            if (current.right != null && current.right.value < target) {
                current = current.right;
                continue;
            }
            if (current.right != null && current.right.value == target) return true;
            current = current.down;
        }
        return false;
    }

    public void add(int num) {
        int height = search(num) ? 1 : nextLevel();
        if (height > level) {
            for (int i = level; i < height; i++) {
                levels[i] = new Node(Integer.MIN_VALUE);
                levels[i].down = levels[i - 1];
            }
            level = height;
        }
        Node[] before = new Node[height];
        Node current = levels[level - 1];
        for (int i = level - 1; i >= 0; i--) {
            while (current.right != null && current.right.value < num) current = current.right;
            if (i < height) before[i] = current;
            current = current.down;
        }
        Node down = null;
        for (int i = 0; i < height; i++) {
            Node node = new Node(num);
            node.right = before[i].right;
            before[i].right = node;
            node.down = down;
            down = node;
        }
    }

    public boolean erase(int num) {
        Node[] before = new Node[level];
        Node current = levels[level - 1];
        for (int i = level - 1; i >= 0; i--) {
            while (current.right != null && current.right.value < num) current = current.right;
            before[i] = current;
            current = current.down;
        }
        Node top = null;
        int topLevel = -1;
        for (int i = level - 1; i >= 0; i--) {
            if (top == null && before[i].right != null && before[i].right.value == num) {
                top = before[i].right;
                topLevel = i;
            }
        }
        if (top == null) return false;
        Node node = top;
        for (int i = topLevel; i >= 0; i--) {
            Node behind = before[i];
            while (behind.right != null && behind.right != node && behind.right.value <= num) behind = behind.right;
            if (behind.right != node) return false;
            behind.right = node.right;
            node = node.down;
        }
        return true;
    }

    private int nextLevel() {
        int height = 1;
        while (height < MAX_LEVEL && (nextRandom() & 1) == 1) height++;
        return height;
    }

    private long nextRandom() {
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        return seed >>> 33;
    }
}
```
