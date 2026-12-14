# Two forms of one walk

## What stays and what changes

The integer form and the real form are the same walk with a different stopping rule. Both halve a range, both test one candidate, and both keep the passing end. What separates them is what counts as an answer: the integer form returns a floor, and the real form returns an approximation to a stated width.

## The three differences

| Piece | Integer | Real |
| --- | --- | --- |
| Range | one to the number | zero to the number |
| Stop | the ends meet | fixed halvings |
| Answer | the floor | the low end |

The integer range starts at one because a candidate is a whole number and the smallest positive one is the candidate with the largest sum of powers to beat. The real range starts at zero because a root of a fraction is above it. The integer walk ends when the two ends meet, and the real walk ends when the number of halvings is spent, since a real walk never meets exactly.

## The test in both

The test itself is the same shape in both: raise the candidate to the degree and compare with the number. The integer form has to guard the multiplication, and the real form leans on the floating-point power, which is accurate enough over the range a root is asked for. Neither form compares for equality with the number, because neither has a reason to expect it.

## The two practice shapes

The practice problems take the walk away from roots and keep its arithmetic. One searches a base for a fixed number of ones, where the run of powers has to be formed without overflow and the base is searched rather than counted. The other searches the number whose digits cover a position, where the test counts digits written so far and the count only grows.

Both keep the same rule this row states: the test is cheap, it never flips back, and the answer is the last candidate that passes.

![Diagram: two forms of one walk](../diagrams/nr-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One halving walk] --> B[Integer: a floor]
    B --> C[Real: a precision]
    C --> D[Search a base: 23.13]
    D --> E[Search a digit count: 23.13]
    E --> F[Each test must be proved]
```

</details>

## Where to read next

- [Nth root](../notes/13-nth-root.md)
- [The integer half](../explanations/nr-integer.md)
- [The real half](../explanations/nr-real.md)
- [The practice route](../problem-sets/nr-practice.md)
- [Chapter 23](../README.md)
