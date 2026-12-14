[Patterns](../README.md) | [Repository root](../README.md)

# Reverse Traversal + Stack

## Central idea and why it works

Some sequences are written so that the item which decides everything comes last. A prefix expression is the standard case: its first token is the outermost operator and its operands come after it, so a pass from the left meets an operator before either of its sides is known.

Reading the sequence from the right end fixes the order. Every operator is then reached after both of its sides have been reduced to a single value, so a stack of values holds exactly what the operator needs, and one pass produces the answer.

The rule has three parts:

- Read the sequence from the right end, one item at a time.
- Push each operand as it is met.
- For an operator, pop its left side first and its right side second, apply it, and push the result.

The first pop is the left side because, in a prefix expression, the group nearest the operator on its right is its left subtree. Getting that order wrong turns every subtraction and division around, which is the mistake this pattern is easiest to make.

## Complexity and when to choose it

One read per item, one push per operand and per result, two pops per operator, so the time is the length of the sequence and the space is the number of values waiting at once, which is the nesting depth of the expression.

Choose it when the sequence is in prefix order, when the deciding item comes after the items it uses, or when a right to left pass is the natural direction and a stack is the memory of what is still open. Choose an operator stack when the sequence is infix and the order still has to be decided, and choose a plain left to right pass when the deciding item comes first.

## Template implementation

The row's engine: one pass from the right end, one stack of values, the left side popped first.

```java
    public static EvalResult stack(String expression) {
        String[] tokens = expression.trim().split("\\s+");
        Deque<Integer> stack = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = tokens.length - 1; i >= 0; i--) {
            String token = tokens[i];
            reads++;
            if (isNumber(token)) {
                stack.push(Integer.parseInt(token));
                pushes++;
            } else {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("not enough operands for " + token);
                }
                int left = stack.pop();
                int right = stack.pop();
                pops += 2;
                stack.push(apply(token, left, right));
                pushes++;
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("expression leaves " + stack.size() + " values");
        }
        int value = stack.pop();
        return new EvalResult(value, reads, pushes, pops, pushes - pops);
    }
```

## Where it goes wrong

- Popping the right side first, which reverses every subtraction and division.
- Reading from the left, where an operator arrives before its operands and nothing can be applied.
- Pushing a multi digit number one digit at a time instead of reading it whole.
- Leaving more than one value at the end, which means the sequence held more than one expression.
- Applying an operator with fewer than two values waiting, which must be refused rather than guessed.

![Diagram: the pattern in five steps](diagrams/reverse-traversal-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the sequence backwards"]
 A --> B["Push each operand"]
 B --> C["Pop left then right"]
 C --> D["Push the result"]
 D --> E["One value is the answer"]
```

</details>

