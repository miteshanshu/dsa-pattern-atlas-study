# 2070. Most Beautiful Item for Each Query

## The statement

Items of price and beauty, and a list of queries where each query is the most a customer will pay. The answer for a query is the best beauty among the items whose price is at or below it, or nothing when no item is affordable.

The official examples answer two, four, five, five, six and six for the items one and two, three and two, two and four, five and six, three and five with queries from one to six; four for four items all priced one with beauties two, two, three and four and a query of one; and nothing for a single item priced ten with a query of five.

## Hints

Sort the items by price once.

Keep a running maximum of beauty while you sort, so every price carries the best beauty at or below it.

A query is then the last price at or below it, found by one bound search, and the answer is the running maximum there.

## The solution

The table is built once, and each query reads it with one bound search.

```java
int at = lastAtMost(prices, queries[i]);
answer[i] = at < 0 ? 0 : best[at];
```

The running maximum is what makes the table answer every price rather than only the prices the items happen to hold: a price between two items carries the better of the two, so a query that lands between them still gets an answer.

## Why the last at or below

A query asks for the best beauty at or below a price, which is the last entry of the price table that fits. That is the upper bound for the query minus one, and the subtraction is handled by hand because the upper bound can be zero, where no price fits and the answer is nothing.

Using the lower bound instead would land on the first price at or above the query, which is the wrong side of the table entirely.

## What it costs

The sort is one pass of comparisons over the items, the running maximum is one more, and each query is one halving of the price table. The whole answer is therefore the sort plus the logarithm of the items per query, where a scan per query would cost the items times the queries.

![Diagram: a table built once, then one bound per query](../diagrams/ex-solution-2070.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Items of price and beauty] --> B[Sort by price]
    B --> C[Running maximum of beauty]
    C --> D[Price table with the best beauty so far]
    E[Query] --> F[Last price at or below the query]
    D --> F
    F --> G{Any price fits?}
    G -->|yes| H[Best beauty at that price]
    G -->|no| I[Nothing]
```

</details>

## Where to read next

- [The practice route](../problem-sets/ex-practice.md)
- [2563. Count the Number of Fair Pairs](../solutions/count-the-number-of-fair-pairs-2563.md)
- [Four ways to find a bound](../comparisons/ex-forms.md)
- [The row itself](../notes/22-exponential-search.md)
- [Chapter 23](../README.md)
