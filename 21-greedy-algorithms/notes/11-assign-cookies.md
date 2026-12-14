# Assign Cookies

A row of children each want a cookie of at least a certain size, and a jar holds cookies of fixed sizes. Every child takes at most one cookie and nobody shares, so the question is how many children can be made content at once.

The answer is not the number of cookies that fit somebody, and it is not the number of children whose greed some cookie happens to match. It is the largest number of children that can be matched to cookies at the same time, and the reading that finds it spends the smallest cookie that will do.

![Diagram: assign cookies](../diagrams/11-assign-cookies.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each child needs one cookie"] --> B["Sort both rows"]
 B --> C["Smallest unfed child, smallest cookie"]
 C --> D["Fits: feed the child"]
 D --> E["Too small: spend it on nobody"]
 E --> F["Count the children fed"]
```

</details>

[Editable diagram](../diagrams/11-assign-cookies.mmd).

## The reading

Sort the greed factors and sort the cookie sizes. Put one pointer at the smallest child and one at the smallest cookie, and repeat: if the current cookie is at least the current child's greed, feed that child and move both pointers; otherwise move the cookie pointer only, because that cookie is too small for the smallest unfed child and therefore too small for every child still waiting.

Two claims make this work, and both are about what a pointer move throws away. A cookie that cannot satisfy the smallest unfed child cannot satisfy any child, so discarding it loses nothing. A cookie that can satisfy the smallest unfed child is best spent on that child rather than saved for a greedier one, because the smallest child is the easiest to please and the greedier children can use anything the smallest one could.

The count of children fed is the answer. The work is one move per pointer, so at most one pass over the children plus one pass over the cookies, after two sorts.

## The lesson

Children wanting 1, 2 and 3, with two cookies of size 1: the first cookie fits the child who wants 1, and the second cookie is too small for the child who wants 2 and is thrown away. One child is content, in two moves.

Children wanting 1 and 2, with cookies of size 1, 2 and 3: both children are fed in two moves, and the third cookie is never touched because there is nobody left to feed.

Children wanting 1, 2 and 3, with a single cookie of size 3: the cookie fits the child who wants 1, so it is spent there and one child is content. Spending it on the child who wants 3 would also feed one child, which is the point of the reading: the smallest child is never harder to please.

## A gap the walk closes

Children wanting 10, 9, 8 and 7, with cookies of size 5, 6, 7 and 8. The walk tries cookie 5 against child 7, fails, and throws the cookie away; the same for 6. Cookie 7 feeds child 7 and cookie 8 feeds child 8, so two children are content in four moves, and the two greediest children go without.

The example matters because the answer is two, not zero and not four: two cookies are large enough for somebody, and no more than two children can be fed by four cookies once the two small ones are gone.

## What the walk is not

It is not a choice of which child deserves a cookie. Every child is interchangeable except through its greed, and the reading never compares children with each other, only a child with a cookie. That is why sorting the children is enough and no other order of them helps.

It is also not a search over assignments. Trying every assignment of cookies to children does give the same count, which is what makes the reading checkable, but it costs the number of assignments rather than the number of cookies, and the row's practice is where that difference shows.

## The demo

The demo prints every case above with the walk's count and moves, the binary-search reading's count, and the exhaustive search's count wherever the row is small enough for one.

| Case | Content | Steps |
| --- | --- | --- |
| lesson 1, 2, 3 with 1, 1 | 1 | 2 |
| enough 1, 2 with 1, 2, 3 | 2 | 2 |
| one big cookie 3 | 1 | 1 |
| a gap 10, 9, 8, 7 | 2 | 4 |
| a hundred children | 98 | 100 |
| a thousand children | 934 | 1000 |

The two large cases are drawn from a fixed seed, so the page and the tests carry the same numbers. A hundred children and a hundred cookies drawn from one to fifty leave two children unfed; a thousand drawn from one to a thousand leave sixty-six unfed, and both readings agree on the count.

## The second reading

Feeding children smallest first and binary-searching the sorted jar for the smallest cookie that still fits gives the same count without walking the jar. A floor moves past each cookie that has been spent, so the search never looks at the same cookie twice.

The two readings agree on every case the row tests, including three hundred random rows. The walk is the one to remember because it needs no search, and the binary-search version is here to show that the count does not depend on the order the jar is scanned in.

## The third reading

The exhaustive search tries every assignment of cookies to children and returns the largest number of content children. It is exponential and only usable on tiny rows, which is exactly what makes it a check rather than an answer: it agrees with the walk on two hundred random rows and on every lesson case, so the walk's count is pinned by something that does not use the reading.

## What to read next

- [Why the smallest cookie that fits](../explanations/asg-smallest-that-fits.md)
- [Why the count is the most there is](../explanations/asg-optimal-count.md)
- [The three readings](../comparisons/asg-forms.md)
- [The ledger](../worked-examples/asg-ledger.md)
- [Practice](../problem-sets/asg-practice.md)
- [Sorted pair search](../../patterns/fixed-anchor-pair-search.md), the mapped technique for sorting plus two pointers
- [Chapter 21](../README.md)
