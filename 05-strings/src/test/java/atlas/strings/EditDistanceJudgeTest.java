package atlas.strings;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EditDistanceJudgeTest {
    @Test void officialContractAndLimits() {
        assertEquals(3, EditDistanceJudge.minDistance("horse", "ros"));
        assertEquals(5, EditDistanceJudge.minDistance("intention", "execution"));
        assertEquals(0, EditDistanceJudge.minDistance("", ""));
        assertEquals(500, EditDistanceJudge.minDistance("a".repeat(500), "b".repeat(500)));
        assertThrows(IllegalArgumentException.class, () -> EditDistanceJudge.minDistance("A", "a"));
        assertThrows(IllegalArgumentException.class, () -> EditDistanceJudge.minDistance("a".repeat(501), ""));
        assertThrows(NullPointerException.class, () -> EditDistanceJudge.minDistance(null, ""));
    }
}
