package atlas.hashing.nativeadapters;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class MappingTime981 {
    private record Version(int timestamp, String value) { }
    private final Map<String, List<Version>> histories = new HashMap<>();
    private int lastTimestamp;

    public MappingTime981() { }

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
