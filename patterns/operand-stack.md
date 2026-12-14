# Operand Stack

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/19-postfix-evaluation.md) | [Root](../README.md)

## Central idea and why it works

When an expression is written so that an operator follows its operands, the values that are read but not yet used are exactly what a stack holds. A value is pushed when it arrives, and an operator takes the two values on top, applies itself and pushes the result, so the height of the stack falls by one per operator and one value is left at the end.

The reason the top two are the right operands is that an operand is written only after everything it depends on, so by the time an operator appears, both of its operands are finished values sitting on top of the stack.

The order of the two pops is the part that is easy to get wrong. The right operand was written second, so it is on top and is popped first; the left one is popped second. Swapping them turns every subtraction and division around.

![Diagram: A value is pushed, an operator pops two](diagrams/operand-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values arrive in order"]
 A --> B["A value is pushed"]
 B --> C["An operator pops two"]
 C --> D["Its result goes back"]
 D --> E["One value is the answer"]
```

</details>

## Complexity and when to choose it

One read per character, one push per value and two pops per operator, so the time is the length of the expression and the space is the number of values waiting at once, which is the nesting depth.

Choose it when the input is postfix, when a tree has to be evaluated children first, or when a machine has to run an expression it cannot parse again. Choose an operator stack when the input is infix and the order has to be decided first.

## Template implementation

The row's engine: one pass, one stack of values, two pops per operator.

```java
    public static EvalResult stack(String postfix) {
        Deque<Integer> values = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);
            reads++;
            if (isOp(c)) {
                int right = values.pop();
                int left = values.pop();
                pops += 2;
                values.push(apply(c, left, right));
                pushes++;
            } else {
                values.push(c - '0');
                pushes++;
            }
        }
        int value = values.isEmpty() ? 0 : values.pop();
        return new EvalResult(value, reads, pushes, pops);
    }
```

## Where it goes wrong

- Popping the left operand first, which reverses every subtraction and division.
- Applying an operator with fewer than two values on the stack, which throws on a malformed expression.
- Pushing a multi digit number one digit at a time, which needs a number buffer before the push.
- Leaving more than one value at the end, which means the expression was not a single postfix expression.
- Forgetting the integer division rule, which changes the answer for a negative intermediate value.

