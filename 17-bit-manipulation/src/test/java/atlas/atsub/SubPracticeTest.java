package atlas.atsub;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SubPracticeTest {

    @Test
    void official473Examples() {
        assertTrue(Q473.makesquare(new int[] {1, 1, 2, 2, 2}));
        assertFalse(Q473.makesquare(new int[] {3, 3, 3, 3, 4}));
    }

    @Test
    void official473Edges() {
        assertTrue(Q473.makesquare(new int[] {1, 1, 1, 1}));
        assertFalse(Q473.makesquare(new int[] {1, 1, 1}));
        assertTrue(Q473.makesquare(new int[] {5, 5, 5, 5, 4, 4, 4, 4, 3, 3, 3, 3}));
        assertThrows(IllegalArgumentException.class, () -> Q473.makesquare(null));
        assertThrows(IllegalArgumentException.class, () -> Q473.makesquare(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> Q473.makesquare(new int[] {0, 1, 1, 1}));
    }

    @Test
    void official1125Examples() {
        assertEquals(List.of(0, 2), sorted(Q1125.smallestSufficientTeam(
                new String[] {"java", "nodejs", "reactjs"},
                List.of(List.of("java"), List.of("nodejs"), List.of("nodejs", "reactjs")))));
        assertEquals(List.of(1, 2), sorted(Q1125.smallestSufficientTeam(
                new String[] {"algorithms", "math", "java", "reactjs", "csharp", "aws"},
                List.of(List.of("algorithms", "math", "java"), List.of("algorithms", "math", "reactjs"),
                        List.of("java", "csharp", "aws"), List.of("reactjs", "csharp"),
                        List.of("csharp", "math"), List.of("aws", "java")))));
    }

    @Test
    void official1125Edges() {
        assertEquals(List.of(0), sorted(Q1125.smallestSufficientTeam(
                new String[] {"a"}, List.of(List.of("a")))));
        assertThrows(IllegalArgumentException.class, () -> Q1125.smallestSufficientTeam(
                new String[] {"a"}, List.of(List.of("b"))));
        assertThrows(IllegalArgumentException.class, () -> Q1125.smallestSufficientTeam(null, List.of(List.of("a"))));
        assertThrows(IllegalArgumentException.class, () -> Q1125.smallestSufficientTeam(new String[] {"a"}, null));
    }

    @Test
    void q473AgreesWithAssigningEveryStickOnFiveHundredRandomArrays() {
        Random random = new Random(473);
        for (int i = 0; i < 500; i++) {
            int count = random.nextInt(7) + 1;
            int[] sticks = new int[count];
            for (int j = 0; j < count; j++) {
                sticks[j] = random.nextInt(6) + 1;
            }
            assertEquals(bruteSquare(sticks), Q473.makesquare(sticks.clone()), Arrays.toString(sticks));
        }
    }

    @Test
    void q1125AgreesWithEveryTeamOnFiveHundredRandomCases() {
        Random random = new Random(1125);
        for (int i = 0; i < 500; i++) {
            int skillCount = random.nextInt(3) + 1;
            String[] skills = new String[skillCount];
            for (int s = 0; s < skillCount; s++) {
                skills[s] = "s" + s;
            }
            int peopleCount = random.nextInt(5) + 1;
            List<List<String>> people = new ArrayList<>();
            for (int p = 0; p < peopleCount; p++) {
                List<String> held = new ArrayList<>();
                for (String skill : skills) {
                    if (random.nextBoolean()) {
                        held.add(skill);
                    }
                }
                people.add(held);
            }
            int expected = bruteTeam(skills, people);
            if (expected < 0) {
                assertThrows(IllegalArgumentException.class, () -> Q1125.smallestSufficientTeam(skills, people));
            } else {
                int[] team = Q1125.smallestSufficientTeam(skills, people);
                assertEquals(expected, team.length, "case " + i);
                boolean[] covered = new boolean[skills.length];
                for (int person : team) {
                    for (String skill : people.get(person)) {
                        covered[Arrays.asList(skills).indexOf(skill)] = true;
                    }
                }
                for (boolean ok : covered) {
                    assertTrue(ok, "case " + i);
                }
            }
        }
    }

    @Test
    void aMissingArrayIsRefusedByBothProblems() {
        assertThrows(IllegalArgumentException.class, () -> Q473.makesquare(null));
        assertThrows(IllegalArgumentException.class, () -> Q1125.smallestSufficientTeam(null, null));
    }

    private static List<Integer> sorted(int[] values) {
        int[] copy = values.clone();
        Arrays.sort(copy);
        List<Integer> list = new ArrayList<>();
        for (int value : copy) {
            list.add(value);
        }
        return list;
    }

    private static boolean bruteSquare(int[] sticks) {
        int total = 0;
        for (int stick : sticks) {
            total += stick;
        }
        if (total % 4 != 0) {
            return false;
        }
        int side = total / 4;
        return assign(sticks, 0, new int[4], side);
    }

    private static boolean assign(int[] sticks, int index, int[] sides, int side) {
        if (index == sticks.length) {
            return sides[0] == side && sides[1] == side && sides[2] == side && sides[3] == side;
        }
        for (int s = 0; s < 4; s++) {
            if (sides[s] + sticks[index] <= side) {
                sides[s] += sticks[index];
                if (assign(sticks, index + 1, sides, side)) {
                    sides[s] -= sticks[index];
                    return true;
                }
                sides[s] -= sticks[index];
            }
        }
        return false;
    }

    private static int bruteTeam(String[] skills, List<List<String>> people) {
        int best = -1;
        for (int mask = 0; mask < (1 << people.size()); mask++) {
            boolean[] covered = new boolean[skills.length];
            int count = 0;
            for (int p = 0; p < people.size(); p++) {
                if ((mask & (1 << p)) == 0) {
                    continue;
                }
                count++;
                for (String skill : people.get(p)) {
                    for (int s = 0; s < skills.length; s++) {
                        if (skills[s].equals(skill)) {
                            covered[s] = true;
                        }
                    }
                }
            }
            boolean all = true;
            for (boolean ok : covered) {
                all = all && ok;
            }
            if (all && (best == -1 || count < best)) {
                best = count;
            }
        }
        return best;
    }
}
