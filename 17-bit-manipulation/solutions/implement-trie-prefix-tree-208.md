[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 208. Implement Trie (Prefix Tree)

## What the problem asks

A class is needed that stores words and answers whether a word was stored and whether any stored word begins with a given prefix.

The official contract is at https://leetcode.com/problems/implement-trie-prefix-tree/ and its example answers `null`, `null`, `true`, `false`, `true`, `null` and `true` for its seven operations.

## Three hints, in order

- One node per letter, with a branch for each letter that can follow it.
- A word ends at a node, so the end must be marked there and not only implied by the path.
- A search reads a whole path and checks the end mark; a prefix check reads part of a path and checks nothing else.

## The solution

```java
    public void insert(String word) {
        require(word);
        int node = 0;
        for (int i = 0; i < word.length(); i++) {
            int letter = word.charAt(i) - 'a';
            node = step(node, letter);
        }
        ends[node] = true;
    }
```

The `step` helper follows the branch when it exists and creates it when it does not, which is the same create-if-missing walk the bit trie uses. Search reads the path and returns the end mark at the last node, so a stored prefix is not mistaken for a stored word; the prefix check reads the same path and stops before the end mark matters.

## What it costs

- One step per letter for every operation.
- One node per distinct prefix, shared between words that begin the same way.
- No comparison between words, which is what makes the prefix question cheap.

## What the tests check

- The official example in order, including the shorter word inserted after the longer one.
- An empty word, a missing branch, a prefix that is longer than anything stored, and a repeated insert that must not grow the tree.
- Null words, refused.

![Diagram: follow, create, mark](../diagrams/bt-solution-208.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each letter] --> B[Follow or create the branch]
  B --> C[Mark the word's end]
  C --> D[Search and prefix read the same walk]
```

</details>
