package atlas.addtwo;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class AddTwoPracticeTest {
    private static int[] plusOneReference(int[] digits) {
        int[] wide = new int[digits.length + 1];
        int carry = 1;
        for (int i = digits.length - 1; i >= 0; i--) {
            int sum = digits[i] + carry;
            wide[i + 1] = sum % 10;
            carry = sum / 10;
        }
        wide[0] = carry;
        if (carry == 1) {
            return wide;
        }
        int[] answer = new int[digits.length];
        System.arraycopy(wide, 1, answer, 0, digits.length);
        return answer;
    }

    private static String addBinaryReference(String a, String b) {
        StringBuilder out = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry != 0) {
            int sum = carry + (i >= 0 ? a.charAt(i--) - '0' : 0) + (j >= 0 ? b.charAt(j--) - '0' : 0);
            out.append((char) ('0' + sum % 2));
            carry = sum / 2;
        }
        return out.reverse().toString();
    }

    @Test
    void plusOneOfficialExamples() {
        PlusOne66 plusOne = new PlusOne66();
        assertArrayEquals(new int[] {1, 2, 4}, plusOne.plusOne(new int[] {1, 2, 3}));
        assertArrayEquals(new int[] {4, 3, 2, 2}, plusOne.plusOne(new int[] {4, 3, 2, 1}));
        assertArrayEquals(new int[] {1, 0, 0, 0, 0}, plusOne.plusOne(new int[] {9, 9, 9, 9}));
        assertArrayEquals(new int[] {1, 0}, plusOne.plusOne(new int[] {9}));
    }

    @Test
    void plusOneAgreesWithAReferenceOnTwoHundredArrays() {
        PlusOne66 plusOne = new PlusOne66();
        Random random = new Random(66);
        for (int round = 0; round < 200; round++) {
            int width = 1 + random.nextInt(12);
            int[] digits = new int[width];
            digits[0] = 1 + random.nextInt(9);
            for (int i = 1; i < width; i++) {
                digits[i] = random.nextInt(10);
            }
            assertArrayEquals(plusOneReference(digits.clone()), plusOne.plusOne(digits), "plus one " + round);
        }
    }

    @Test
    void addBinaryOfficialExamples() {
        AddBinary67 addBinary = new AddBinary67();
        assertEquals("100", addBinary.addBinary("11", "1"));
        assertEquals("10101", addBinary.addBinary("1010", "1011"));
    }

    @Test
    void addBinaryAgreesWithAReferenceOnTwoHundredPairs() {
        AddBinary67 addBinary = new AddBinary67();
        Random random = new Random(67);
        for (int round = 0; round < 200; round++) {
            String a = randomBinary(random, 1 + random.nextInt(20));
            String b = randomBinary(random, 1 + random.nextInt(20));
            assertEquals(addBinaryReference(a, b), addBinary.addBinary(a, b), a + " plus " + b);
        }
    }

    private static String randomBinary(Random random, int width) {
        StringBuilder out = new StringBuilder();
        out.append('1');
        for (int i = 1; i < width; i++) {
            out.append(random.nextInt(2));
        }
        return out.toString();
    }

    @Test
    void addBinaryHandlesTenThousandBits() {
        AddBinary67 addBinary = new AddBinary67();
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            a.append('1');
            b.append(i % 3 == 0 ? '1' : '0');
        }
        String sum = addBinary.addBinary(a.toString(), b.toString());
        assertEquals(addBinaryReference(a.toString(), b.toString()), sum);
        assertEquals(10001, sum.length());
    }

    @Test
    void addBinaryZeroCases() {
        AddBinary67 addBinary = new AddBinary67();
        assertEquals("0", addBinary.addBinary("0", "0"));
        assertEquals("1", addBinary.addBinary("1", "0"));
        assertEquals("10", addBinary.addBinary("1", "1"));
    }
}
