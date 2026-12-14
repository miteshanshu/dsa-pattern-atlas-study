# Separate solutions for a sorted gap and a version boundary

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

These implementations are original and compiled independently under Java 17. Their full current official statements, free/Easy classifications, constraints and Java signatures were verified. Tests are local evidence, not a claim of online judge acceptance. The general library has broader contracts than the judge classes.

![Diagram: Separate solutions for a sorted gap and a version boundary](diagrams/search-insert-35-and-278.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["35 standalone trusts official array domain"] --> B["Compare value with target"]
 B --> C["Return meeting gap, without insertion"]
 C --> D["278 standalone extends VersionControl"]
 D --> E["Query only a valid middle version"]
 E --> F["Keep bad candidate, discard good prefix"]
 F --> G["Independent harness supplies callback stub"]
```

</details>

## Search Insert Position 35

[Official problem](https://leetcode.com/problems/search-insert-position/) promises nonempty distinct ascending input of length at most 10000, with values and target bounded by 10000 in magnitude. The required method is `searchInsert(int[] nums, int target)`. The standalone class trusts that judge domain instead of scanning to validate it.

Search for the first index whose value is at least the target. If it is equal, the gap is also the matching element index. If it is larger, the missing target belongs immediately before it. If none exists, return length. The invariant proves smaller elements on the left and not-smaller elements on the right. A probe is always inside the half-open undecided element range; the returned endpoint need not be an element.

```java
class Solution {
    public int searchInsert(int[] nums, int target) {
        int low = 0, high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] < target) low = middle + 1;
            else high = middle;
        }
        return low;
    }
}
```

For `[1,3,5,6]`, target 5 returns 2, target 2 returns 1 and target 7 returns 4. The missing target 2 causes probes 2, 1, 0 and ends at gap 1. The last probe is not the answer. The method uses logarithmic comparisons and constant extra storage. It does not insert or copy anything.

A scan baseline would move until the first not-smaller value and is correct, but linear worst-case time violates the requested bound. An inclusive exact-match loop with an equality return is valid for the distinct official domain. This half-open version instead keeps the before-equals policy clear when explaining the generic extension.

## First Bad Version 278

[Official problem](https://leetcode.com/problems/first-bad-version/) promises at least one bad version in 1..n, with n no larger than Integer.MAX_VALUE. The Java API is inherited from `VersionControl`. The source below therefore extends that type rather than declaring a guessed static callback or supplying its own production stub.

The candidate answer interval is inclusive. Initially n is an allowed candidate because some bad version exists and the predicate is monotone. A bad middle keeps the left half including itself. A good middle discards itself and all earlier versions. Every probe is within 1..n, and the interval shrinks. When both ends meet, that candidate is the first bad.

```java
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low = 1, high = n;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (isBadVersion(middle)) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
```

For n 5 and first bad 4, middle 3 is good, giving low 4/high 5. Middle 4 is bad, giving low 4/high 4. Return 4 after two calls. For n 1 the loop performs zero calls and returns 1 because the statement already promises a bad version. At maximum n, the difference-based midpoint avoids overflow and the loop never constructs n+1. At most 31 calls are needed over the official maximum domain.

The local isolated harness supplies a separate `VersionControl` class containing a known transition, a call counter and domain assertions. That file is not included in the judge directory. Tests cover every boundary for small n and selected maximum-domain transitions without allocating n elements. The helper does not certify that an arbitrary live service is monotone or that a bad version exists. Those are required semantic inputs.

If a callback costs C, the search uses logarithmic calls and O(C log n) total callback time, plus constant local state. The callback's own storage is outside that local-space claim. An exception propagates; the helper does not invent a successful boundary after a service error.

## Keep the broader library separate

`SearchInsertPosition` accepts empty selected ranges, duplicate int values and long queries. It returns absolute gaps and provides tracing, checked validation, a recursive form, a scan baseline and an owned copy insertion helper. Official 35 does not promise those broader inputs, so its checked wrapper rejects empty, duplicate, unsorted and out-of-domain arrays. That wrapper has linear validation time.

The version wrapper checks a positive n and a nonnull predicate, but trusts monotonicity, stability and existence. It does not spend linear calls verifying them. These two kinds of checking are deliberately different. A function can check simple structural bounds without claiming to validate every semantic premise.

For revision, compare a returned gap equal to length with a returned version equal to n. The first is a past-end array sentinel, while the second is an actual valid version. Their similar loop syntax must not erase that distinction. See the [full trace](../worked-examples/search-insert-gap-trace.md) and [cost/contract comparison](../comparisons/search-insert-gap-versus-mutation.md).
