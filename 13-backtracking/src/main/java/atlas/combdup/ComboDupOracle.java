package atlas.combdup;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/** Independent answers for the checks: index subsets for the combinations, counts for the intersection, every assignment for the two load problems. */
public final class ComboDupOracle {
    private ComboDupOracle() { }

    /** Every distinct combination that sums to the target, by a mask over the indices, with each answer sorted and the answers sorted. */
    public static List<List<Integer>> byMask(int[] candidates, int target) {
        TreeSet<String> texts = new TreeSet<>();
        int n = candidates.length;
        for (int mask = 0; mask < (1 << n); mask++) {
            int sum = 0;
            List<Integer> chosen = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += candidates[i];
                    chosen.add(candidates[i]);
                }
            }
            if (sum == target) {
                chosen.sort(Integer::compareTo);
                texts.add(chosen.toString());
            }
        }
        List<List<Integer>> out = new ArrayList<>();
        for (String text : texts) {
            out.add(parse(text));
        }
        return out;
    }

    /** The intersection of the two arrays, with the count of each value respected, sorted ascending. */
    public static int[] intersectByCount(int[] first, int[] second) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : second) {
            counts.merge(value, 1, Integer::sum);
        }
        List<Integer> out = new ArrayList<>();
        for (int value : first) {
            int left = counts.getOrDefault(value, 0);
            if (left > 0) {
                out.add(value);
                counts.put(value, left - 1);
            }
        }
        int[] result = new int[out.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = out.get(i);
        }
        Arrays.sort(result);
        return result;
    }

    /** The smallest possible largest bag total, by trying every assignment of the bags to the children. */
    public static int cookiesBrute(int[] cookies, int k) {
        int[] loads = new int[k];
        return cookiesWalk(cookies, 0, loads);
    }

    /** The smallest possible largest worker total, by trying every assignment of the jobs to the workers. */
    public static int jobsBrute(int[] jobs, int k) {
        int[] loads = new int[k];
        return jobsWalk(jobs, 0, loads);
    }

    private static int cookiesWalk(int[] cookies, int index, int[] loads) {
        if (index == cookies.length) {
            int worst = 0;
            for (int load : loads) {
                worst = Math.max(worst, load);
            }
            return worst;
        }
        int best = Integer.MAX_VALUE;
        for (int bag = 0; bag < loads.length; bag++) {
            loads[bag] += cookies[index];
            best = Math.min(best, cookiesWalk(cookies, index + 1, loads));
            loads[bag] -= cookies[index];
        }
        return best;
    }

    private static int jobsWalk(int[] jobs, int index, int[] loads) {
        if (index == jobs.length) {
            int worst = 0;
            for (int load : loads) {
                worst = Math.max(worst, load);
            }
            return worst;
        }
        int best = Integer.MAX_VALUE;
        for (int worker = 0; worker < loads.length; worker++) {
            loads[worker] += jobs[index];
            best = Math.min(best, jobsWalk(jobs, index + 1, loads));
            loads[worker] -= jobs[index];
        }
        return best;
    }

    private static List<Integer> parse(String text) {
        List<Integer> out = new ArrayList<>();
        String body = text.substring(1, text.length() - 1).trim();
        if (body.isEmpty()) {
            return out;
        }
        for (String part : body.split(", ")) {
            out.add(Integer.parseInt(part));
        }
        return out;
    }
}
