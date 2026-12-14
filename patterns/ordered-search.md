[Patterns](../README.md) | [Repository root](../README.md)

# Ordered Search

## Central idea and why it works

An ordered structure answers a question by throwing away a part of itself at every comparison. In a search tree the comparison names a side, and in a sorted array it names a half. The questions that use it are the ones about a position or a neighbour: whether a value is present, where it belongs, the largest value not above it, and the smallest value not below it.

The rules:

- Compare once per level or per half, and let the comparison decide where to go next.
- Keep the best candidate seen so far when the answer is a neighbour, because the value that ends the search is not necessarily the closest one.
- Overwrite the candidate only when the search moves towards the target, so each question has one place where its answer changes.
- Answer an exact match at once, because it is both the floor and the ceiling of itself.
- Return a missing answer rather than a placeholder when no candidate exists, because a placeholder compares like a real value.
- Use two searches for the two boundaries of a range, and one search for a single position.

## Complexity and when to choose it

A tree costs one comparison per level, so the height; a sorted array costs one comparison per halving, so the logarithm of its length. A walk that reads the whole order answers every target at once, which pays off only when many targets are asked of one structure.

Choose the ordered search for a lookup, an insert position, a floor or a ceiling, and for the two boundaries of a value's range. Choose a walk when the question needs the sequence rather than a position.

## Template implementation

The row's floor, which keeps the last smaller candidate:

```java
        while (node != null) {
            steps++;
            path.add(node.value);
            if (node.value == target) {
                return target;
            }
            if (node.value < target) {
                best = node.value;
                node = node.right;
            } else {
                node = node.left;
            }
        }
        return best;
```

The array form of the same boundary, from the row's practice:

```java
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] < target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
```

## Where it goes wrong

- Returning the node the search ended on instead of the last candidate.
- Overwriting the candidate when the search moves away from the target, which keeps a worse answer.
- Using a closed comparison where the question wants an open one, or the other way round.
- Returning a placeholder for a missing floor or ceiling, which cannot be told from a value.
- Mixing the two boundaries of a range, which returns the first position one past the last occurrence.
- Halving with a middle that never moves, which loops forever when the range has two values.
- Walking the whole order for one position when a search would do.

The two answers are taken apart on the [ninth lesson](../19-binary-search-trees-bst/notes/09-floor-and-ceil.md), and [why the candidate is kept](../19-binary-search-trees-bst/explanations/fc-candidates.md) shows the descent at work.

![Diagram: one comparison per level](diagrams/ordered-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare once per level or half] --> B[The comparison names where to go]
  B --> C[Keep the best candidate so far]
  C --> D[An exact match answers at once]
  D --> E[A missing answer is not a value]
  E --> F[Two boundaries need two searches]
```

</details>
