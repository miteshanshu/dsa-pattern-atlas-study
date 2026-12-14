# 937. Reorder Data in Log Files

[Official problem](https://leetcode.com/problems/reorder-data-in-log-files/) | Medium | [Practice route](../problem-sets/multiple-conditions-practice.md) | [Chapter](../README.md) | [Root](../../README.md)

## Different log types have different keys

A log begins with an identifier, a single separating space and at least one content token. Letter-log content uses lowercase letters. Digit-log content uses digits. Letter logs come first, ordered by content and then identifier. Digit logs retain their input order. The current official difficulty is Medium.

The direct reference separates letters and digits, repeatedly selects the smallest remaining letter by content/identifier, then appends digits unchanged. For n logs of maximum length L, repeated selection costs `O(n² * L)` worst-case character work, with O(n) references plus parsing work if substrings are retained. This baseline makes the digit policy hard to confuse with a numeric sort.

![Diagram: multiple-conditions-937](../diagrams/multiple-conditions-937.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Choose exactly one pair case"]
 space
 B["Different types<br/>Letter before digit, then stop"]
 space
 C["Both letters<br/>Content, then id, then source index"]
 space
 D["Both digits<br/>Source index only, no numeric sort"]
```

</details>

## Decorate once, sort one fixed rule

The implementation parses each log once into original text, identifier, content, type and source index. Comparing two different types returns letters first. Comparing two digits uses source index and does not inspect their numeric text. Comparing two letters uses content, then identifier, then source index for exact ties.

The source index makes the arrival tie explicit. A stable object sort with zero comparisons between digit logs is another valid implementation, but the provided comparator does not need stability to express that policy. Partitioning and sorting only letters is also an alternative, not a required stage before this decorated sort.

For `dig1 8 1 5 1`, `let1 art can`, `dig2 3 6`, `let2 own kit dig`, `let3 art zero`, the letters' content order is `art can`, `art zero`, `own kit dig`. Their identifiers do not decide any pair in this example because contents already differ. The digits stay `dig1`, then `dig2`, even though their numbers do not follow numeric order.

For `b art can` and `a art can`, content ties and identifier a wins. For two identical complete logs, source index preserves their existing positions as separate occurrences. No log is deduplicated.

## Correctness and costs

Type order separates the two required groups. Within the letter group, lexicographic content/identifier order matches the statement. Within the digit group, ascending source index matches arrival order. These conditional comparisons form one lawful order, and source indices provide a fixed final tie key. Copying original strings from the sorted decorations preserves every log exactly once.

Parsing and retained substrings cost `O(n * L)` character work and storage in the worst case on Java 17. Sorting takes O(n log n) comparisons, each up to O(L) for tied-prefix text, giving O(n*L*log n) worst-case character work. Sort workspace and the returned array add O(n) references. The original strings are immutable and the input array is not reordered. Repeated parsing inside the comparator would allocate the same text many times; decoration avoids that work.

## Native Java 17


```java
import java.util.Arrays;
import java.util.Comparator;

class Solution {
    private record Log(String original, String identifier, String content,
                       boolean digit, int sourceIndex) { }

    public String[] reorderLogFiles(String[] logs) {
        Log[] decorated = new Log[logs.length];
        for (int i = 0; i < logs.length; i++) {
            int split = logs[i].indexOf(' ');
            String content = logs[i].substring(split + 1);
            decorated[i] = new Log(logs[i], logs[i].substring(0, split), content,
                    content.charAt(0) >= '0' && content.charAt(0) <= '9', i);
        }
        Comparator<Log> order = (a, b) -> {
            if (a.digit() != b.digit()) return a.digit() ? 1 : -1;
            if (a.digit()) return Integer.compare(a.sourceIndex(), b.sourceIndex());
            int content = a.content().compareTo(b.content());
            if (content != 0) return content;
            int identifier = a.identifier().compareTo(b.identifier());
            return identifier != 0 ? identifier : Integer.compare(a.sourceIndex(), b.sourceIndex());
        };
        Arrays.sort(decorated, order);
        String[] result = new String[logs.length];
        for (int i = 0; i < logs.length; i++) result[i] = decorated[i].original();
        return result;
    }
}
```


## Hints, edges and checks

First separate type from content order. Parse at the first space rather than every space. Keep content including its internal spaces. Compare identifiers only when complete contents tie. Never sort digit logs by identifier or numeric value. A type check using the first content character is valid only because the statement promises homogeneous content type and a nonempty content part.

The native contract has 1..100 logs of length 3..100. The [native file](../judge/multiple-conditions-937/Solution.java) assumes valid logs. Tests compare 7000 seeded arrays with independent partition and repeated selection, the two fetched official examples, equal contents, exact duplicates and 100 maximum-length logs. The API example inputs and displayed examples differ, but both describe the same ordering contract. The test outputs are derived from that contract.
