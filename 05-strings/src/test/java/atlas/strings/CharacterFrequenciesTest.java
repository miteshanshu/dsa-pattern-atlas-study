package atlas.strings;

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;

class CharacterFrequenciesTest {
    @Test void exactCountsAndFirstSeenOrder() {
        assertEquals(Map.of(98, 2, 97, 2, 33, 1), CharacterFrequencies.units("baba!"));
        assertEquals(List.of(98, 97, 33), new ArrayList<>(CharacterFrequencies.units("baba!").keySet()));
        int[] counts = CharacterFrequencies.lowercase("banana");
        assertEquals(26, counts.length);
        assertEquals(3, counts[0]); assertEquals(1, counts[1]); assertEquals(2, counts[13]);
        assertEquals(6, Arrays.stream(counts).sum());
    }
    @Test void emptyInputAndZeroSlots() {
        assertArrayEquals(new int[26], CharacterFrequencies.lowercase(""));
        assertTrue(CharacterFrequencies.units("").isEmpty());
        assertTrue(CharacterFrequencies.codePoints("").isEmpty());
        assertTrue(CharacterFrequencies.unitsByRescanning("").isEmpty());
        assertTrue(CharacterFrequencies.canConstructLowercase("", ""));
        assertTrue(CharacterFrequencies.canConstructLowercase("", "abc"));
        assertFalse(CharacterFrequencies.canConstructLowercase("a", ""));
    }
    @Test void nullAndAlphabetContracts() {
        assertThrows(NullPointerException.class, () -> CharacterFrequencies.lowercase(null));
        assertThrows(NullPointerException.class, () -> CharacterFrequencies.units(null));
        assertThrows(NullPointerException.class, () -> CharacterFrequencies.codePoints(null));
        assertThrows(NullPointerException.class, () -> CharacterFrequencies.unitsByRescanning(null));
        assertThrows(NullPointerException.class, () -> CharacterFrequencies.canConstructLowercase(null, ""));
        assertThrows(NullPointerException.class, () -> CharacterFrequencies.canConstructLowercase("", null));
        for (String bad : List.of("A", "a!", "a0", "a ", "\uD83D\uDE00")) {
            assertThrows(IllegalArgumentException.class, () -> CharacterFrequencies.lowercase(bad));
        }
        assertThrows(IllegalArgumentException.class, () -> CharacterFrequencies.canConstructLowercase("zz", "a!"));
        assertThrows(IllegalArgumentException.class, () -> CharacterFrequencies.canConstructLowercase("", "!"));
    }
    @Test void returnedStateHasIndependentOwnership() {
        int[] first = CharacterFrequencies.lowercase("ab"); first[0] = 90;
        assertEquals(1, CharacterFrequencies.lowercase("ab")[0]);
        for (Map<Integer,Integer> result : List.of(CharacterFrequencies.units("ab"), CharacterFrequencies.codePoints("ab"), CharacterFrequencies.unitsByRescanning("ab"))) {
            result.clear(); result.put(-1, 8);
            assertEquals(Map.of(97, 1, 98, 1), CharacterFrequencies.units("ab"));
        }
    }
    @Test void decodedAndUnitCountsAreDifferentContracts() {
        String text = "\uD83D\uDE00a\uD83D\uDE00";
        assertEquals(Map.of(0xD83D, 2, 0xDE00, 2, 97, 1), CharacterFrequencies.units(text));
        assertEquals(Map.of(0x1F600, 2, 97, 1), CharacterFrequencies.codePoints(text));
        assertEquals(List.of(0x1F600, 97), new ArrayList<>(CharacterFrequencies.codePoints(text).keySet()));
        assertEquals(Map.of(0xDE00, 1, 0xD83D, 1), CharacterFrequencies.codePoints("\uDE00\uD83D"));
        assertNotEquals(CharacterFrequencies.codePoints("é"), CharacterFrequencies.codePoints("e\u0301"));
        assertEquals(Map.of(65, 1, 97, 1, 32, 1), CharacterFrequencies.units("Aa "));
    }
    @Test void exhaustiveTernaryInputsThroughEight() {
        for (int length = 0; length <= 8; length++) {
            int combinations = 1; for (int i = 0; i < length; i++) combinations *= 3;
            for (int mask = 0; mask < combinations; mask++) {
                char[] chars = new char[length]; int value = mask;
                for (int i = 0; i < length; i++) { chars[i] = (char) ('a' + value % 3); value /= 3; }
                String text = new String(chars);
                Map<Integer,Integer> expected = oracleUnits(text);
                assertEquals(expected, CharacterFrequencies.units(text));
                assertEquals(expected, CharacterFrequencies.unitsByRescanning(text));
                assertEquals(expected, CharacterFrequencies.codePoints(text));
                int[] array = CharacterFrequencies.lowercase(text);
                for (int i = 0; i < 26; i++) assertEquals(expected.getOrDefault(97 + i, 0).intValue(), array[i]);
            }
        }
    }
    @Test void seededArbitraryUnitsAndMalformedSurrogates() {
        Random random = new Random(5072026L);
        for (int sample = 0; sample < 2000; sample++) {
            char[] chars = new char[random.nextInt(65)];
            for (int i = 0; i < chars.length; i++) {
                chars[i] = switch (random.nextInt(4)) {
                    case 0 -> (char) (0xD800 + random.nextInt(0x800));
                    case 1 -> (char) random.nextInt(4);
                    default -> (char) random.nextInt(0x10000);
                };
            }
            String text = new String(chars);
            assertEquals(oracleUnits(text), CharacterFrequencies.units(text));
            assertEquals(oracleUnits(text), CharacterFrequencies.unitsByRescanning(text));
            assertEquals(oraclePoints(chars), CharacterFrequencies.codePoints(text));
            assertEquals(text.length(), CharacterFrequencies.units(text).values().stream().mapToInt(x -> x).sum());
        }
    }
    @Test void allUnitValuesAndLargeRepeatedCount() {
        char[] all = new char[65536]; for (int i = 0; i < all.length; i++) all[i] = (char) i;
        Map<Integer,Integer> counts = CharacterFrequencies.units(new String(all));
        assertEquals(65536, counts.size()); assertTrue(counts.values().stream().allMatch(x -> x == 1));
        assertEquals(100000, CharacterFrequencies.lowercase("z".repeat(100000))[25]);
        assertEquals(Map.of(122, 100000), CharacterFrequencies.codePoints("z".repeat(100000)));
    }
    @Test void officialRansomExamplesAndAdapter() {
        RansomNoteJudge judge = new RansomNoteJudge();
        assertFalse(judge.canConstruct("a", "b"));
        assertFalse(judge.canConstruct("aa", "ab"));
        assertTrue(judge.canConstruct("aa", "aab"));
    }
    @Test void exhaustiveSmallDemandSupplyAgainstOccurrenceMatching() {
        List<String> words = new ArrayList<>();
        for (int length = 0; length <= 5; length++) {
            for (int mask = 0; mask < (1 << length); mask++) {
                StringBuilder text = new StringBuilder();
                for (int i = 0; i < length; i++) text.append((mask & (1 << i)) == 0 ? 'a' : 'b');
                words.add(text.toString());
            }
        }
        for (String demand : words) for (String supply : words) {
            assertEquals(canMatch(demand, supply), CharacterFrequencies.canConstructLowercase(demand, supply));
        }
    }
    private static Map<Integer,Integer> oracleUnits(String text) {
        Map<Integer,Integer> result = new LinkedHashMap<>();
        for (char value : text.toCharArray()) result.merge((int) value, 1, Integer::sum);
        return result;
    }
    private static Map<Integer,Integer> oraclePoints(char[] chars) {
        Map<Integer,Integer> result = new LinkedHashMap<>();
        for (int i = 0; i < chars.length; i++) {
            int value = chars[i];
            if (value >= 0xD800 && value <= 0xDBFF && i + 1 < chars.length && chars[i + 1] >= 0xDC00 && chars[i + 1] <= 0xDFFF) {
                value = 0x10000 + ((value - 0xD800) << 10) + chars[++i] - 0xDC00;
            }
            result.merge(value, 1, Integer::sum);
        }
        return result;
    }
    private static boolean canMatch(String demand, String supply) {
        boolean[] used = new boolean[supply.length()];
        for (char value : demand.toCharArray()) {
            int match = -1;
            for (int i = 0; i < supply.length(); i++) if (!used[i] && supply.charAt(i) == value) { match = i; break; }
            if (match == -1) return false;
            used[match] = true;
        }
        return true;
    }
}
