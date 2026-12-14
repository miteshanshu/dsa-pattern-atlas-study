# 2064. Minimized Maximum of Products Distributed to Any Store

![Diagram: the smallest load that fits](../diagrams/bsa-solution-2064.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[A store takes one product type] --> B[Fix a load and count the stores]
    B[Fix a load and count the stores] --> C[A bigger load can only need fewer]
    C[A bigger load can only need fewer] --> D[Search the smallest load that fits]
    D[Search the smallest load that fits] --> E[The largest type is the top of the range]
```

</details>

## The statement

A number of stores and a list of product types with their counts. Every product must be distributed, a store may take at most one product type but any amount of it, and some stores may stay empty. Return the smallest possible maximum number of products in any store.

## Hints

1. The answer is a load, and it lies between one and the largest product type, because no store can be asked to hold less than one product.
2. A fixed load needs the ceiling of each type over the load, summed, so the count of stores falls as the load rises.
3. The stores are enough exactly when that sum is no more than the number of stores.

## The solution

```java
    /** The smallest possible maximum number of products in one store when a store takes one product type. */
    public static int minimizedMaximum(int n, int[] quantities) {
        int low = 1;
        int high = 0;
        for (int quantity : quantities) {
            high = Math.max(high, quantity);
        }
        int answer = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (storesNeeded(quantities, mid) <= n) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }
```

## What it costs

One count per probe is one ceiling division per product type, so the cost is the types times the probes, and the space is a few numbers. The largest type bounds the range, so the probes are the logarithm of that value rather than the number of products.

## Why the count is the right test

A store takes one type, so a type of q products spread over stores that hold at most s each needs the ceiling of q over s stores, and no arrangement can do better with that limit. A larger s can only lower every term, so the test passes for a load and for every larger load, and the smallest passing load is the answer. The official constraint that the number of types never exceeds the number of stores is what guarantees a passing load exists, which is why the answer can start at the largest type.

## Where to read next

- [The practice route](../problem-sets/bsa-practice.md)
- [The predicate is the answer](../explanations/bsa-predicate.md)
- [Monotonic feasibility predicate](../../patterns/monotonic-feasibility-predicate.md)
