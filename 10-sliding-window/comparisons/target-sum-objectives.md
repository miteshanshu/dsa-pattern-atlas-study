# Same sum, different question

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Shortest range reaching a lower target

For [2, 3, 1, 2, 4, 3] and target 7, the answer is length 2 from [4, 3]. Record while the range is sufficient, then shrink. A retired start has already supplied a useful end. Nonnegative values let insufficiency stop further shrinking. [The source lesson](../notes/12-smallest-subarray-with-sum-target.md) keeps original half-open coordinates and earliest ties.

## Longest range staying under an upper budget

For [2, 0, 3, 1, 0, 4] and budget 4, a longest valid range is [0, 3, 1, 0], length 4. Shrink while invalid, then record the remaining longest valid suffix. Recording only during sufficiency solves the wrong objective. The earlier [variable-window lesson](../notes/07-variable-size-sliding-window.md) keeps longest, shortest and counting contracts distinct.

## End removals to an exact sum

In 1658, removals from the two ends leave one contiguous middle. Removed sum x is equivalent to retained sum total-x. Minimizing removals therefore maximizes retained length with an exact sum, not a sum at least that amount. The retained middle may be empty. For [1, 1, 4, 2, 3] and x 5, retain [1, 1, 4] and remove the last two values. The shortest sufficient range for target 6 would not encode that objective.

Strict positivity makes total-x=0 imply an empty middle. If zeros were allowed, a zero-only nonempty middle could reduce the operations count further. The [1658 native solution](../solutions/target-end-removal-1658.md) uses its verified positive contract rather than claiming that shortcut for all nonnegative arrays.

## Signed shortest ranges

Signed input invalidates both a simple sum window and sorted-prefix search. [862](../solutions/target-signed-shortest-862.md) uses two deque retirement rules. A HashMap for exact prefix differences does not answer an inequality threshold merely by changing == to >=. The relation and requested optimum determine which history must remain.

## Two binary searches

Prefix search fixes start and searches an exclusive end over ordered prefix differences. Width search scans exact-width windows and searches the first feasible width. The former needs sorted prefixes, the latter needs feasible lengths forming a suffix. Negatives can break both facts. Neither search is automatically justified because the answer is a number.

The direct nonnegative scan is linear. Both binary alternatives are O(n log(n+1)) worst case here. The checked core copies input for all of them, so O(1) inner scan state is not an O(1) whole-call memory claim. No method sorts original values.

## Visual explanation

![Diagram: Same sum, different question](../diagrams/target-sum-objectives.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["State whether minimum, maximum or exact removals is requested"] --> B
 B["Shortest at least: record then shrink while sufficient"] --> C
 C["Longest at most: restore validity before recording"] --> D
 D["End removals: maximize exact retained middle"] --> E
 E["Signed shortest: keep nondominated prefix starts"] --> F
 F["Choose the proof before choosing the template"]
```

</details>

[Diagram source](../diagrams/target-sum-objectives.mmd) | [Sliding Window](../README.md)
