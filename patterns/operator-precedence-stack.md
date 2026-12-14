# Operator Precedence Stack

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/17-infix-to-postfix.md) | [Root](../README.md)

## Central idea and why it works

An expression written with the operator between its operands hides its grouping in a table of precedences. The stack makes that grouping explicit: operands go out as soon as they are read, and operators wait on a stack until nothing tighter can still arrive.

The reason the stack is the right shape is that an operator's operands are the two values written most recently before it. Writing an operator late is fine as long as nothing looser is written before it, so the stack holds exactly the operators that are still owed a position, ordered from loosest at the bottom to tightest at the top.

Two comparisons make the whole rule. A tighter operator on top pops, because it belongs to the operands already read. An equal one on top pops as well, because equal operators group to the left. The single exception is a right associative operator such as the power, where the equal one stays.

Brackets need no precedence of their own: an opening bracket is pushed as a marker, and a closing bracket pops until its marker, so everything inside is decided before anything outside is written.

![Diagram: An operator waits by rank](diagrams/operator-precedence-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The input is read in order"]
 A --> B["A value is written out"]
 B --> C["An operator waits by rank"]
 C --> D["A closer drains the stack"]
 D --> E["The result is postfix"]
```

</details>

## Complexity and when to choose it

One read per character and one push and pop per operator and bracket, so the time is the length of the expression and the space is the number of operators waiting at once, which is the nesting depth for a bracketed expression.

Choose it when the input is an expression and the answer is its structure, its postfix form or its value. Choose a plain scan when there is no precedence to resolve, and a recursive descent when the grammar has several levels and the code should read like the grammar.

## Template implementation

The row's engine: one pass, one comparison, one stack of waiting operators.

```java
    public static ShuntResult stack(String infix) {
        StringBuilder out = new StringBuilder();
        Deque<Character> ops = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            reads++;
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
            } else if (c == '(') {
                ops.push(c);
                pushes++;
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    out.append(ops.pop());
                    pops++;
                }
                if (!ops.isEmpty()) {
                    ops.pop();
                    pops++;
                }
            } else {
                while (!ops.isEmpty() && ops.peek() != '(' && (prec(ops.peek()) > prec(c)
                        || (prec(ops.peek()) == prec(c) && c != '^'))) {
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
            if (c != '(') {
                out.append(c);
            }
        }
        return new ShuntResult(out.toString(), reads, pushes, pops);
    }
```

## Where it goes wrong

- Popping only the strictly tighter operators, which reverses the order of `a-b-c`.
- Popping the equal operator for the power as well, which reverses `a^b^c`.
- Writing an opening bracket out, or forgetting to drop it when its closing bracket arrives.
- Leaving the stack undrained, which loses every operator that was still waiting.
- Mixing multi digit numbers into a one character loop, which needs a number buffer before the precedence rule applies.

