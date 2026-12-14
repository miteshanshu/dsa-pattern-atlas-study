[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 816. Ambiguous Coordinates

Medium. A coordinate pair was written as two numbers, then the brackets, the comma, the space and any decimal points were removed, leaving one bracketed run of digits. The question is every pair the original could have been, where no number has a leading zero, no number ends in a zero after the point, and no decimal point stands without a digit before it.

## The solution

Two nested choices. The first cuts the digit run into two parts, one per number. The second writes each part as a number in every way it can be written: the whole run, or a decimal point after any of its digits. A writing is kept when it has no leading zero unless it is a single zero, and when the part after the point does not end in zero.

The pair is then put back as (x, y) with one space after the comma, which is what the published examples show.

## What it costs

The cut is tried at every position of the run, and each part is written once per position of its decimal point, so the work is quadratic in the length of the run and the memory is the list of answers. The published limit is twelve characters, so the run is at most ten digits.

## How it relates to the row

This is the row's cut with a different rule. The row cuts four pieces and asks whether each is an octet; this cuts two numbers and asks whether each is written without a wasted zero. The cut once and validate shape is the same, and the difference is that the row's pieces are fixed in count while these are fixed at two with a decimal point inside each.

![Diagram: Ambiguous coordinates](../diagrams/ip-solution-816.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One run of digits"] --> B["Cut it into two parts"]
 B --> C["Write each part with or without a point"]
 C --> D["Refuse a leading zero"]
 D --> E["Refuse a trailing zero after the point"]
```

</details>

## The accepted source

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> ambiguousCoordinates(String s) {
        String digits = s.substring(1, s.length() - 1);
        List<String> out = new ArrayList<>();
        for (int cut = 1; cut < digits.length(); cut++) {
            for (String left : numbers(digits.substring(0, cut))) {
                for (String right : numbers(digits.substring(cut))) {
                    out.add("(" + left + ", " + right + ")");
                }
            }
        }
        return out;
    }

    private List<String> numbers(String run) {
        List<String> out = new ArrayList<>();
        if (run.length() == 1) {
            out.add(run);
            return out;
        }
        if (run.charAt(0) != '0') {
            out.add(run);
        }
        for (int point = 1; point < run.length(); point++) {
            String whole = run.substring(0, point);
            String part = run.substring(point);
            if (whole.length() > 1 && whole.charAt(0) == '0') {
                continue;
            }
            if (part.charAt(part.length() - 1) == '0') {
                continue;
            }
            out.add(whole + "." + part);
        }
        return out;
    }
}
```
