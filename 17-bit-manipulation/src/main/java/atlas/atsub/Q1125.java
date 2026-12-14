package atlas.atsub;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 1125. Smallest Sufficient Team. */
public final class Q1125 {

    private Q1125() {
    }

    public static int[] smallestSufficientTeam(String[] reqSkills, List<List<String>> people) {
        if (reqSkills == null || people == null) {
            throw new IllegalArgumentException("missing skills or people");
        }
        if (reqSkills.length == 0 || people.isEmpty()) {
            throw new IllegalArgumentException("empty skills or people");
        }
        Map<String, Integer> index = new HashMap<>();
        for (int i = 0; i < reqSkills.length; i++) {
            if (reqSkills[i] == null || reqSkills[i].isEmpty()) {
                throw new IllegalArgumentException("empty skill at " + i);
            }
            index.put(reqSkills[i], i);
        }
        int[] masks = new int[people.size()];
        for (int p = 0; p < people.size(); p++) {
            List<String> skills = people.get(p);
            if (skills == null) {
                throw new IllegalArgumentException("missing skills for person " + p);
            }
            int mask = 0;
            for (String skill : skills) {
                Integer bit = index.get(skill);
                if (bit == null) {
                    throw new IllegalArgumentException("skill not required: " + skill);
                }
                mask |= 1 << bit;
            }
            masks[p] = mask;
        }
        int full = (1 << reqSkills.length) - 1;
        int[] best = new int[full + 1];
        Arrays.fill(best, Integer.MAX_VALUE);
        int[] prev = new int[full + 1];
        int[] person = new int[full + 1];
        Arrays.fill(prev, -1);
        Arrays.fill(person, -1);
        best[0] = 0;
        for (int mask = 0; mask <= full; mask++) {
            if (best[mask] == Integer.MAX_VALUE) {
                continue;
            }
            for (int p = 0; p < masks.length; p++) {
                int next = mask | masks[p];
                if (next != mask && best[mask] + 1 < best[next]) {
                    best[next] = best[mask] + 1;
                    prev[next] = mask;
                    person[next] = p;
                }
            }
        }
        if (best[full] == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("no team covers every skill");
        }
        List<Integer> team = new ArrayList<>();
        int mask = full;
        while (mask != 0) {
            int chosen = person[mask];
            if (chosen < 0) {
                throw new IllegalStateException("team could not be rebuilt");
            }
            team.add(chosen);
            mask = prev[mask];
        }
        int[] answer = new int[team.size()];
        for (int i = 0; i < answer.length; i++) {
            answer[i] = team.get(answer.length - 1 - i);
        }
        return answer;
    }
}
