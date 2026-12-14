# Solution: Number of Atoms (726)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 726](../diagrams/tail-recursion-solution-726.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Scan from a position into a map"] --> B
 B["End or ): stop and return"] --> C
 C["Open: scan the group in a new map"] --> D
 D["Read the number, add it times"] --> E
 E["Atom: read name and count"] --> F
 F["Call for the next token"]
```

</details>

## Problem and contract

[Problem 726](https://leetcode.com/problems/number-of-atoms/) gives a chemical formula and asks for the count of each atom, as a string with the names in sorted order and each count written only when it is more than 1. An atom is an upper case letter and then lower case letters. Official examples: `H2O` gives `H2O`, `Mg(OH)2` gives `H2MgO2` and `K4(ON(SO3)2)2` gives `K4N2O14S4`. Official constraints: a length of 1 to 1000, letters, digits and parentheses, and a valid formula.

## Approach

A call scans from a position and adds what it reads to the map it was given. At the end of the string or at a closing parenthesis it returns its position. At an opening parenthesis it makes a new map, scans the group into it, reads the number after the closing parenthesis, adds the counts of the group times that number to its own map, and calls for the position after the number. At an atom it reads the name and the count and adds them, and then calls for the position after the count. Each call ends with a call for the next token, and the map is the accumulator. The call for a group is not a tail call, since its position is used. By induction on the length that is left, a call adds exactly the counts of the tokens from its position to the stop, and the map is sorted by name, so the string is in sorted order. The depth is up to the number of tokens, at most about 1000.

## Native code

```java
import java.util.Map;
import java.util.TreeMap;

/** Standalone solution: a call scans the formula from a position and adds what it reads to the map it was given. A group in parentheses gets a new map, which is multiplied and then added. Each call ends by calling for the position after the token it read. */
public final class CountOfAtoms {
    public String countOfAtoms(String formula) {
        Map<String, Integer> total = new TreeMap<>();
        scan(formula, 0, total);
        StringBuilder out = new StringBuilder();
        for (Map.Entry<String, Integer> e : total.entrySet()) {
            out.append(e.getKey());
            if (e.getValue() > 1) out.append(e.getValue());
        }
        return out.toString();
    }

    /** Reads tokens from i until a closing parenthesis or the end, and returns the position where it stopped. */
    private int scan(String f, int i, Map<String, Integer> acc) {
        if (i == f.length() || f.charAt(i) == ')') return i;
        if (f.charAt(i) == '(') {
            Map<String, Integer> inner = new TreeMap<>();
            int close = scan(f, i + 1, inner);
            int j = close + 1;
            int times = 0;
            while (j < f.length() && Character.isDigit(f.charAt(j))) times = times * 10 + (f.charAt(j++) - '0');
            if (times == 0) times = 1;
            for (Map.Entry<String, Integer> e : inner.entrySet()) acc.merge(e.getKey(), e.getValue() * times, Integer::sum);
            return scan(f, j, acc);
        }
        int j = i + 1;
        while (j < f.length() && Character.isLowerCase(f.charAt(j))) j++;
        String name = f.substring(i, j);
        int count = 0;
        while (j < f.length() && Character.isDigit(f.charAt(j))) count = count * 10 + (f.charAt(j++) - '0');
        if (count == 0) count = 1;
        acc.merge(name, count, Integer::sum);
        return scan(f, j, acc);
    }
}
```

## Complexity

Time O(n * m log m) in the worst case for `n` characters and `m` distinct atoms, since each group adds its map to the one above. Space O(n) for the calls and the maps.

## What was tested

The official examples above, a repeated atom, a group without a number, a group with a number, 800 random formulas of nested groups against a scan from the right with a stack of multipliers, a formula of 1000 letters, and a formula of 499 nested pairs of parentheses, all on the ordinary stack, in the module tests, plus 6000 random formulas from a separate harness (seed 1055) against a repeated expansion of the innermost group as text. No online verdict is claimed.

## Mistakes to avoid

- Reading a count of 1 as no number at all and then skipping the next token.
- Reading only one digit of a count, which breaks for 10 and more.
- Reading only one lower case letter of a name.
- Adding the counts of a group before they are multiplied.
- Writing a count of 1 in the answer.
