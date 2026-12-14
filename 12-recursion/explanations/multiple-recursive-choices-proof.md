# Why the search is correct

[Recursion](../README.md) | [Repository root](../../README.md)

This page proves that the search records exactly the allowed words, each once and in alphabet order, that it leaves the shared word as it found it, and that the calls and the depth are as claimed.

![Diagram: the invariant](../diagrams/multiple-recursive-choices-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Claim: records the allowed words"] --> B
 B["Base: a full word is recorded"] --> C
 C["Each letter gives a branch"] --> D
 D["Add, call, take it off"] --> E
 E["Words are in alphabet order"]
```

</details>

## What a call promises

Let `w` be the word when a call starts, and let its length be `p`. Let `A(w)` be the set of allowed words of length `n` that start with `w`, listed in alphabet order. The promise is this. The call records a copy of each word of `A(w)` in that order, one time each, and when it returns the shared word is equal to `w` again.

## The proof by induction on the number of positions left

If `p = n`, the call records a copy of `w` and returns without a change. The set `A(w)` holds `w` alone, so the promise holds.

Now take `p < n` and assume the promise for words of length `p + 1`. The call goes through the letters in alphabet order. A letter that the rule forbids after `w` makes no call, and no allowed word starts with `w` followed by that letter, because the rule looks at the neighbours and a word that breaks it is not allowed. For an allowed letter `c`, the call adds `c`, so the shared word is `wc`, and makes one call. By the assumption that call records `A(wc)` in order and leaves the word equal to `wc`. The call then removes the last letter, which gives `w` again. Every word of `A(w)` begins with `w` and a single next letter, so `A(w)` is the union of the sets `A(wc)` for the allowed letters `c`, and these sets do not overlap. Going through the letters in order records the union with the words of the first letter first. Within one letter the words are in order by the assumption. So the whole list is in alphabet order, each word appears once, and the word is `w` on return.

The first call has the empty word, and `A` of the empty word is every allowed word, so the search records the answer. A length of 0 gives the empty word once.

## The calls

A call exists for each allowed word of each length from 0 to `n`, since a call for a word of length `p` is made exactly when the word is allowed. The number of calls is the number of allowed words of length 0, plus length 1, up to length `n`. Without a rule that is `1 + k + k^2 + ... + k^n`. For the rule of no equal neighbours it is `1 + k + k(k - 1) + k(k - 1)^2 + ...`. For 3 letters and length 3 that is `1 + 3 + 6 + 12 = 22`. The tests compute this sum from the sizes and compare it with the count made by running the search for 800 random cases.

## The depth

Each call waits on at most one call below it, and a call at position `p` is made only from position `p - 1`. So the calls waiting at one time are those of positions 0 to `n`, which is `n + 1` calls. The depth does not grow with the number of words.

## What the proof does not prove

It does not prove the three practice solutions. They have their own arguments on their pages. It does not cover rules that look further back than the neighbour. And it does not bound the time by anything better than the number of calls plus the cost of copying the words.
