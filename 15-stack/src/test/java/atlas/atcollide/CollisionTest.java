package atlas.atcollide;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CollisionTest {
    @Test
    void bruteAndStackAgreeOnLesson() {
        assertArrayEquals(new int[] {5, 10}, AsteroidCollision.stack(new int[] {5, 10, -5}).kept());
        assertArrayEquals(AsteroidCollision.brute(new int[] {5, 10, -5}).kept(),
                AsteroidCollision.stack(new int[] {5, 10, -5}).kept());
    }

    @Test
    void lessonReadsAndWork() {
        CollisionResult stack = AsteroidCollision.stack(new int[] {5, 10, -5});
        assertEquals(4, stack.reads());
        assertEquals(2, stack.pushes());
        assertEquals(0, stack.pops());
        assertEquals(1, stack.destroyed());
        assertEquals(2, stack.waiting());
        assertEquals(6, AsteroidCollision.brute(new int[] {5, 10, -5}).reads());
    }

    @Test
    void equalSizesDestroyBoth() {
        assertArrayEquals(new int[] {}, AsteroidCollision.stack(new int[] {8, -8}).kept());
        assertArrayEquals(new int[] {}, AsteroidCollision.brute(new int[] {8, -8}).kept());
    }

    @Test
    void oneSideAloneNeverCollides() {
        assertArrayEquals(new int[] {3, 4}, AsteroidCollision.stack(new int[] {3, 4}).kept());
        assertArrayEquals(new int[] {-3, -4}, AsteroidCollision.stack(new int[] {-3, -4}).kept());
        assertArrayEquals(new int[] {3, 4}, AsteroidCollision.brute(new int[] {3, 4}).kept());
        assertArrayEquals(new int[] {-3, -4}, AsteroidCollision.brute(new int[] {-3, -4}).kept());
    }

    @Test
    void aLeftMoverClearsAWholeRun() {
        assertArrayEquals(new int[] {-5}, AsteroidCollision.stack(new int[] {1, 2, -5}).kept());
        assertArrayEquals(new int[] {10}, AsteroidCollision.stack(new int[] {10, 2, -5}).kept());
        assertArrayEquals(new int[] {-6, 2, 4}, AsteroidCollision.stack(new int[] {3, 5, -6, 2, -1, 4}).kept());
    }

    @Test
    void emptyAndSinglePassThrough() {
        assertArrayEquals(new int[] {}, AsteroidCollision.stack(new int[] {}).kept());
        assertArrayEquals(new int[] {7}, AsteroidCollision.stack(new int[] {7}).kept());
        assertEquals(0, AsteroidCollision.stack(new int[] {}).pushes());
    }

    @Test
    void randomArraysAgreeWithTheOracle() {
        Random random = new Random(1515);
        int cases = 0;
        for (int t = 0; t < 300; t++) {
            int n = random.nextInt(9);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                int v = 1 + random.nextInt(6);
                a[i] = random.nextBoolean() ? v : -v;
            }
            assertArrayEquals(CollisionOracle.finalState(a), AsteroidCollision.stack(a).kept());
            assertArrayEquals(CollisionOracle.finalState(a), AsteroidCollision.brute(a).kept());
            CollisionResult r = AsteroidCollision.stack(a);
            assertTrue(r.pushes() >= r.kept().length);
            assertEquals(r.kept().length, r.waiting());
            assertEquals(n, r.kept().length + r.destroyed());
            assertTrue(r.reads() >= n);
            cases++;
        }
        assertEquals(300, cases);
    }
}
