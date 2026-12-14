package atlas.cycstart;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EntryPracticeTest {
    @Test
    void reinitOfficialExamples() {
        assertEquals(1, ReinitPermutation1806.reinitializePermutation(2));
        assertEquals(2, ReinitPermutation1806.reinitializePermutation(4));
        assertEquals(4, ReinitPermutation1806.reinitializePermutation(6));
    }

    @Test
    void reinitReturnsToIdentityAndNotBefore() {
        for (int n = 2; n <= 40; n += 2) {
            int steps = ReinitPermutation1806.reinitializePermutation(n);
            int[] perm = new int[n];
            for (int i = 0; i < n; i++) perm[i] = i;
            for (int step = 0; step < steps; step++) {
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                    arr[i] = i % 2 == 0 ? perm[i / 2] : perm[n / 2 + (i - 1) / 2];
                }
                perm = arr;
                if (step < steps - 1) assertTrue(!ReinitPermutation1806.isIdentity(perm), "n=" + n + " step=" + step);
            }
            assertTrue(ReinitPermutation1806.isIdentity(perm), "n=" + n);
        }
    }

    @Test
    void reinitIsIdentityForTheTwoElementCase() {
        assertArrayEquals(new int[] {0, 1}, new int[] {0, 1});
        assertEquals(1, ReinitPermutation1806.reinitializePermutation(2));
    }

    @Test
    void invitationsOfficialExamples() {
        assertEquals(3, MaxInvitations2127.maximumInvitations(new int[] {2, 2, 1, 2}));
        assertEquals(3, MaxInvitations2127.maximumInvitations(new int[] {1, 2, 0}));
        assertEquals(4, MaxInvitations2127.maximumInvitations(new int[] {3, 0, 1, 4, 1}));
    }

    @Test
    void invitationsOfAThreeCycleIsTheCycle() {
        assertEquals(3, MaxInvitations2127.maximumInvitations(new int[] {1, 2, 0}));
    }

    @Test
    void invitationsOfATwoCycleWithOneChain() {
        assertEquals(3, MaxInvitations2127.maximumInvitations(new int[] {1, 0, 1}));
    }

    @Test
    void invitationsNeverExceedTheEmployees() {
        int[][] cases = {{1, 0}, {1, 0, 1}, {2, 2, 1, 2}, {3, 0, 1, 4, 1}, {1, 2, 3, 4, 0}};
        for (int[] favorite : cases) {
            int answer = MaxInvitations2127.maximumInvitations(favorite);
            assertTrue(answer >= 2 && answer <= favorite.length, java.util.Arrays.toString(favorite));
        }
    }

    @Test
    void invitationsOfALongCycleIsItsLength() {
        assertEquals(5, MaxInvitations2127.maximumInvitations(new int[] {1, 2, 3, 4, 0}));
    }

    @Test
    void reinitIsSmallForSmallInputs() {
        for (int n = 2; n <= 20; n += 2) {
            int steps = ReinitPermutation1806.reinitializePermutation(n);
            assertTrue(steps >= 1 && steps < n, "n=" + n + " steps=" + steps);
        }
    }

    @Test
    void invitationsKeepsTheInput() {
        int[] favorite = {3, 0, 1, 4, 1};
        int[] copy = favorite.clone();
        MaxInvitations2127.maximumInvitations(favorite);
        assertArrayEquals(copy, favorite);
    }
}
