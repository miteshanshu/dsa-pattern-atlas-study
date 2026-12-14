# Practice the output policy before the template

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

Both selected official tasks are Easy. That label does not remove their endpoint differences. I am not adding unrelated harder problems just to manufacture a difficulty ladder. The local extensions below make the contract work harder without inventing official problem labels.

![Diagram: Practice the output policy before the template](diagrams/search-insert-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["35: distinct sorted values"] --> B["Need element index or absent-key gap"]
 B --> C["Half-open array search permits length result"]
 C --> D["278: stable good then bad callback"]
 D --> E["At least one actual bad version exists"]
 E --> F["Inclusive upper candidate avoids n plus 1"]
 F --> G["Check probe domains and call counts"]
```

</details>

## Easy, Search Insert Position 35

[Official problem](https://leetcode.com/problems/search-insert-position/) gives a strictly ascending distinct int array and a target. Return its index if found, otherwise its sorted insertion position. The current official domain is length 1..10000, values and target from-10000 through 10000, and the required runtime is logarithmic. The Java signature is `int searchInsert(int[] nums, int target)` inside `class Solution`.

All three official examples use `[1,3,5,6]`: target 5 returns 2, target 2 returns 1 and target 7 returns 4. The answer can be the length even though that is not an element index. The official task excludes empty and duplicate arrays; the generic library supports them under an explicit before-equals rule instead of pretending they are official cases.

First hint: draw the n+1 gaps. Second: convert the question into the first value that is not smaller. Third: when the middle is smaller, all elements through it can be discarded. Otherwise the middle might itself be the answer. Fourth: stop when the undecided element interval is empty and return the meeting gap.

The [original solution](../solutions/search-insert-35-and-278.md#search-insert-position-35) explains the proof and supplies an isolated standalone class. Do not return a negative missing marker or add a linear fallback scan after binary search. A correct linear baseline is educational but does not meet this task's stated logarithmic requirement. No claim is made about online acceptance.

## Easy, First Bad Version 278

[Official problem](https://leetcode.com/problems/first-bad-version/) gives a monotone API `isBadVersion(version)` and versions 1 through n. Once bad, all later versions are bad. At least one bad version exists, and `1 <= bad <= n <= 2^31 - 1`. The Java class extends the platform's `VersionControl`; the method is `int firstBadVersion(int n)`.

The official examples are n 5 with first bad 4, and n 1 with first bad 1. The objective includes minimizing API calls. This is a threshold boundary without an allocated sorted array. The current official Easy/free classification and Java signature were verified in native question data as well as the full statement.

First hint: replace array comparison by a stable monotone boolean. Second: a bad middle may be the first bad, so keep it. Third: with a good middle, every earlier version is good. Fourth: use a known-answer upper endpoint n, avoiding n+1 at the maximum int domain. In the n 1 case the promise already determines the answer, so no API call is needed.

The [separate original solution](../solutions/search-insert-35-and-278.md#first-bad-version-278) includes the judge-shaped class and describes the locally injected parent stub used for testing. The stub is not part of a judge submission. Do not validate monotonicity by querying every version and then claim logarithmic calls.

## Local extensions, not extra source coverage

Try `[3,3,3]` with target 3 under a before-equals policy, then an after-equals policy. Explain why the results differ even though either resulting int sequence is sorted. Try empty input and a slice with from equal to to. Use a target outside int range with the long-query API. Test `[99,1,3,3,8,-99]` only within `[1,5)` and distinguish the absolute result 2 from relative rank 1.

Then implement a new owned array containing the target. Compare its result with append-and-sort in a test oracle, and verify the input remains exact. Explain why the search remains logarithmic but the full operation is linear. Check output aliasing separately from numeric equality.

For virtual versions, test every first-bad boundary for small n, then n equal to Integer.MAX_VALUE with the first, middle and final versions bad. Count calls and assert every callback argument lies in 1..n. No giant array is required. Test a callback exception and decide whether your helper should propagate it rather than invent an answer.

Before checking the code, answer: does the result prove presence? Is the end sentinel safe to read? Is a checked API still logarithmic overall? Does sorting preserve original coordinates? Which condition must remain stable across probes? These questions reveal contract mistakes that a happy-path example will not.
