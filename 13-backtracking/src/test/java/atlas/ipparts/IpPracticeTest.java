package atlas.ipparts;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class IpPracticeTest {
    @Test
    void uniqueEmailsOfficialCases() {
        assertEquals(2, UniqueEmails.numUniqueEmails(new String[] {
                "test.email+alex@leetcode.com", "test.e.mail+bob.cathy@leetcode.com", "testemail+david@lee.tcode.com"}));
        assertEquals(3, UniqueEmails.numUniqueEmails(new String[] {
                "a@leetcode.com", "b@leetcode.com", "c@leetcode.com"}));
        assertEquals(1, UniqueEmails.numUniqueEmails(new String[] {"m.y+name@email.com"}));
        assertThrows(IllegalArgumentException.class, () -> UniqueEmails.numUniqueEmails(null));
        assertThrows(IllegalArgumentException.class, () -> UniqueEmails.numUniqueEmails(new String[] {"no-at-sign"}));
    }

    @Test
    void uniqueEmailsAgreeWithASecondForm() {
        Random random = new Random(4081);
        for (int round = 0; round < 60; round++) {
            int count = 1 + random.nextInt(8);
            String[] emails = new String[count];
            for (int i = 0; i < count; i++) {
                emails[i] = randomAddress(random);
            }
            assertEquals(slowUnique(emails), UniqueEmails.numUniqueEmails(emails), String.join(" ", emails));
        }
    }

    private static String randomAddress(Random random) {
        StringBuilder local = new StringBuilder();
        int letters = 1 + random.nextInt(4);
        for (int i = 0; i < letters; i++) {
            local.append((char) ('a' + random.nextInt(3)));
            if (random.nextBoolean()) {
                local.append('.');
            }
        }
        if (random.nextBoolean()) {
            local.append('+').append((char) ('a' + random.nextInt(3)));
        }
        return local + "@" + (char) ('a' + random.nextInt(2)) + ".com";
    }

    private static int slowUnique(String[] emails) {
        List<String> kept = new ArrayList<>();
        for (String email : emails) {
            char[] letters = email.toCharArray();
            StringBuilder local = new StringBuilder();
            StringBuilder domain = new StringBuilder();
            boolean inDomain = false;
            boolean afterPlus = false;
            for (char letter : letters) {
                if (letter == '@') {
                    inDomain = true;
                    continue;
                }
                if (inDomain) {
                    domain.append(letter);
                } else if (letter == '+') {
                    afterPlus = true;
                } else if (letter != '.' && !afterPlus) {
                    local.append(letter);
                }
            }
            String canonical = local + "@" + domain;
            if (!kept.contains(canonical)) {
                kept.add(canonical);
            }
        }
        return kept.size();
    }

    @Test
    void ambiguousCoordsOfficialCases() {
        assertEquals(sorted(List.of("(1, 2.3)", "(1, 23)", "(1.2, 3)", "(12, 3)")), sorted(AmbiguousCoords.ambiguousCoordinates("(123)")));
        assertEquals(6, AmbiguousCoords.ambiguousCoordinates("(0123)").size());
        assertEquals(sorted(List.of("(0, 0.011)", "(0.001, 1)")), sorted(AmbiguousCoords.ambiguousCoordinates("(00011)")));
        assertEquals(List.of("(1, 2)"), AmbiguousCoords.ambiguousCoordinates("(12)"));
        assertThrows(IllegalArgumentException.class, () -> AmbiguousCoords.ambiguousCoordinates("(1)"));
    }

    @Test
    void ambiguousCoordsAgreeWithACutSearch() {
        Random random = new Random(4082);
        for (int round = 0; round < 40; round++) {
            int length = 2 + random.nextInt(5);
            StringBuilder digits = new StringBuilder();
            for (int i = 0; i < length; i++) {
                digits.append((char) ('0' + random.nextInt(3)));
            }
            String s = "(" + digits + ")";
            assertEquals(sorted(slowCoords(digits.toString())), sorted(AmbiguousCoords.ambiguousCoordinates(s)), s);
        }
    }

    private static List<String> slowCoords(String digits) {
        List<String> out = new ArrayList<>();
        for (int cut = 1; cut < digits.length(); cut++) {
            for (String left : slowNumbers(digits.substring(0, cut))) {
                for (String right : slowNumbers(digits.substring(cut))) {
                    out.add("(" + left + ", " + right + ")");
                }
            }
        }
        return out;
    }

    private static List<String> slowNumbers(String run) {
        List<String> out = new ArrayList<>();
        for (int point = 0; point <= run.length(); point++) {
            String whole = run.substring(0, point);
            String part = run.substring(point);
            if (whole.isEmpty()) {
                continue;
            }
            if (!part.isEmpty() && part.charAt(part.length() - 1) == '0') {
                continue;
            }
            if (whole.length() > 1 && whole.charAt(0) == '0') {
                continue;
            }
            out.add(part.isEmpty() ? whole : whole + "." + part);
        }
        return out;
    }

    private static List<String> sorted(List<String> rows) {
        List<String> copy = new ArrayList<>(rows);
        Collections.sort(copy);
        return copy;
    }

    @Test
    void additiveNumberOfficialCases() {
        assertTrue(AdditiveNumber.isAdditiveNumber("112358"));
        assertTrue(AdditiveNumber.isAdditiveNumber("199100199"));
        assertFalse(AdditiveNumber.isAdditiveNumber("1023"));
        assertTrue(AdditiveNumber.isAdditiveNumber("000"));
        assertThrows(IllegalArgumentException.class, () -> AdditiveNumber.isAdditiveNumber(null));
        assertThrows(IllegalArgumentException.class, () -> AdditiveNumber.isAdditiveNumber("12"));
    }

    @Test
    void additiveNumberAgreesWithACutSearch() {
        Random random = new Random(4083);
        for (int round = 0; round < 60; round++) {
            int length = 3 + random.nextInt(8);
            StringBuilder digits = new StringBuilder();
            for (int i = 0; i < length; i++) {
                digits.append((char) ('0' + random.nextInt(4)));
            }
            String target = digits.toString();
            assertEquals(slowAdditive(target), AdditiveNumber.isAdditiveNumber(target), target);
        }
    }

    private static boolean slowAdditive(String num) {
        int gaps = num.length() - 1;
        for (int mask = 0; mask < (1 << gaps); mask++) {
            List<String> pieces = new ArrayList<>();
            int start = 0;
            for (int position = 0; position < gaps; position++) {
                if ((mask & (1 << position)) != 0) {
                    pieces.add(num.substring(start, position + 1));
                    start = position + 1;
                }
            }
            pieces.add(num.substring(start));
            if (pieces.size() < 3) {
                continue;
            }
            boolean usable = true;
            for (String piece : pieces) {
                if (piece.length() > 1 && piece.charAt(0) == '0') {
                    usable = false;
                    break;
                }
            }
            if (!usable) {
                continue;
            }
            boolean additive = true;
            for (int i = 2; i < pieces.size(); i++) {
                BigInteger sum = new BigInteger(pieces.get(i - 2)).add(new BigInteger(pieces.get(i - 1)));
                if (!sum.equals(new BigInteger(pieces.get(i)))) {
                    additive = false;
                    break;
                }
            }
            if (additive) {
                return true;
            }
        }
        return false;
    }
}
