package atlas.hashing.adapters.common;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public final class NamingCompany2306 {
    public long distinctNames(String[] ideas) {
        List<Set<String>> suffixes = new ArrayList<>();
        for (int i = 0; i < 26; i++) suffixes.add(new HashSet<>());
        for (String idea : ideas) suffixes.get(idea.charAt(0) - 'a').add(idea.substring(1));
        long result = 0;
        for (int a = 0; a < 26; a++) {
            for (int b = a + 1; b < 26; b++) {
                Set<String> left = suffixes.get(a), right = suffixes.get(b);
                Set<String> small = left.size() <= right.size() ? left : right;
                Set<String> large = left.size() <= right.size() ? right : left;
                int common = 0;
                for (String suffix : small) if (large.contains(suffix)) common++;
                result += 2L * (left.size() - common) * (right.size() - common);
            }
        }
        return result;
    }
}
