# State Tracking for Integer Parsing

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## A sign is allowed once, not whenever it appears

State tracking records which interpretation of a character is still allowed. Before the first nonspace character, a space can be skipped and a sign can be consumed. After that point, only digits can extend the number. A sign or space in the digit phase ends conversion. The same character can therefore have different meaning depending on what has already been read.

The implementation needs two stored states, LEADING and NUMBER. Returning from the function represents the terminal state. There is no need for a boolean for every possible transition. An empty digit prefix naturally has value zero, so a separate digit-seen flag is not needed when both no-digits and numeric zero produce the same result.

![Diagram: leading and number states with terminal exits](../05-strings/diagrams/integer-parser-states.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["LEADING"] -->|ASCII space| A
    A -->|One sign| B["NUMBER"]
    A -->|Digit| C["Check and process same digit"]
    C --> B
    A -->|Other| D["Return zero"]
    B -->|Digit| E["Check and accumulate"]
    E --> B
    B -->|Other or end| F["Return current signed value"]
```

</details>

## Avoid dropping the first digit

When the first nonspace character is a sign, consume it and continue with the next character. When it is a digit, change state but process that same character. An unconditional continue after leaving LEADING would accidentally drop the first digit. For input 42, that bug would produce 2.

Once the state is NUMBER, the parser never returns to LEADING. This proves a space after a sign is not skipped and a later sign is not accepted. The loop index advances once per character, so progress is explicit. There is no backtracking or repeated scanning of an earlier prefix.

## Implementation reasoning

The accumulator stores the negative value of the consumed digit magnitude. Negative accumulation is a numeric representation choice, not another parsing state. It lets the method represent the magnitude of the signed minimum without first requiring its unavailable positive int counterpart.

## Template implementation

```java
    private enum State { LEADING, NUMBER }

    /** State-machine parser using only int arithmetic and negative accumulation. */
    public static int atoiStateMachine(String text) {
        Objects.requireNonNull(text, "text");
        State state = State.LEADING;
        boolean negative = false;
        int result = 0;
        int limit = -Integer.MAX_VALUE;
        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);
            if (state == State.LEADING) {
                if (current == ' ') continue;
                state = State.NUMBER;
                if (current == '+' || current == '-') {
                    negative = current == '-';
                    limit = negative ? Integer.MIN_VALUE : -Integer.MAX_VALUE;
                    continue;
                }
            }
            if (current < '0' || current > '9') break;
            int digit = current - '0';
            if (result < limit / 10) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result *= 10;
            if (result < limit + digit) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            result -= digit;
        }
        return negative ? result : -result;
    }
```

The limit starts at -2147483647 for a positive result. A minus sign changes it to -2147483648. The first bound check protects multiplication. The second protects subtracting the new digit. Only the final positive conversion negates the accumulator, and that path never contains Integer.MIN_VALUE. The [overflow guide](decimal-overflow-handling.md) derives the inequalities rather than asking me to memorise them.

For `" -042"`, the states are LEADING for the space, NUMBER after the minus, then NUMBER for 0, 4 and 2. The accumulated values are 0, -4 and -42. The final negative sign leaves -42 unchanged. For `"0-1"`, the first zero enters NUMBER and is processed. The minus then terminates the scan. There is no state transition that resumes parsing at the final 1.

## State proof and costs

At the start of each loop iteration, LEADING means every earlier character was an ASCII space. NUMBER means the optional sign opportunity has been used and every consumed numeric character belongs to one contiguous digit run. The sign and accumulator describe that run. Every transition preserves those claims or returns the completed result. Each position is visited at most once, giving O(n) worst-case time and O(1) auxiliary space.

The state representation does not improve the asymptotic bound over the [indexed baseline](decimal-prefix-parsing.md). Both are linear and constant-space. The state machine puts permission changes in one loop. The phased version puts them in separate blocks. I would choose the version whose control flow is easiest to check for the actual grammar, not claim that an enum makes a parser faster.

## Where this template stops fitting

A strict parser that must distinguish no digits from zero needs an additional result status or consumed-digit flag. A parser that returns a suffix position must preserve its cursor even after saturation. Decimal fractions and exponents need more states. Locale-sensitive formats need an explicit locale contract. A finite state machine describes syntax; it does not automatically solve range checking or Unicode interpretation.

Test transitions as well as final numbers. Include all-space input, a bare sign, a second sign, space after a sign, a nondigit first, a nondigit after digits, leading zeros and both signed limits. The [practice solutions](../problem-sets/integer-parsing-practice.md) and [compiled tests](../05-strings/src/test/java/atlas/strings/IntegerParsingTest.java) use independent mathematical oracles so two similar implementations cannot validate the same shared mistake by agreement alone.
