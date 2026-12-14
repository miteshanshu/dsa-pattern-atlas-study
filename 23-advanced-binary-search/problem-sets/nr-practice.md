# The practice route

## The two problems

Both practice problems keep this row's walk and change the test, which is the point of the pair: one searches a base whose run of ones has to be formed without overflow, the other searches a number whose digits cover a position.

## 483. Smallest Good Base

A number written as a string, and a base is good when the number written in that base is all ones. The question asks for the smallest good base.

For a fixed number of ones the run of powers rises with the base, so the base is a search rather than a scan. The answer always exists, because two digits of ones at the base one below the number is always the number itself, and the search therefore runs the number of ones down from its largest possible count and takes the first base that lands exactly.

The official examples answer three, eight and nine hundred and ninety-nine quadrillion nine hundred and ninety-nine trillion nine hundred and ninety-nine billion nine hundred and ninety-nine million nine hundred and ninety-nine thousand nine hundred and ninety-nine.

## 400. Nth Digit

A position in the infinite sequence one, two, three and so on, and the question asks for the digit written at that position.

The digits written up to a number only grow as the number grows, so the number that covers the position is a search over the numbers, and the test counts how many digits the numbers up to a candidate write. Once the number is known, the position inside it is one subtraction and one character lookup.

The official examples answer three and zero: the third digit of the sequence is a three, and the eleventh is the zero of ten.

## Why these two

The first keeps the row's arithmetic and moves it to a base: the powers are formed with the same overflow guard, and the search is over the base rather than over a root. The second keeps the walk and replaces the test with a count, so the answer is a number whose prefix covers a position rather than a value whose power stays inside a number.

Neither is a root, and that is deliberate: the walk is what the row teaches, and both problems show it surviving a change of test. The pair is a variation rather than two new shapes, and the row says so plainly.

![Diagram: the practice route](../diagrams/nr-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[483: a base of ones] --> B[Answers three and eight]
    B --> C[400: a digit position]
    C --> D[Answers three and zero]
    D --> E[Both keep one walk]
```

</details>

## Where to read next

- [483. Smallest Good Base](../solutions/smallest-good-base-483.md)
- [400. Nth Digit](../solutions/nth-digit-400.md)
- [The ledger of candidates](../worked-examples/nr-ledger.md)
- [Nth root](../notes/13-nth-root.md)
- [Chapter 23](../README.md)
