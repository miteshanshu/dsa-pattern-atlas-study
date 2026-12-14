[Stack](../README.md) | [Repository root](../../README.md)

# 1807. Evaluate the Bracket Pairs of a String

## What the problem asks

A string holds bracket pairs, each with a non empty key inside. A list of pairs gives the value of some keys. Every key is replaced by its value, or by a question mark when the list has no value for it, and everything outside the brackets stays as it is.

The official contract is at https://leetcode.com/problems/evaluate-the-bracket-pairs-of-a-string/ and the examples are `(name)is(age)yearsold` with the values `name` and `age`, `hi(name)` with a value for a different key, and `(a)(a)(a)aaa` with one value used three times.

## Three hints, in order

- One pass is enough: a key starts at an opening bracket and ends at the next closing bracket.
- A hash map from key to value answers each lookup in constant time, and a missing key is the question mark case.
- The text outside the brackets is copied through, so the output is built in the same order as the input.

## The solution

The pass keeps a buffer for the output. When it meets an opening bracket it finds the closing one, takes the key between them, writes its value or the question mark, and continues after the bracket. Any other character is written through.

```java
    public static String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> values = new HashMap<>();
        for (List<String> pair : knowledge) {
            values.put(pair.get(0), pair.get(1));
        }
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == '(') {
                int close = s.indexOf(')', i);
                String key = s.substring(i + 1, close);
                out.append(values.getOrDefault(key, "?"));
                i = close + 1;
            } else {
                out.append(c);
                i++;
            }
        }
        return out.toString();
    }
```

## Complexity

One pass over the string, with each key looked up once, so the time is the length of the string plus the number of keys, and the space is the size of the map plus the output.

## Where it goes wrong

- Reading past the closing bracket, which drops the rest of the string.
- Treating an empty value as missing, which turns a valid empty replacement into a question mark.
- Building the answer by replacing keys one at a time, which can rewrite text that a value itself contains.
- Forgetting that a key may appear many times, which the third official example shows.

![Diagram: the key buffer pass](../diagrams/pe-solution-1807.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Scan left to right"]
 A --> B["Collect a key"]
 B --> C["Write its value"]
 C --> D["Unknown key gives ?"]
```

</details>

