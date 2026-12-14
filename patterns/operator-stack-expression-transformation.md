# Operator Stack + Expression Transformation

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/18-infix-to-prefix.md) | [Root](../README.md)

## Central idea and why it works

An expression written with the operator between its operands hides its grouping. Transforming it into a form where the operator stands before its operands is the job of a stack of operators: operands are written out as soon as they are read, and an operator waits until nothing tighter can still arrive.

The direction of the read decides the comparison. Reading left to right for a postfix form, a new operator pops every operator on top that is at least as tight. Reading right to left for a prefix form, a new operator pops only the operators on top that are strictly tighter, because an equal one belongs to its left side and has to be written after it.

The associativity of the power is the one place the direction does not decide it. A right associative operator groups to the right, so in a prefix form the outer operator is the left one and it must be written first, which is why an equal power pops where an equal minus stays.

A bracket needs no precedence of its own: the closing bracket is a marker in a right to left read, and the opening bracket drains back to it, so everything inside is decided before anything outside is written. The working string is then reversed once, because the read met the rightmost operator first.

![Diagram: An operator waits by rank](diagrams/operator-stack-expression-transformation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The input is read in order"]
 A --> B["A value is written out"]
 B --> C["An operator waits by rank"]
 C --> D["A bracket drains the stack"]
 D --> E["The result is prefix"]
```

</details>

## Complexity and when to choose it

One read per character and one push and pop per operator and bracket, plus one reversal of the output, so the time is the length of the expression and the space is the number of operators waiting at once.

Choose it when the input is an expression and the answer is another form of the same expression. Choose the two step route when a postfix conversion already exists and only the reversal is missing, and a recursive descent when the grammar has several levels and the code should read like the grammar.

## Template implementation

The row's engine: one pass from the right, one comparison, one stack of waiting operators.

```java
    public static PrefixResult stack(String infix) {
        StringBuilder out = new StringBuilder();
        Deque<Character> ops = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = infix.length() - 1; i >= 0; i--) {
            char c = infix.charAt(i);
            reads++;
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
            } else if (c == ')') {
                ops.push(c);
                pushes++;
            } else if (c == '(') {
                while (!ops.isEmpty() && ops.peek() != ')') {
                    out.append(ops.pop());
                    pops++;
                }
                if (!ops.isEmpty()) {
                    ops.pop();
                    pops++;
                }
            } else {
                while (!ops.isEmpty() && ops.peek() != ')' && (prec(ops.peek()) > prec(c)
                        || (prec(ops.peek()) == prec(c) && c == '^'))) {
                    out.append(ops.pop());
                    pops++;
                }
                ops.push(c);
                pushes++;
            }
        }
        while (!ops.isEmpty()) {
            char c = ops.pop();
            pops++;
            if (c != ')') {
                out.append(c);
            }
        }
        return new PrefixResult(out.reverse().toString(), reads, pushes, pops);
    }
```

## Where it goes wrong

- Keeping the postfix comparison, which writes an equal operator in the wrong order.
- Treating the power like the other operators, which turns a right associative chain into a left one.
- Forgetting the final reversal, which returns the working string backwards.
- Writing an opening bracket out, or forgetting to drop the marker when its bracket closes.
- Leaving the stack undrained, which loses every operator that was still waiting.
- Reading left to right with this rule, which is the previous row's problem with the wrong comparison.

