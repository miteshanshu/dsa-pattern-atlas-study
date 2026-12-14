# Four shapes of one cut

## What stays and what changes

All four shapes search a candidate and test it in a way that is monotone. What separates them is what the candidate is and what the test counts.

## The four differences

| Shape | Candidate | Test |
| --- | --- | --- |
| Kth element | a cut | four values |
| Median | a cut | four values |
| Table | a value | cells counted |
| Products | a value | pairs counted |

The k-th element row and the median row are the same walk with a different k: the median fixes k at the middle of the total, and the general row lets the caller choose it. That is why the median is one case of this row rather than a separate idea.

The two practice problems move the candidate off the cut and onto a value. In the multiplication table a candidate number is tested by counting the cells at or below it, one division per row. In the products problem a candidate product is tested by counting pairs at or below it, with two pointers per element because the arrays hold negatives and zero.

## What each shape costs

The cut walks cost the logarithm of the shorter array, because each test reads four values. The counting walks cost the logarithm of the value range times the length of one array, because each test scans that array.

Neither shape reads every element of the input, which is the point of the row: a sorted array or a sorted table tells you which half a candidate belongs to without being walked.

![Diagram: four shapes of one cut](../diagrams/kt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One cut, one test] --> B[Kth: two arrays]
    B --> C[Median: the same cut]
    C --> D[Table: count a value]
    D --> E[Products: count a value]
    E --> F[Two cut, two count]
```

</details>

## Where to read next

- [Kth element of two sorted arrays](../notes/15-kth-element-of-two-sorted-arrays.md)
- [The cut that decides the other cut](../explanations/kt-halves.md)
- [The practice route](../problem-sets/kt-practice.md)
- [Chapter 23](../README.md)
