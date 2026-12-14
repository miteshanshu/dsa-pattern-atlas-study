[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the infix to prefix row

## What the row already holds

The row's own question is the prefix string, and both routes for it are complete here, so no practice slot is spent on the plain version. The two picks are two other grammars read in one pass with a stack of frames, which is the same discipline applied where there is no precedence table to consult.

## Pick one: 736 Parse Lisp Expression, Hard

A Lisp-like expression where every operator already stands in front of its operands, with `let` binding pairs of names and values, `add` and `mult` combining two expressions, and scopes nested by brackets. The official examples are a nested `let` with a `mult` answering fourteen, a rebinding `let` answering two, and a `let` whose body follows several bindings answering five. The official statement is at https://leetcode.com/problems/parse-lisp-expression/ and the method name evaluate follows the official template.

The lesson is the row's prefix order made executable: the operator is read before its operands, so the parser has to hold the parts it has not evaluated yet and evaluate them in the order the brackets close. The scope is a stack of maps, and a name is looked up from the innermost scope outward, which is the same "the newest frame is the first one used" rule as the operator stack.

## Pick two: 385 Mini Parser, Medium

A serialization of a nested list, with brackets for a list and commas between elements, and the answer is the deserialized structure. The official examples are a bare number answering a single integer, and a three level list answering `[123,[456,[789]]]`. The official statement is at https://leetcode.com/problems/mini-parser/ and the method name deserialize follows the official template. The platform supplies a NestedInteger interface; the repository mirrors it as NestedInt so the parser can be checked here.

The lesson is the row's bracket marker with a structure attached. An opening bracket pushes a new frame, a digit builds a number, a comma or a closing bracket commits the number to the frame on top, and a closing bracket pops the frame into its parent.

## How the two fit the row

- 736 reads prefix expressions, so the operator-first order the row produces is the order it consumes.
- 385 keeps one frame per open bracket, which is the marker the row pushes and drains.
- Neither is the row's own question, and each page says plainly which part of the row it uses.

## What to do

1. Write the token stream for the first official 736 example and mark which tokens are names, which are values and which are operators.
2. Say why a `let` binding is visible in the body but not outside its bracket.
3. Trace 385 on the second official example and write the stack of frames after each bracket.
4. Say why a bare number needs no frame at all.

![Diagram: Two nested grammars](../diagrams/ost-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["736 nests scopes"]
 A --> B["385 nests lists"]
 B --> C["Both parse in order"]
```

</details>

