package atlas.lrucache;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;

class LruPracticeTest {
    @Test
    void authenticationManagerFirstOfficialExample() {
        Q1797 manager = new Q1797(5);
        manager.renew("aaa", 1);
        manager.generate("aaa", 2);
        assertEquals(1, manager.countUnexpiredTokens(6));
        manager.generate("bbb", 7);
        manager.renew("aaa", 8);
        manager.renew("bbb", 10);
        assertEquals(0, manager.countUnexpiredTokens(15));
    }

    @Test
    void aTokenExpiresBeforeAnActionAtTheSameTime() {
        Q1797 manager = new Q1797(3);
        manager.generate("aaa", 1);
        assertEquals(1, manager.countUnexpiredTokens(3));
        assertEquals(0, manager.countUnexpiredTokens(4));
        manager.renew("aaa", 4);
        assertEquals(0, manager.countUnexpiredTokens(4));
    }

    @Test
    void renewingAnExpiredTokenIsIgnoredAndRenewingALiveOneExtendsIt() {
        Q1797 manager = new Q1797(10);
        manager.generate("aaa", 0);
        manager.renew("aaa", 5);
        assertEquals(1, manager.countUnexpiredTokens(14));
        assertEquals(0, manager.countUnexpiredTokens(16));
        manager.renew("aaa", 16);
        assertEquals(0, manager.countUnexpiredTokens(17));
    }

    @Test
    void authenticationManagerAgreesWithAReferenceOnRandomCalls() {
        Random random = new Random(1427);
        for (int round = 0; round < 100; round++) {
            int ttl = 1 + random.nextInt(6);
            Q1797 manager = new Q1797(ttl);
            Map<String, Integer> model = new HashMap<>();
            int clock = 0;
            for (int step = 0; step < 40; step++) {
                clock += random.nextInt(3);
                String token = "t" + random.nextInt(4);
                int action = random.nextInt(3);
                purge(model, clock);
                if (action == 0) {
                    manager.generate(token, clock);
                    model.put(token, clock + ttl);
                } else if (action == 1) {
                    manager.renew(token, clock);
                    if (model.containsKey(token)) {
                        model.put(token, clock + ttl);
                    }
                } else {
                    assertEquals(model.size(), manager.countUnexpiredTokens(clock), "round " + round + " step " + step);
                }
            }
        }
    }

    private static void purge(Map<String, Integer> model, int clock) {
        model.entrySet().removeIf(entry -> entry.getValue() <= clock);
    }

    @Test
    void foodRatingsFirstOfficialExample() {
        Q2353 ratings = new Q2353(
                new String[] {"kimchi", "miso", "sushi", "moussaka", "ramen", "bulgogi"},
                new String[] {"korean", "japanese", "japanese", "greek", "japanese", "korean"},
                new int[] {9, 12, 8, 15, 14, 7});
        assertEquals("kimchi", ratings.highestRated("korean"));
        assertEquals("ramen", ratings.highestRated("japanese"));
        ratings.changeRating("sushi", 16);
        assertEquals("sushi", ratings.highestRated("japanese"));
        ratings.changeRating("ramen", 16);
        assertEquals("ramen", ratings.highestRated("japanese"));
    }

    @Test
    void aTieGoesToTheLexicographicallySmallerName() {
        Q2353 ratings = new Q2353(
                new String[] {"bb", "aa", "cc"},
                new String[] {"x", "x", "x"},
                new int[] {5, 5, 4});
        assertEquals("aa", ratings.highestRated("x"));
        ratings.changeRating("cc", 5);
        assertEquals("aa", ratings.highestRated("x"));
        ratings.changeRating("cc", 6);
        assertEquals("cc", ratings.highestRated("x"));
    }

    @Test
    void foodRatingsAgreesWithAReferenceOnRandomChanges() {
        Random random = new Random(4271);
        for (int round = 0; round < 60; round++) {
            int n = 1 + random.nextInt(6);
            String[] foods = new String[n];
            String[] cuisines = new String[n];
            int[] ratings = new int[n];
            for (int i = 0; i < n; i++) {
                foods[i] = "f" + i;
                cuisines[i] = "c" + random.nextInt(3);
                ratings[i] = random.nextInt(10);
            }
            Q2353 system = new Q2353(foods, cuisines, ratings);
            Map<String, Integer> current = new HashMap<>();
            for (int i = 0; i < n; i++) {
                current.put(foods[i], ratings[i]);
            }
            for (int step = 0; step < 20; step++) {
                String cuisine = "c" + random.nextInt(3);
                boolean hasDish = false;
                for (int i = 0; i < n; i++) {
                    hasDish = hasDish || cuisines[i].equals(cuisine);
                }
                if (!hasDish) {
                    continue;
                }
                if (random.nextBoolean()) {
                    String food = foods[random.nextInt(n)];
                    int fresh = random.nextInt(10);
                    system.changeRating(food, fresh);
                    current.put(food, fresh);
                } else {
                    String expected = best(foods, cuisines, current, cuisine);
                    assertEquals(expected, system.highestRated(cuisine), "round " + round + " step " + step);
                }
            }
            assertTrue(n > 0);
        }
    }

    private static String best(String[] foods, String[] cuisines, Map<String, Integer> current, String cuisine) {
        String winner = null;
        for (int i = 0; i < foods.length; i++) {
            if (!cuisines[i].equals(cuisine)) {
                continue;
            }
            int rating = current.get(foods[i]);
            if (winner == null) {
                winner = foods[i];
                continue;
            }
            int bestRating = current.get(winner);
            if (rating > bestRating || (rating == bestRating && foods[i].compareTo(winner) < 0)) {
                winner = foods[i];
            }
        }
        return winner;
    }
}
