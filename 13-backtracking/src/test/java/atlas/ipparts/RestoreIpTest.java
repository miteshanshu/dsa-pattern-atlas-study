package atlas.ipparts;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class RestoreIpTest {
    @Test
    void lessonTextsAndCounters() {
        RestoreIp.Result longText = RestoreIp.walk("25525511135");
        assertEquals(2, longText.count());
        assertEquals(19, longText.calls());
        assertEquals(20, longText.pieces());
        assertEquals(2, longText.refused());
        assertEquals(7, longText.pruned());
        assertEquals(4, longText.depth());
        assertEquals(List.of("255.255.11.135", "255.255.111.35"), longText.addresses());
        RestoreIp.Result shortText = RestoreIp.walk("1111");
        assertEquals(1, shortText.count());
        assertEquals(10, shortText.calls());
        assertEquals(9, shortText.pieces());
        assertEquals(0, shortText.refused());
        assertEquals(5, shortText.pruned());
        assertEquals(List.of("1.1.1.1"), shortText.addresses());
    }

    @Test
    void zeroRunsAreRefusedNotPlaced() {
        assertEquals(List.of("0.10.0.10", "0.100.1.0"), RestoreIp.addresses("010010"));
        assertEquals(2, RestoreIp.count("010010"));
    }

    @Test
    void walkAgreesWithTheOracle() {
        Random random = new Random(4080);
        for (int round = 0; round < 200; round++) {
            int length = 4 + random.nextInt(6);
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < length; i++) {
                text.append((char) ('0' + random.nextInt(4)));
            }
            String target = text.toString();
            assertEquals(sorted(IpOracle.addresses(target)), sorted(RestoreIp.addresses(target)), target);
        }
    }

    private static List<String> sorted(List<String> rows) {
        List<String> copy = new ArrayList<>(rows);
        Collections.sort(copy);
        return copy;
    }

    @Test
    void pieceRule() {
        assertTrue(RestoreIp.valid("0", 0, 1));
        assertTrue(RestoreIp.valid("255", 0, 3));
        assertTrue(RestoreIp.valid("2550", 0, 3));
        assertTrue(RestoreIp.valid("200", 0, 3));
        assertFalse(RestoreIp.valid("322", 0, 3));
        assertFalse(RestoreIp.valid("256", 0, 3));
        assertFalse(RestoreIp.valid("300", 0, 3));
        assertFalse(RestoreIp.valid("010", 0, 3));
        assertFalse(RestoreIp.valid("01", 0, 2));
        assertTrue(RestoreIp.valid("10", 0, 2));
    }

    @Test
    void limits() {
        assertThrows(IllegalArgumentException.class, () -> RestoreIp.walk(null));
        assertThrows(IllegalArgumentException.class, () -> RestoreIp.walk(""));
        assertThrows(IllegalArgumentException.class, () -> RestoreIp.walk("123"));
        assertThrows(IllegalArgumentException.class, () -> RestoreIp.walk("1234567890123"));
        assertThrows(IllegalArgumentException.class, () -> RestoreIp.walk("12a4"));
    }
}
