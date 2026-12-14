package atlas.greedy;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class AssignCookiesTest {

    @Test
    void theLessonFeedsOne() {
        AssignCookies.Run run = AssignCookies.assign(new int[] {1, 2, 3}, new int[] {1, 1});
        assertEquals(1, run.content());
        assertEquals(1, run.spent());
        assertEquals(2, run.steps());
        assertEquals(1, AssignCookies.bySearch(new int[] {1, 2, 3}, new int[] {1, 1}));
        assertEquals(1, AssignCookies.brute(new int[] {1, 2, 3}, new int[] {1, 1}));
    }

    @Test
    void enoughCookiesFeedEveryone() {
        AssignCookies.Run run = AssignCookies.assign(new int[] {1, 2}, new int[] {1, 2, 3});
        assertEquals(2, run.content());
        assertEquals(2, run.steps());
        assertEquals(2, AssignCookies.bySearch(new int[] {1, 2}, new int[] {1, 2, 3}));
        assertEquals(2, AssignCookies.brute(new int[] {1, 2}, new int[] {1, 2, 3}));
    }

    @Test
    void oneBigCookieFeedsOne() {
        AssignCookies.Run run = AssignCookies.assign(new int[] {1, 2, 3}, new int[] {3});
        assertEquals(1, run.content());
        assertEquals(1, run.steps());
        assertEquals(1, AssignCookies.bySearch(new int[] {1, 2, 3}, new int[] {3}));
    }

    @Test
    void aGapFeedsTwo() {
        AssignCookies.Run run = AssignCookies.assign(new int[] {10, 9, 8, 7}, new int[] {5, 6, 7, 8});
        assertEquals(2, run.content());
        assertEquals(4, run.steps());
        assertEquals(2, AssignCookies.bySearch(new int[] {10, 9, 8, 7}, new int[] {5, 6, 7, 8}));
        assertEquals(2, AssignCookies.brute(new int[] {10, 9, 8, 7}, new int[] {5, 6, 7, 8}));
    }

    @Test
    void equalRowsFeedEveryone() {
        AssignCookies.Run run = AssignCookies.assign(new int[] {1, 1, 1}, new int[] {1, 1, 1});
        assertEquals(3, run.content());
        assertEquals(3, AssignCookies.bySearch(new int[] {1, 1, 1}, new int[] {1, 1, 1}));
        assertEquals(3, AssignCookies.brute(new int[] {1, 1, 1}, new int[] {1, 1, 1}));
    }

    @Test
    void noCookiesFeedNobody() {
        AssignCookies.Run run = AssignCookies.assign(new int[] {1, 2}, new int[] {});
        assertEquals(0, run.content());
        assertEquals(0, run.steps());
        assertEquals(0, AssignCookies.bySearch(new int[] {1, 2}, new int[] {}));
        assertEquals(0, AssignCookies.brute(new int[] {1, 2}, new int[] {}));
    }

    @Test
    void noChildrenNeedNothing() {
        AssignCookies.Run run = AssignCookies.assign(new int[] {}, new int[] {1, 2});
        assertEquals(0, run.content());
        assertEquals(0, AssignCookies.bySearch(new int[] {}, new int[] {1, 2}));
        assertEquals(0, AssignCookies.brute(new int[] {}, new int[] {1, 2}));
    }

    @Test
    void smallCookiesFeedNobody() {
        AssignCookies.Run run = AssignCookies.assign(new int[] {5, 6}, new int[] {1, 2});
        assertEquals(0, run.content());
        assertEquals(2, run.steps());
        assertEquals(0, AssignCookies.bySearch(new int[] {5, 6}, new int[] {1, 2}));
    }

    @Test
    void theWalkAgreesWithTheSearch() {
        Random random = new Random(2111);
        for (int trial = 0; trial < 300; trial++) {
            int[] greed = new int[random.nextInt(12)];
            int[] jar = new int[random.nextInt(12)];
            for (int i = 0; i < greed.length; i++) {
                greed[i] = random.nextInt(10) + 1;
            }
            for (int i = 0; i < jar.length; i++) {
                jar[i] = random.nextInt(10) + 1;
            }
            assertEquals(AssignCookies.bySearch(greed, jar), AssignCookies.assign(greed, jar).content(),
                    "rows " + greed.length + " and " + jar.length);
        }
    }

    @Test
    void theSearchAgreesWithTheBrute() {
        Random random = new Random(2112);
        for (int trial = 0; trial < 200; trial++) {
            int[] greed = new int[random.nextInt(6)];
            int[] jar = new int[random.nextInt(6)];
            for (int i = 0; i < greed.length; i++) {
                greed[i] = random.nextInt(6) + 1;
            }
            for (int i = 0; i < jar.length; i++) {
                jar[i] = random.nextInt(6) + 1;
            }
            assertEquals(AssignCookies.brute(greed, jar), AssignCookies.assign(greed, jar).content());
        }
    }

    @Test
    void theRowsAreNotModified() {
        int[] greed = {3, 1, 2};
        int[] jar = {2, 1};
        int[] greedCopy = greed.clone();
        int[] jarCopy = jar.clone();
        AssignCookies.assign(greed, jar);
        AssignCookies.bySearch(greed, jar);
        assertArrayEquals(greedCopy, greed);
        assertArrayEquals(jarCopy, jar);
    }

    @Test
    void aHundredChildrenAgreeWithTheSearch() {
        Random random = new Random(2111);
        int[] greed = new int[100];
        int[] jar = new int[100];
        for (int i = 0; i < 100; i++) {
            greed[i] = random.nextInt(50) + 1;
            jar[i] = random.nextInt(50) + 1;
        }
        AssignCookies.Run run = AssignCookies.assign(greed, jar);
        assertEquals(98, run.content());
        assertEquals(100, run.steps());
        assertEquals(98, AssignCookies.bySearch(greed, jar));
    }

    @Test
    void aThousandChildrenAgreeWithTheSearch() {
        Random random = new Random(2111);
        int[] greed = new int[100];
        int[] jar = new int[100];
        for (int i = 0; i < 100; i++) {
            greed[i] = random.nextInt(50) + 1;
            jar[i] = random.nextInt(50) + 1;
        }
        int[] thousandGreed = new int[1000];
        int[] thousandJar = new int[1000];
        for (int i = 0; i < 1000; i++) {
            thousandGreed[i] = random.nextInt(1000) + 1;
            thousandJar[i] = random.nextInt(1000) + 1;
        }
        AssignCookies.Run run = AssignCookies.assign(thousandGreed, thousandJar);
        assertEquals(934, run.content());
        assertEquals(1000, run.steps());
        assertEquals(934, AssignCookies.bySearch(thousandGreed, thousandJar));
    }
}
