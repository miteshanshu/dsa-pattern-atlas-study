# Time and space complexity

Complexity helps me decide whether a pattern fits the input and resource limits. I count the work, state the input case, then check memory and output. A familiar algorithm name is not a proof.

## Why this topic matters

The same short Java method can perform constant, logarithmic or exponential work. This topic connects those growth rates to actual loop bounds, recursive calls, copies and operation sequences. It is the analysis layer used before choosing later search, sorting, graph and dynamic-programming patterns.

## Prerequisites

Use loops, arrays, conditions, method contracts and integer promotion from [programming fundamentals](../01-programming-fundamentals/README.md). Recursive examples are traced here before their call trees are counted. No knowledge of advanced data structures is assumed.

## Fundamental concepts and terminology

- A size parameter describes what grows. Array length and a numeric exponent are different parameters.
- A cost model says which operations have constant cost. Fixed-width arithmetic is not arbitrary-precision arithmetic.
- Big O, Omega and Theta describe upper, lower and tight growth bounds on a chosen cost function.
- Best, expected and worst input cases select that function. An expectation needs a probability model.
- Amortised analysis bounds complete allowed sequences, without assuming random inputs.
- Auxiliary workspace, required output and active recursion frames are reported separately.

## Subtopics in original learning order

1. [Big O Notation](notes/01-big-o-notation.md). Techniques: Upper Bound Analysis, Dominant Term Analysis.
2. [Big Omega](notes/02-big-omega.md). Techniques: Lower Bound Analysis.
3. [Big Theta](notes/03-big-theta.md). Techniques: Tight Bound Analysis.
4. [Best, Average & Worst Case](notes/04-best-average-and-worst-case.md). Techniques: Input-Based Case Analysis.
5. [Constant Complexity O(1)](notes/05-constant-complexity-o-1.md). Techniques: Direct Access, Mathematical Formulas.
6. [Logarithmic Complexity O(log n)](notes/06-logarithmic-complexity-o-log-n.md). Techniques: Halving, Binary Search.
7. [Linear Complexity O(n)](notes/07-linear-complexity-o-n.md). Techniques: Single-Pass Traversal.
8. [Linearithmic Complexity O(n log n)](notes/08-linearithmic-complexity-o-n-log-n.md). Techniques: Divide and Conquer, Efficient Sorting.
9. [Quadratic Complexity O(n²)](notes/09-quadratic-complexity-o-n.md). Techniques: Nested Loops, Pair Enumeration.
10. [Exponential Complexity O(2ⁿ)](notes/10-exponential-complexity-o-2.md). Techniques: Subset Enumeration, Recursive Branching.
11. [Factorial Complexity O(n!)](notes/11-factorial-complexity-o-n.md). Techniques: Permutations, Exhaustive Search.
12. [Recursive Complexity](notes/12-recursive-complexity.md). Techniques: Recurrence Relations, Recursion Trees, Master Theorem.
13. [Amortised Complexity](notes/13-amortised-complexity.md). Techniques: Dynamic Array Expansion, Stack Operations.
14. [Space Complexity](notes/14-space-complexity.md). Techniques: Auxiliary Space, Recursion Stack, In-place Algorithms.
15. [Constraint-Based Analysis](notes/15-constraint-based-analysis.md). Techniques: Choosing Algorithms Based on Input Size and Time Limits.

## Important algorithms and demonstrations

The examples are deliberately different. A first-match scan exposes early exit. Complete occurrence counting consumes every value. Binary search proves elimination under ordering. Merge sorting combines both halves; a balanced sum combines them with a different local cost. Subsets and permutations show output-sensitive growth. The vector and two-stack queue expose rare expensive operations.

There is no fake implementation of notation itself. The Java methods demonstrate concrete cost functions and contracts.

## Pattern guides

- [Upper Bound Analysis](../patterns/upper-bound-analysis.md).
- [Dominant Term Analysis](../patterns/dominant-term-analysis.md).
- [Lower Bound Analysis](../patterns/lower-bound-analysis.md).
- [Tight Bound Analysis](../patterns/tight-bound-analysis.md).
- [Input-Based Case Analysis](../patterns/input-case-analysis.md).
- [Direct Access](../patterns/direct-access.md).
- [Mathematical Formulas](../patterns/mathematical-formulas.md).
- [Halving](../patterns/halving-analysis.md).
- [Binary Search](../patterns/binary-search-complexity.md).
- [Single-Pass Traversal](../patterns/linear-traversal.md).
- [Divide and Conquer](../patterns/divide-and-conquer-analysis.md).
- [Efficient Sorting](../patterns/efficient-sorting.md).
- [Nested Loops](../patterns/nested-enumeration.md).
- [Subset Enumeration](../patterns/subset-enumeration.md).
- [Recursive Branching](../patterns/recursive-branching.md).
- [Permutations](../patterns/permutation-enumeration.md).
- [Exhaustive Search](../patterns/exhaustive-search-analysis.md).
- [Recurrence Relations](../patterns/recurrence-relations.md).
- [Recursion Trees](../patterns/recursion-tree-analysis.md).
- [Master Theorem](../patterns/master-theorem.md).
- [Dynamic Array Expansion](../patterns/dynamic-array-expansion.md).
- [Stack Operations](../patterns/stack-sequence-analysis.md).
- [Auxiliary Space](../patterns/auxiliary-space-analysis.md).
- [Recursion Stack](../patterns/recursion-stack-analysis.md).
- [In-place Algorithms](../patterns/in-place-algorithms.md).
- [Choosing Algorithms Based on Input Size and Time Limits](../patterns/constraint-based-analysis.md).

