package atlas.hashing.adapters.common;

import java.util.HashSet;
import java.util.Set;
public final class PrefixCommon2657 {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        Set<Integer> seenA = new HashSet<>(), seenB = new HashSet<>();
        int[] result = new int[A.length];
        int common = 0;
        for (int i = 0; i < A.length; i++) {
            seenA.add(A[i]);
            if (seenB.contains(A[i])) common++;
            seenB.add(B[i]);
            if (seenA.contains(B[i])) common++;
            result[i] = common;
        }
        return result;
    }
}
