[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 929. Unique Email Addresses

Easy. Every address has a local name and a domain separated by one at sign. Dots in the local name are ignored, and everything from the first plus in the local name is ignored. The question is how many different addresses actually receive mail.

## The solution

One pass over the list. For each address, find the at sign, cut the local name at its first plus, remove the dots from the local name, and put it back with the domain unchanged. A set of the results answers the count, because two addresses that normalise to the same string are one mailbox.

The dots and the plus apply to the local name only, so the domain is copied exactly. That is the rule that makes the published example give two rather than three: test.email+alex@leetcode.com and test.e.mail+bob.cathy@leetcode.com both normalise to testemail@leetcode.com.

## What it costs

One pass over the characters of every address, so the work is linear in the total length and the memory is the set of distinct results. The published limits are one hundred addresses of one hundred characters each.

## How it relates to the row

This is the row's split and rule without the recursion. The row cuts a text into four pieces and validates each piece; this cuts one address into two parts and validates the local part by normalising it. The honest reading is that the pattern's shape is here and its search is not.

![Diagram: Unique email addresses](../diagrams/ip-solution-929.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One address"] --> B["Split at the at sign"]
 B --> C["Cut the local part at the first plus"]
 C --> D["Remove its dots"]
 D --> E["Put it back with the domain"]
```

</details>

## The accepted source

```java
import java.util.HashSet;
import java.util.Set;

class Solution {
    public int numUniqueEmails(String[] emails) {
        Set<String> seen = new HashSet<>();
        for (String email : emails) {
            int at = email.indexOf('@');
            String local = email.substring(0, at);
            String domain = email.substring(at + 1);
            int plus = local.indexOf('+');
            if (plus >= 0) {
                local = local.substring(0, plus);
            }
            seen.add(local.replace(".", "") + "@" + domain);
        }
        return seen.size();
    }
}
```
