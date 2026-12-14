# Fixed anchor plus sorted pair search

Fixing one position reduces a three-value sum into a pair search over the remaining suffix. Sorting gives the pair scan information about whole blocks of candidates. The pattern fits selected positions, not necessarily adjacent elements, when numeric order can be used without breaking the required output identity.

## Conditions and reasoning

Keep anchor<left<right. The suffix is nondecreasing and stable during the scan. If anchor+left+right is too small, all pairs with this left and any smaller current partner are also too small. Discard left. Reverse the inequality for right. The interval shrinks on every move. Every legal triple has one earliest sorted position, so processing each anchor covers it. For unique value output, repeated anchors and used endpoint values may be skipped; for all index tuples those skips lose answers.

![Diagram: fixed anchor pair search](diagrams/fixed-anchor-pair-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three distinct positions are required"] --> B["Choose earliest sorted position as anchor"]
 B --> C["Search only suffix: anchor < left < right"]
 C --> D["Ordering lets one pointer discard a block"]
 D --> E["After suffix scan, advance anchor"]
 E --> F["Different output contracts need different duplicate rules"]
```

</details>

[Editable diagram](diagrams/fixed-anchor-pair-search.mmd).

## Template and worked example

Read the complete compiled [ThreeSums implementation](../04-arrays/src/main/java/atlas/arrays/ThreeSums.java), rather than copying a partial loop without its contracts. Copy, sort, iterate anchors, initialise the suffix endpoints, compare a widened sum, then apply the output-specific equality rule. For [-4,-1,-1,0,1,2] and zero, anchor -1 emits [-1,-1,2], then [-1,0,1]. The next equal anchor is skipped.

A reusable exact-value template is below. It returns unique value triples, not original indices. `emit` appends a nondecreasing triple to the answer. All addition is widened before it happens.

```text
copy and sort the input
for anchor from 0 through n - 3:
    skip anchor when its value equals the previous anchor value
    left = anchor + 1; right = n - 1
    while left < right:
        sum = widened(a[anchor]) + a[left] + a[right]
        if sum < target: increment left
        else if sum > target: decrement right
        else:
            emit (a[anchor], a[left], a[right])
            save the two matched endpoint values
            move left past copies of its matched value
            move right past copies of its matched value
            keep left < right during both skips
```

For the worked example, anchor -4 cannot reach zero even with 1 and 2. The first -1 anchor starts with (-1,2), giving zero with the anchor and emitting [-1,-1,2]. After endpoint-value skips, (0,1) gives zero again and emits [-1,0,1]. The second -1 anchor is skipped; the 0 anchor cannot reach zero with two positive suffix values. This covers every earliest-position choice without returning a value triple twice.

For closest output, replace the equality/output handling and keep the other strict comparisons. Record the current distance before discarding. All removed pairs on the wrong side are at least as far as the inspected boundary. Equality is a globally optimal distance of zero. Exact enumeration must instead continue after equality.

This exact Java method is compiled inside [ThreeSums](../04-arrays/src/main/java/atlas/arrays/ThreeSums.java). It uses that class's immutable `Triple` record and imports `Objects`, `Arrays`, `List` and `ArrayList`. Keep those dependencies when adapting it. The full class in the source note is runnable as a library, not a standalone judge class.

## Template implementation

```java
  public static List<Triple> bySortingAndPointers(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    if (values.length < 3) return List.of();
    if (target < 3L * Integer.MIN_VALUE || target > 3L * Integer.MAX_VALUE) {
      return List.of();
    }
    int[] ordered = values.clone();
    Arrays.sort(ordered);
    List<Triple> answers = new ArrayList<>();
    for (int anchor = 0; anchor < ordered.length - 2; anchor++) {
      if (anchor > 0 && ordered[anchor] == ordered[anchor - 1]) continue;
      int left = anchor + 1;
      int right = ordered.length - 1;
      while (left < right) {
        long sum = (long) ordered[anchor] + ordered[left] + ordered[right];
        if (sum < target) {
          left++;
        } else if (sum > target) {
          right--;
        } else {
          answers.add(new Triple(ordered[anchor], ordered[left], ordered[right]));
          int usedLeft = ordered[left];
          int usedRight = ordered[right];
          while (left < right && ordered[left] == usedLeft) left++;
          while (left < right && ordered[right] == usedRight) right--;
        }
      }
    }
    return List.copyOf(answers);
  }
```

## Costs, variants and failure conditions

The ordinary scan is O(n squared), plus sorting and copying. Returning all distinct triples can require O(n squared) output. The core endpoints use constant space, but the complete nonmutating implementation owns a copy and has sorting workspace. Enumerating all index triples is cubic work and useful as a small oracle. If unique exact-value output is deduplicated in a TreeSet, its matched insertions add O(h log(u+1)) and result copying adds O(u), for h matching index triples and u unique value triples. The closest-sum baseline needs only cubic work and constant auxiliary space. Per-anchor hashing gives a different expected-time/space tradeoff; searching the third value by binary search adds a logarithmic factor.

The method fails if endpoint order is assumed on unsorted data, positions are reused, overflow changes comparison signs, or deduplication does not match the requested output. Do not reuse it unchanged for contiguous ranges, all original-index combinations, or arbitrary nonlinear predicates. Three chosen values do not automatically imply a sum pattern.

For exact zero enumeration try [3Sum](../problem-sets/three-sum-zero.md); for a changed optimisation obligation try [3Sum Closest](../problem-sets/three-sum-closest.md). Full proof, numeric bounds, dry run and alternatives are in [Three Sum](../04-arrays/notes/16-three-sum.md). Related [Pair Sum](../04-arrays/notes/15-pair-sum.md) uses one fewer anchor. This guide does not complete later Four Sum. [Arrays](../04-arrays/README.md) | [Root](../README.md).
