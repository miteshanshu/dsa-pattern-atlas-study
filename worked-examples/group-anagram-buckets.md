# Group Anagrams bucket states

[Main lesson](../05-strings/notes/06-group-anagrams.md) | [Root](../README.md)

I track two things separately in this trace. A key describes a class. A bucket stores original occurrences in arrival order. Mixing them makes it easy to return sorted keys instead of original words or to lose duplicates.

![Diagram: group bucket trace](../05-strings/diagrams/group-bucket-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start with no buckets"] --> B["eat creates bucket 0"]
 B --> C["tea joins bucket 0"]
 C --> D["tan creates bucket 1"]
 D --> E["ate joins bucket 0"]
 E --> F["nat joins bucket 1"]
 F --> G["bat creates bucket 2"]
```

</details>

[Editable source](../05-strings/diagrams/group-bucket-trace.mmd).

## First-seen order

For eat,tea,tan,ate,nat,bat, the sorted-key sequence is aet,aet,ant,aet,ant,abt. The first key creates group 0. The second word appends to it. The third creates group 1. The fourth changes only group 0. The fifth changes only group 1. The last creates group 2.

The final result is [[eat,tea,ate],[tan,nat],[bat]]. The first-seen class order is not lexicographic key order. abt would come before aet in a key sort, but bat arrived last. No sort of map entries is performed.

## Empty strings and duplicates

For empty, a, empty, a, the empty key creates group 0 and a creates group 1. The repeated empty input appends a second empty occurrence. The repeated a appends a second a. The result contains four members across two buckets. A HashSet inside each bucket would be incorrect because it would retain only two distinct values.

For an empty array there is no first class and the result is an empty outer list. This is a library extension beyond 49's nonempty array constraint. For an array containing one empty String, the result has one group with one member. Those outputs are not interchangeable.

## Ambiguous count serialization

Consider a followed by 11 b letters, and 11 a letters followed by b. Their first two count coordinates are 1,11 and 11,1. Raw concatenation creates 111 in both cases. Their remaining 24 zero coordinates also agree, so appending those zeros cannot restore the lost boundary. They are not anagrams.

A private content-equality vector distinguishes the coordinates directly. A textual vector with separators would distinguish 1#11#0... from 11#1#0.... A single numeric sum also fails because it can match unrelated combinations. The reusable key needs the full multiset, not a compact value that merely looks distinctive.

## Equal hash, different key

The raw-unit method accepts Aa and BB. Java's String hash gives them the same numeric value, but the actual key Strings are different. The map compares equality after locating candidates. The result is [[Aa],[BB]], not one bucket. This example tests collision handling without needing an adversarial large input.

## Unit and decoded-value disagreement

Let one input contain the unit sequence high-surrogate D83D then low-surrogate DE00, and another contain DE00 then D83D. They have the same two raw char values, so unit sorting puts both into one class. The first decodes to 128512. The second decodes to 56832 then 55357. Sorted decoded-value keys therefore differ.

This is intentional, not a bug fixed by adding more counts. The contracts ask different equality questions. Tests include both behaviors and seeded surrogate-sensitive inputs. No method claims to repair invalid Unicode or compare what users visually perceive as one character.

## Independent test reasoning

The [tests](../05-strings/src/test/java/atlas/strings/AnagramGroupsTest.java) build a reference partition by representative matching. It marks unused equal positions instead of sorting or using frequency vectors. Exhaustive lists from a seven-word pool retain every occurrence and check exact stable order. Seeded larger lowercase inputs add shuffled anagrams. Separate arbitrary-unit inputs check unit and decoded contracts against the corresponding reference sequences.

The suite also changes returned lists to confirm ownership, rejects null references and invalid fixed alphabets, tests long repeated counts and checks 10000 identical inputs. A passing result does not claim online acceptance. It gives local evidence for the library contracts and the independently compiled judge solution in [practice 49](../problem-sets/group-anagrams.md).