## Available implementations

All classes are in `atlas.complexity`.

- [BoundPatterns](src/main/java/atlas/complexity/BoundPatterns.java): counted scans, direct access, pair enumeration, formulas and halving.
- [SearchAndSortPatterns](src/main/java/atlas/complexity/SearchAndSortPatterns.java): ordered search, copied merge sorting, iterative in-place heap sorting and duplicate detection alternatives.
- [EnumerationPatterns](src/main/java/atlas/complexity/EnumerationPatterns.java): distinct-value subsets and permutations with independent snapshots.
- [RecurrencePatterns](src/main/java/atlas/complexity/RecurrencePatterns.java): saved half-power, balanced sum and a deliberate linear-depth recursive sum.
- [AmortisedPatterns](src/main/java/atlas/complexity/AmortisedPatterns.java): a doubling vector with resize-copy counts and a lazy two-stack FIFO queue.
- [SpacePatterns](src/main/java/atlas/complexity/SpacePatterns.java): in-place and copied reversal with different mutation contracts.
- [PracticeAdapters](src/main/java/atlas/complexity/PracticeAdapters.java): tested judge-style method names that delegate to these implementations.

## Available diagrams

Every subtopic embeds its own Mermaid diagram and links its editable source under [diagrams](diagrams/). Each new dedicated pattern guide also has a separate diagram under [pattern diagrams](../patterns/diagrams/). The diagrams show the actual example states, not decorative growth labels.

## Practice problems

### Easy

- [Binary Search](../problem-sets/binary-search.md): ordering, interval progress and logarithmic query work.
- [Contains Duplicate](../problem-sets/contains-duplicate.md): pair baseline, expected hashing and deterministic sorting tradeoffs.
- [Implement Queue using Stacks](../problem-sets/implement-queue-using-stacks.md): FIFO correctness and amortised transfer charging.

### Medium

- [Sort an Array](../problem-sets/sort-an-array.md): worst-case time and minimal-workspace requirements.
- [Subsets](../problem-sets/subsets.md): binary decisions, path restoration and output-copy costs.
- [Permutations](../problem-sets/permutations.md): used flags, unique orderings and factorial output.

Each explanation has verified problem identity, increasing hints, a separate original solution, a dry run and compiled source links. The adapter snippets are repository examples, not self-contained submissions without their algorithm helpers.

## Recommended study order

Follow the numbered source order. First separate bounds from input cases. Then derive counts for direct access, halving, traversal and pairs. Use the two output generators before analysing recurrences and amortised sequences. Finish by comparing memory contracts and applying actual problem constraints.

## Compare related ideas

- [Bounds versus input cases](../comparisons/bounds-vs-input-cases.md).
- [Average case versus amortised cost](../comparisons/average-vs-amortised.md).
- [Copied merge sort versus in-place heap sort](../comparisons/merge-sort-vs-heap-sort.md).

## Common mistakes

Do not equate Big O with worst case or Omega with best case. Do not multiply loop names instead of counting executions. Do not report only recursion depth as runtime. Do not omit output copies, caller clones or retained backing-array capacity. Expected hashing and amortised queue costs are different guarantees.

## Related topics

[Programming fundamentals](../01-programming-fundamentals/README.md) supplies the Java model. The learning roadmap shows how this analysis is reused in later topics. Source errata retains and qualifies the PDF's abbreviated output-growth labels.

## Run and revise

From the repository root, run `mvn -pl 02-time-and-space-complexity -am test`, then `python3 scripts/audit.py`. The [JUnit source](src/test/java/atlas/complexity/ComplexityPatternsTest.java) includes boundaries, seeded differential checks, independent combinatorial oracles and adapter contracts.

- [ ] I can name the input size and counted operation before simplifying.
- [ ] I can distinguish upper, lower and tight bounds from input cases.
- [ ] I can derive halving, pair, merge-level and branching counts.
- [ ] I can explain why materialised output adds a length factor.
- [ ] I can justify sequence charging without a probability assumption.
- [ ] I can count buffers, output, aliases and active frames separately.
- [ ] I can reject an approach from its actual constraints without a universal timing slogan.

Technical references | Source coverage | [Repository root](../README.md)
