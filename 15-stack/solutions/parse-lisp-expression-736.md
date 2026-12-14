[Stack](../README.md) | [Repository root](../../README.md)

# 736 Parse Lisp Expression

## What the problem asks

A Lisp-like expression to evaluate: `let` binds a name to the value of an expression and continues with more pairs and a body, `add` and `mult` combine two expressions, a name reads from the innermost scope outward, and an integer stands for itself. The official statement is at https://leetcode.com/problems/parse-lisp-expression/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Tokenize first: a bracket, a space and a word are three different things, and once the string is a list of tokens the parser can walk it with an index instead of re-reading characters.

</details>

<details>
<summary>Hint two</summary>

A `let` has an odd number of expressions between its brackets, because every pair takes two and the body takes one. Split the range into expressions, bind the pairs in order, then evaluate the last one as the body.

</details>

<details>
<summary>Hint three</summary>

Keep a stack of maps, one per open `let`, push a fresh map on entry and pop it on exit. A name is looked up from the top of the stack downward, so an inner binding shadows an outer one and disappears when the bracket closes.

</details>

## The solution

One tokenizer, one recursive evaluation and one stack of scopes.

```java
    public static int evaluate(String expression) {
        List<String> tokens = tokens(expression);
        return eval(tokens, 0, tokens.size(), new ArrayList<Map<String, Integer>>());
    }
```

The split helper walks the token range and cuts it at every top level bracket, which is what turns a flat token list back into expressions.

## Complexity

Each token is visited a constant number of times, so the time is the number of tokens and the space is the nesting depth of the scopes.

## Where it goes wrong

- Treating the last pair of a `let` as a binding, when it is the body.
- Reading the body before the pairs are bound, which leaves the names unbound.
- Keeping one flat map, so an inner binding leaks into the outer scope after the bracket closes.
- Looking up a name from the outermost scope inward, which reads a shadowed value.
- Splitting on spaces without separating the brackets, which merges a bracket into a name.

![Diagram: Split, bind, evaluate](../diagrams/ost-solution-736.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Split the parts"]
 A --> B["Bind each pair"]
 B --> C["Evaluate the body"]
```

</details>

