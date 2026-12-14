package atlas.strings;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringTransformationJudgeTest {
    @Test void officialExamplesAndMaximumDomains() {
        var judge = new StringTransformationJudge();
        assertTrue(judge.canTransform("RXXLRXRXL", "XRLXXRRLX"));
        assertFalse(judge.canTransform("X", "L"));
        assertEquals(2, judge.minDistance("sea", "eat"));
        assertEquals(4, judge.minDistance("leetcode", "etco"));
        assertTrue(judge.canTransform("R" + "X".repeat(9999), "X".repeat(9999) + "R"));
        assertEquals(1000, judge.minDistance("a".repeat(500), "b".repeat(500)));
    }

    @Test void adaptersRejectOutsideOfficialContracts() {
        var judge = new StringTransformationJudge();
        assertThrows(IllegalArgumentException.class, () -> judge.canTransform("", ""));
        assertThrows(IllegalArgumentException.class, () -> judge.canTransform("X", "XX"));
        assertThrows(IllegalArgumentException.class, () -> judge.canTransform("?", "X"));
        assertThrows(IllegalArgumentException.class, () -> judge.minDistance("", "a"));
        assertThrows(IllegalArgumentException.class, () -> judge.minDistance("A", "a"));
        assertThrows(IllegalArgumentException.class, () -> judge.minDistance("a", "a".repeat(501)));
        assertThrows(NullPointerException.class, () -> judge.canTransform(null, "X"));
        assertThrows(NullPointerException.class, () -> judge.minDistance("a", null));
    }
}
