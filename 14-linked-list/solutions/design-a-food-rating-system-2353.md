[Linked List](../README.md) | [Repository root](../../README.md)

# 2353 Design a Food Rating System

## What the problem asks

A set of dishes, each with a cuisine and a rating, a call that changes one dish's rating, and a call that returns the name of the highest rated dish of a cuisine, with ties going to the lexicographically smaller name. The official statement is at https://leetcode.com/problems/design-a-food-rating-system/ and the class and method names FoodRatings, changeRating and highestRated are the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The per-dish questions are lookups, so keep a map from dish to its cuisine and its rating.

</details>

<details>
<summary>Hint two</summary>

The per-cuisine question is an order, so keep one ordered set per cuisine, sorted so that the answer is the first element.

</details>

<details>
<summary>Hint three</summary>

A rating change makes one entry wrong, so remove it before adding the new one, and sort by rating descending and then by name ascending so the first element is always the answer.

</details>

## The solution

Two structures again. A map from dish to its current cuisine and rating answers the change call, and a map from cuisine to an ordered set answers the query. The set is sorted by rating from high to low and, within a rating, by name from small to large, so its first element is the answer to every query in that cuisine.

A change removes the dish's old entry from its cuisine's set and adds the new one. That is the remove-then-insert discipline the cache row uses for an eviction and an insert, and it is what keeps the set free of entries that disagree with the map.

The tie-break is not decoration. LeetCode's example ends with sushi and ramen both at sixteen, and the answer is ramen because the names are compared. A set ordered by rating alone would answer either one depending on insertion order, which is why the ordering has to carry both fields.

![Diagram: One set per cuisine, the first element is the answer](../diagrams/lru-solution-2353.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map food to cuisine and rating"]
 A --> B["Each cuisine keeps a sorted set"]
 B --> C["A change removes then adds"]
 C --> D["The first element is the answer"]
 D --> E["A tie goes to the smaller name"]
```

</details>

## Complexity

Building the structure is one insert per dish into its cuisine's set, which is logarithmic in the size of that cuisine. A change is one removal and one insert, also logarithmic. A query is the set's first element, which is constant.

The space is one map entry per dish and one set entry per dish.

## Where it goes wrong

- Keeping a single set for every cuisine, which mixes dishes that the query has to separate.
- Sorting by rating only, which answers a tie arbitrarily instead of by name.
- Adding the new entry before removing the old one, which can leave the answer pointing at the stale rating.
- Recomputing the best dish by scanning a cuisine on every query, which is linear where the set is constant.
- Assuming every cuisine in a query has dishes, which the statement does not promise.
