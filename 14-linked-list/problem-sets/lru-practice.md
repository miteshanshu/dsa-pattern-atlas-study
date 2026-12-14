[Linked List](../README.md) | [Repository root](../../README.md)

# Practice for the least recently used row

## What the row already holds

The row's own problem, 146 LRU Cache, is already in this chapter's solution set, so no practice slot is spent on it. The two picks below keep a map and an ordered structure in step, which is the row's technique, and neither is a cache, which this page says plainly.

## Pick one: 1797 Design Authentication Manager, Medium

A manager that generates tokens with an expiry, renews a live token, and counts the tokens that are still alive at a given time. The official example uses a lifetime of five seconds: a renew of a token that does not exist is ignored, a generate at time two creates one, the count at six is one, a generate at seven creates another, a renew at eight of the token that expired at seven is ignored, a renew at ten extends the live token to fifteen, and the count at fifteen is zero because expiry happens before the action.

The lesson is the same shape as a cache: a map from token to expiry answers the per-token questions, and a second structure ordered by expiry answers which tokens to drop. Here the order never changes for a token except when it is renewed, so a heap of expiries with stale entries discarded on the way out is enough, and each purge is charged to a token that actually leaves.

The official statement is at https://leetcode.com/problems/design-authentication-manager/ and the class and method names AuthenticationManager, generate, renew and countUnexpiredTokens follow the official template. The expiry rule is the part that is easy to get wrong: a token that expires at time t is gone before anything else happens at time t.

## Pick two: 2353 Design a Food Rating System, Medium

A set of dishes with cuisines and ratings, a call to change one dish's rating, and a call that returns the highest rated dish of a cuisine, with ties going to the lexicographically smaller name. The official example starts with six dishes over three cuisines, answers kimchi for korean and ramen for japanese, raises sushi to sixteen and answers sushi, raises ramen to sixteen and answers ramen because the names tie-break.

The lesson is again two structures kept in step: a map from dish to its cuisine and rating, and one ordered set per cuisine whose first element is the answer. A rating change removes the old entry and adds the new one, which is the same remove-then-insert discipline an eviction and an insert have in the cache.

The official statement is at https://leetcode.com/problems/design-a-food-rating-system/ and the class and method names FoodRatings, changeRating and highestRated follow the official template.

![Diagram: Two problems that keep two structures in step](../diagrams/lru-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1797 tokens with expiry"]
 A --> B["Map plus a heap of expiries"]
 B --> C["2353 dishes by cuisine"]
 C --> D["Map plus a sorted set"]
 D --> E["Both keep two structures in step"]
```

</details>

## How the two fit the row

Both keep a map for the per-key questions and a second structure for an order, and both have to keep the two agreeing when something changes. In 1797 the order is expiry and the change is a renewal; in 2353 the order is the ranking and the change is a rating.

Neither is a cache. Nothing is evicted to make room, and neither structure has a capacity. What they share with the row is the discipline: two structures over the same objects, one insert and one removal in step, and an order that has to stay exact.

## What to do

1. Write 1797 with a map and a heap, and check the official example by hand, especially the renew at eight that must be ignored.
2. Write 2353 with a map and one sorted set per cuisine, and check the tie in the official example by hand.
3. Change 1797 to keep a map only and scan it for expired tokens on every count, and count what that costs.
4. Change 2353 to scan every dish of the cuisine on each call, and compare with the sorted set.
