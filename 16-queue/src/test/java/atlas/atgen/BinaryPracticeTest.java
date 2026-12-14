package atlas.atgen;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BinaryPracticeTest {

    @Test
    void lockFirstExample() {
        assertEquals(6, new Q752().openLock(
                new String[] {"0201", "0101", "0102", "1212", "2002"}, "0202"));
    }

    @Test
    void lockSecondExample() {
        assertEquals(1, new Q752().openLock(new String[] {"8888"}, "0009"));
    }

    @Test
    void lockBlockedTargetAndStart() {
        Q752 lock = new Q752();
        assertEquals(-1, lock.openLock(
                new String[] {"8887", "8889", "8878", "8898", "8788", "8988", "7888", "9888"}, "8888"));
        assertEquals(-1, lock.openLock(new String[] {"0000"}, "8888"));
        assertEquals(0, lock.openLock(new String[] {"8888"}, "0000"));
    }

    @Test
    void countingFirstExample() {
        assertArrayEquals(new int[] {0, 1, 1}, new Q338().countBits(2));
    }

    @Test
    void countingSecondExample() {
        assertArrayEquals(new int[] {0, 1, 1, 2, 1, 2}, new Q338().countBits(5));
    }

    @Test
    void countingZeroAndLongerRun() {
        assertArrayEquals(new int[] {0}, new Q338().countBits(0));
        int[] counts = new Q338().countBits(16);
        for (int value = 0; value <= 16; value++) {
            assertEquals(Integer.bitCount(value), counts[value]);
        }
    }
}
