# Frequency Counting practice

All three problems use counts, but those counts mean different things. State the invariant before choosing storage. No online submission or acceptance is claimed. These practice solutions do not complete later dedicated source rows.

[Hashing](../README.md) | [Main note](../notes/03-frequency-counting.md)

![Diagram: frequency-practice-boundaries](../diagrams/frequency-practice-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent practice contracts"]
 space
 B["242: letter balances<br/>All differences must be zero"]
 space
 C["347: count then select<br/>Rank keys by frequency buckets"]
 space
 D["76: signed deficits<br/>Shrink only while covered"]
```

</details>

## Easy 242. Valid Anagram

[Official problem](https://leetcode.com/problems/valid-anagram/) | [Original solution](../solutions/count-anagram-242.md)

Required concepts are lowercase indexing and multiset equality. Order does not matter, but every copy does. First hint: equal key sets are insufficient. Second hint: count one string positively and the other negatively. Third hint: require all 26 balances to be zero. The Unicode follow-up changes the unit and representation.

## Medium 347. Top K Frequent Elements

[Official problem](https://leetcode.com/problems/top-k-frequent-elements/) | [Original solution](../solutions/count-top-k-347.md)

Required concepts are key counts and ranking by frequency. First hint: counting and selection are separate jobs. Second hint: each positive frequency lies from one through n. Third hint: put keys into count-indexed buckets and scan those buckets from high to low until k keys are emitted. The official answer set is unique and its output order is free.

## Hard 76. Minimum Window Substring

[Official problem](https://leetcode.com/problems/minimum-window-substring/) | [Original solution](../solutions/count-window-76.md)

Required concepts are repeated demand, signed deficits and a shrinking window. First hint: one A cannot cover a target with two A copies. Second hint: track missing occurrences, not only missing character types. Third hint: expand right, then shrink left only while all demand is covered. On removal, update the deficit before deciding whether coverage was lost.

## Check the contracts independently

JUnit compares 242 with sorted copies over 50000 generated pairs, 347 with independent repeated recounts over 30000 arrays and 76 with every substring and fresh multiset subtraction over 40000 small cases. Extra tied windows use the earliest-shortest extension; official 76 promises a unique answer. Long-input and endpoint tests are separate.

Native classes compile in isolation. Their package adapters change only package and class identity. Additional standalone checks cover 50000 anagram pairs, 30000 top-k arrays and 20000 windows. Run `mvn -pl 08-hashing -am clean verify`. Judge input constraints differ from the reusable library's validated weighted-count contract.
