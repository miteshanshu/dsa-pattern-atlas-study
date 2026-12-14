# 997. Find the Town Judge

## The statement

In a town of n people, a trust is a pair where one person trusts another. The judge trusts nobody, everybody else trusts the judge, and there is exactly one such person if there is one at all. Return the judge, or minus one.

The official examples answer two for two people and one trust, three for three people where one and two both trust three, and minus one for three people where three also trusts one.

## Hints

A trust is a directed edge: it leaves one person and enters another.

The judge is trusted by everyone else, which is an in degree of n minus one.

The judge trusts nobody, which is an out degree of zero.

Both counts are needed: one person can be trusted by everybody and still trust somebody.

## The solution

Two counts are kept per person, one for the trusts leaving and one for the trusts entering. Each trust moves one count at each of its ends, and the guards above the two lines refuse a trust that does not join two people and a person outside the town.

```java
                trusts[pair[0]]++;
                trustedBy[pair[1]]++;
```

The judge is then the person whose in degree is n minus one and whose out degree is zero, and the answer is minus one when nobody fits.

## Why both counts are needed

One directed edge moves both counts at once, one up at each of its ends, so a person who is trusted by everybody can still be disqualified by a single trust they gave. The third official example is exactly that case: three is trusted by one and two, and three trusts one, so three is not the judge.

The two counts also keep the problem honest for one person: with one person and no trusts, the in degree is zero, which is n minus one, and the out degree is zero, so that person is the judge.

## What it costs

One pass over the trusts fills both counts and one pass over the people finds the judge, so the time is the number of trusts plus the number of people. The two arrays hold one entry per person, so the space is the number of people.

![Diagram: two counts per person, read together](../diagrams/gb-solution-997.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Trusts] --> B[Leaves: add to tail]
    A --> C[Enters: add to head]
    B --> D[Out degree per person]
    C --> E[In degree per person]
    D --> F{Out is zero?}
    E --> G{In is n minus one?}
    F --> H[Both hold: the judge]
    G --> H
    F --> I[Otherwise minus one]
    G --> I
```

</details>

## Where to read next

- [The practice route](../problem-sets/gb-practice.md)
- [1791. Find Center of Star Graph](find-center-of-star-graph-1791.md)
- [What a direction changes](../explanations/gb-directions.md)
- [The row itself](../notes/01-graph-basics.md)
