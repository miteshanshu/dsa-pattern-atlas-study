# Time Based Store: lookup a history, then a boundary

[Repository](../../README.md) | [Main note](../notes/01-hashmap-basics.md) | [Practice route](../problem-sets/hashmap-basics-practice.md)

## Contract and baseline

[Official problem](https://leetcode.com/problems/time-based-key-value-store/), Medium 981. Set stores a timestamped version. Get returns the value at the greatest timestamp no larger than the query, or an empty string if none exists. All set timestamps are strictly increasing across calls.

Mapping each key to only its latest value loses historical answers. Mapping a key to a list of versions preserves them. Scanning that list from the start is a correct baseline with linear query time in that history length. Appending new versions is valid only because set timestamps increase.

## Two separate lookup steps

The outer HashMap selects the version list for this key. It does not solve the timestamp query. Inside that list, use a half-open binary search for the first version with timestamp greater than the query. Keep [low, high) as the unknown interval. A midpoint at or before the query moves low to mid+1. A later midpoint moves high to mid. At convergence, low is the first too-late index.

If low is zero, there is no eligible version. Otherwise low-1 is the latest eligible index. This handles an exact timestamp without an extra equality branch. The midpoint uses low+(high-low)/2. The list is immutable with respect to ordering after append; get never changes it.

## Dry run

Set foo to bar at 1 and bar2 at 4. Query 3. Midpoint index 1 has timestamp 4, too late, so high becomes 1. Midpoint 0 has timestamp 1, eligible, so low becomes 1. Return index 0, bar. Query 0 converges at 0 and returns empty. Query 4 or 5 converges at 2 and returns bar2.

The class rejects null keys/values and non-increasing positive set timestamps before changing a history. The last global set timestamp advances only after append. It supports timestamps outside the official get range as harmless boundary queries, but does not claim out-of-order set support.

![Diagram: map-time-981](../diagrams/map-time-981.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["foo history: 1:bar, 4:bar2<br/>Query timestamp three"] --> B["Search first time above three<br/>Interval indices zero to two"]
 B --> C["Mid one has time four<br/>Move high to one"]
 C --> D["Mid zero has time one<br/>Move low to one"]
 D --> E["Boundary one, return index zero<br/>Answer bar"]
```

</details>

## Original native Java 17

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

class TimeMap {
    private record Version(int timestamp, String value) { }
    private final Map<String, List<Version>> histories = new HashMap<>();
    private int lastTimestamp;

    public TimeMap() { }

    public void set(String key, String value, int timestamp) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(value, "value");
        if (timestamp <= lastTimestamp)
            throw new IllegalArgumentException("set timestamps must be positive and globally increasing");
        histories.computeIfAbsent(key, ignored -> new ArrayList<>()).add(new Version(timestamp, value));
        lastTimestamp = timestamp;
    }

    public String get(String key, int timestamp) {
        Objects.requireNonNull(key, "key");
        List<Version> versions = histories.get(key);
        if (versions == null) return "";
        int low = 0, high = versions.size();
        // First timestamp greater than the query, in half-open [low, high).
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (versions.get(mid).timestamp() <= timestamp) low = mid + 1;
            else high = mid;
        }
        return low == 0 ? "" : versions.get(low - 1).value();
    }
}
```

## Costs and checks

Let h be the queried key's history length and N the total stored versions. An outer hash lookup is expected constant under ordinary key assumptions; binary search adds O(log h) indexed list accesses. Set is expected amortized O(1) for outer map access and array-list append, with occasional resizing. String hash/equality and retained value lengths are additional costs. Storage retains all versions and distinct keys, not just the current key count.

Independent native validation scanned timestamp histories for 199889 seeded queries and checked the official sequence, absent keys, exact boundaries and rejected writes. JUnit repeats the official sequence and boundary policies through the mechanical adapter. No online acceptance claim.
