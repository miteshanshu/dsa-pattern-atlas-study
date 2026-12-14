# The recursion, counting and a queue

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the methods](../diagrams/multiple-recursive-choices-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion: one shared word"] --> B
 B["Counting: every number in base k"] --> C
 C["Queue: grow all prefixes together"] --> D
 D["Same words on every case"] --> E
 E["Pruning is the difference"]
```

</details>

## Three ways to list the words

- The recursion of the lesson. One shared word grows and shrinks, and the call stack holds the position.
- Counting. The class `ChoicesOracle` has it as `wordsByCounting`. It counts from 0 to `k^n - 1`, writes each number in base `k` as a word, and keeps the words that obey the rule.
- A queue. It has all the prefixes of one length, and it makes the prefixes of the next length by adding each letter to each prefix. `ChoicesOracle` has it as `lettersByQueue` for the phone keys.

## Same answers

The recursion and the counting loop give the same lists for 800 random cases of up to 5 letters and length up to 6, and the queue gives the same lists as the recursion for 800 random digit strings. Counting is also a check that does not share the idea of the recursion, since it never builds a word one letter at a time.

## Where each wins

- The recursion can stop a branch early. A forbidden letter removes everything below it. Counting writes out every one of the `k^n` words and only then filters, so with a strong rule it does far more work than it needs to.
- The recursion holds one word and `n + 1` calls. The queue holds every prefix of one length at the same time, which is as many as the number of words near the end. The queue is useful when the answer should be built level by level.
- Counting is the shortest to write and the easiest to trust, which is why it is the oracle.
- Only the recursion can carry other state down the calls and bring a value back, as problem 282 does with its running value and its last term.

## The cost

All three need time at least the size of the answer. The recursion makes one call for each allowed prefix, as the ledger shows, and each leaf copies a word of length `n`. For 3 letters and length 10 the answer has 59049 words and the search makes 88573 calls. With the rule of no equal neighbours the answer has 1536 words, and the recursion never visits the other branches.

## Measured against the tests

The tests compare the recursion with the counting loop, check the sums of the levels against the calls made, run 3 letters at length 10, and compare 257, 17 and 282 with a stack, a queue and a brute force over every gap. The depth is small for every case, so no test needs a larger stack.
