# Balance Counter / Stack

[Stack](../15-stack/README.md) | [Main lesson](../15-stack/notes/04-minimum-additions-to-balance-parentheses.md) | [Root](../README.md)

## Central idea and why it works

A string of one bracket type is balanced exactly when no prefix has more closers than openers and the totals are equal. Counting what is missing from that statement gives both halves of the answer: every prefix that would go below zero is a closer with no opener, and the balance at the end is the openers nothing closed.

The record can be a single number or a stack of the openers, because both maintain the same quantity, the openers read and not yet closed once the dips have been paid for. The counter is smaller, and the stack can tell the openers apart.

![Diagram: A counter and a stack](diagrams/balance-counter-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A counter tracks the balance"]
 A --> B["A stack tracks the openers"]
 B --> C["A dip is a need"]
 C --> D["Left open is a need too"]
```

</details>

## Recognition and preconditions

Use this when a string of brackets has to be repaired rather than judged, and the question is a number: insertions, deletions, swaps, or the depth.

- One bracket type. With several, a counter cannot see a wrong type and the stack is needed.
- A repair that adds or removes characters anywhere, which is what makes the two needs independent.
- A count rather than a structure. If the pairs or their positions are needed, keep the stack.
- The totals checked at the end, because a string can dip nowhere and still leave openers.

## Template implementation

The counter from this row: one number, a dip count, and a reset at each dip.

```java
    public static BalanceResult count(String s) {
        int balance = 0;
        int before = 0;
        int lowest = 0;
        int reads = 0;
        for (int i = 0; i < s.length(); i++) {
            reads++;
            balance += s.charAt(i) == '(' ? 1 : -1;
            if (balance < lowest) {
                lowest = balance;
            }
            if (balance < 0) {
                before++;
                balance = 0;
            }
        }
        return new BalanceResult(before + balance, before, balance, reads, 0, 0, lowest);
    }
```

## Complexity and when to choose it

One read per character, so the time is the length and the space is constant. Choose it whenever the string has one type and the answer is a count. Choose the stack when the openers have to be matched to particular closers, or when a wrong type has to be reported.

## Where it goes wrong

- Not resetting the balance after a dip, which makes a later opener repay an earlier debt.
- Reporting the deepest dip as the answer, when the answer is the number of dips plus the final balance.
- Adding the openers left to the dips without checking what the question counts.
- Using the counter on a string with more than one bracket type.
- Treating a swap or a two closer grammar as the plain count, when each changes the unit being counted.
