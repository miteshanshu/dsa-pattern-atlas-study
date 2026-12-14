package atlas.hashing.adapters.common;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public final class Intersection349 {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[] stored = nums1.length <= nums2.length ? nums1 : nums2;
        int[] scanned = nums1.length <= nums2.length ? nums2 : nums1;
        Set<Integer> remaining = new HashSet<>();
        for (int value : stored) remaining.add(value);
        List<Integer> common = new ArrayList<>();
        for (int value : scanned) if (remaining.remove(value)) common.add(value);
        int[] result = new int[common.size()];
        for (int i = 0; i < result.length; i++) result[i] = common.get(i);
        return result;
    }
}
