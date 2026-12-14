# The predicate is the answer

![Diagram: from the candidate to the test](../diagrams/bsa-predicate.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Name the candidate the answer ranges over] --> B[Write a test that answers yes or no]
    B[Write a test that answers yes or no] --> C[Prove the answer never flips back]
    C[Prove the answer never flips back] --> D[Count or scan to evaluate the test]
    D[Count or scan to evaluate the test] --> E[The test is the only thing the search sees]
```

</details>

## What has to be true of the candidate

The candidate is the number the question asks for, not a position in a list. In the two practices of this row the candidate is a pile size and a store load. Both are single numbers between a smallest and a largest value that the statement itself fixes: a pile size cannot be more than the largest pile, and a store load cannot be more than the largest product type.

## What has to be true of the test

The test takes one candidate and answers yes or no. It has to be monotone in the direction the question is asked. For a pile size, a bigger size can only serve fewer children, so if a size serves enough, every smaller size also serves enough, and the answer is the largest size that does. For a store load, a bigger load can only need fewer stores, so if a load fits in the stores available, every bigger load also fits, and the answer is the smallest load that does.

## How the test is evaluated

The test is usually a count, and the count is why the reading is cheap enough to repeat thirty times. Serving children from piles of a fixed size is one division per pile, and the stores a fixed load needs is one ceiling division per product type.

```java
    /** How many children can be given piles of exactly size candies each. */
    public static long childrenServed(int[] candies, int size) {
        long served = 0;
        for (int pile : candies) {
            served += pile / size;
        }
        return served;
    }
```

```java
    /** How many stores are needed when no store may hold more than load products. */
    public static long storesNeeded(int[] quantities, int load) {
        long stores = 0;
        for (int quantity : quantities) {
            stores += (quantity + load - 1) / load;
        }
        return stores;
    }
```

## Where a test goes wrong

A test that is not monotone still returns an answer, and the answer is wrong without any error to show for it. The usual causes are a comparison that flips at one candidate, a count that forgets that some piles go unused, and a sum that overflows an int when the piles are large. The first is a proof that was never written, the second is a test that answers a different question, and the third is why the two counts above are returned as longs.

## Where to read next

- [The two directions and their sentinels](bsa-directions.md)
- [The ledger of cases](../worked-examples/bsa-ledger.md)
- [Monotonic feasibility predicate](../../patterns/monotonic-feasibility-predicate.md)
