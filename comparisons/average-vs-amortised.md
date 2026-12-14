# Average case versus amortised cost

Both may discuss a small average number, but they average different things and support different guarantees.

## Average case

Choose an input distribution and take the expected cost under it. A linear scan with a guaranteed-present uniformly distributed first match needs (n+1)/2 equality tests on average. A different chance of absence or position bias changes that expression.

Randomised algorithm analysis may instead average over internal random choices for one fixed input. State which source of probability is used. Expected hash-table lookup cost is not a claim that user inputs have uniformly distributed first-match positions.

## Amortised cost

Choose an allowed operation sequence and bound its total cost for every such sequence. A two-stack queue can transfer many items during one peek, but each inserted item moves from incoming to outgoing at most once. Across m operations from empty state, total transfer work is O(m) without a random-input assumption.

The guarantee does not say that a particular next peek is cheap. It says expensive operations cannot occur too often without earlier operations creating the work that can be charged.

## Preconditions and accounting

Average-case analysis needs a distribution or random-choice model. Amortised analysis needs an initial state, valid operation rules and a sequence-cost argument. Starting from an arbitrarily large prefilled structure may require charging an initial potential or construction cost.

For the supplied queue, ArrayDeque's stack operations also have amortised constant cost. Include those backing-array expansions in the aggregate argument rather than silently calling every individual push worst-case constant.

## Worked contrast

A queue receives 10 and 20. Its first peek moves two values. One hundred repeated peeks do not move them again. That is a lifecycle fact, not a statement that a user probably peeks at convenient times.

For linear search, four equally likely successful positions have costs 1,2,3,4 and expectation 2.5. That is a probability calculation, not a queue-sequence charging argument.

## How to choose the analysis

Use expectations when randomness is part of the specification or workload model. Use amortised analysis when state changes limit how often expensive work can repeat. For a strict latency budget, inspect the single-operation worst case even if either average bound is small.

[Queue practice and source](../problem-sets/implement-queue-using-stacks.md) | [Sequence charging](../patterns/stack-sequence-analysis.md) | [Input-case analysis](../patterns/input-case-analysis.md) | [Repository root](../README.md)
