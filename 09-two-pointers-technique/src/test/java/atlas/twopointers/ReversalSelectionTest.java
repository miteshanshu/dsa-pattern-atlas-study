package atlas.twopointers;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

class ReversalSelectionTest {
    @Test void blockExamplesAndHugePositiveK() {
        assertEquals("bacdfeg", ReversalSelection.reverseUnitBlocks("abcdefg", 2));
        assertEquals("bacd", ReversalSelection.reverseUnitBlocks("abcd", 2));
        assertEquals("dc", ReversalSelection.reverseUnitBlocks("cd", 4));
        assertEquals("dcba", ReversalSelection.reverseUnitBlocks("abcd", Integer.MAX_VALUE));
        assertEquals("abcd", ReversalSelection.reverseUnitBlocks("abcd", 1));
        assertEquals("", ReversalSelection.reverseUnitBlocks("", 3));
    }

    @Test void wholeWordExamplesHaveSingleSpacesAndOriginalWordUnits() {
        for (String[] row : new String[][] {
            {"the sky is blue", "blue is sky the"},
            {"  hello world  ", "world hello"},
            {"a good   example", "example good a"},
            {"", ""}, {"    ", ""}, {"\t a\n", "a\n \t"},
            {"A\uD83D\uDE00 x", "x A\uD83D\uDE00"},
            {"\uDC00\uD800 z", "z \uDC00\uD800"}
        }) {
            assertEquals(row[1], ReversalSelection.wordsByBackwardScan(row[0]));
            assertEquals(row[1], ReversalSelection.wordsByReversals(row[0]));
            char[] buffer = row[0].toCharArray();
            int length = ReversalSelection.wordsInPlace(buffer);
            assertEquals(row[1], new String(buffer, 0, length));
        }
    }

    @Test void halfOpenRangeChangesOnlyItsOwnUnits() {
        char[] a = "abcde".toCharArray();
        ReversalSelection.reverseUnits(a, 1, 4);
        assertArrayEquals("adcbe".toCharArray(), a);
        ReversalSelection.reverseUnits(a, 5, 5);
        assertArrayEquals("adcbe".toCharArray(), a);
        assertThrows(IndexOutOfBoundsException.class, () -> ReversalSelection.reverseUnits(a, 1, 6));
        assertArrayEquals("adcbe".toCharArray(), a);
    }

    @Test void blockCopyAndMutationHaveDifferentOwners() {
        int[] a = {Integer.MIN_VALUE, 7, 0, Integer.MAX_VALUE, 9};
        int[] old = a.clone();
        int[] copied = ReversalSelection.copiedBlocks(a, 2);
        assertNotSame(a, copied);
        assertArrayEquals(old, a);
        ReversalSelection.reverseBlocks(a, 2);
        assertArrayEquals(copied, a);
        assertArrayEquals(new int[]{7,Integer.MIN_VALUE,0,Integer.MAX_VALUE,9}, a);
        ReversalSelection.reverseBlocks(a, 2);
        assertArrayEquals(old, a);
        assertNotSame(a, ReversalSelection.copiedBlocks(a, 1));
    }

    @Test void invalidParametersRejectBeforeCallerMutation() {
        int[] a = {1, 2};
        for (int k : new int[]{0, -1, Integer.MIN_VALUE}) {
            assertThrows(IllegalArgumentException.class, () -> ReversalSelection.reverseBlocks(a, k));
            assertArrayEquals(new int[]{1,2}, a);
            assertThrows(IllegalArgumentException.class, () -> ReversalSelection.reverseUnitBlocks("ab", k));
        }
        assertThrows(NullPointerException.class, () -> ReversalSelection.wordsInPlace(null));
        assertThrows(NullPointerException.class, () -> ReversalSelection.reverseBlocks(null, 1));
        assertThrows(NullPointerException.class, () -> ReversalSelection.reverseUnitBlocks(null, 1));
    }

    @Test void exhaustiveSmallBlocksMatchIndependentLongIndexMapping() {
        for (int n = 0; n <= 7; n++) {
            int total = (int) Math.pow(3, n);
            for (int mask = 0; mask < total; mask++) {
                int[] a = new int[n]; int code = mask;
                for (int i=0; i<n; i++) {a[i]=code%3-1;code/=3;}
                for (int k : new int[]{1,2,3,4,8,Integer.MAX_VALUE}) {
                    int[] expected = new int[n];
                    for(int i=0;i<n;i++) {
                        long period=2L*k, base=i/period*period, offset=i-base;
                        int source=offset<k?(int)(base+Math.min((long)k,n-base)-1-offset):i;
                        expected[i]=a[source];
                    }
                    int[] changed=a.clone(); ReversalSelection.reverseBlocks(changed,k);
                    assertArrayEquals(expected,changed);
                    assertArrayEquals(expected,ReversalSelection.copiedBlocks(a,k));
                }
            }
        }
    }

    @Test void exhaustiveLiteralSpaceWordsMatchTokenOracle() {
        for(int n=0;n<=8;n++) {
            int total=(int)Math.pow(3,n);
            for(int mask=0;mask<total;mask++) {
                char[] text=new char[n];int code=mask;
                for(int i=0;i<n;i++){text[i]="ab ".charAt(code%3);code/=3;}
                String original=new String(text);
                String[] tokens=Arrays.stream(original.split(" ",-1)).filter(s->!s.isEmpty()).toArray(String[]::new);
                StringBuilder expected=new StringBuilder();
                for(int i=tokens.length-1;i>=0;i--){if(expected.length()!=0)expected.append(' ');expected.append(tokens[i]);}
                assertEquals(expected.toString(),ReversalSelection.wordsByBackwardScan(original));
                assertEquals(expected.toString(),ReversalSelection.wordsByReversals(original));
            }
        }
    }

    @Test void longInputsDoNotUseRecursion() {
        String input="  abc  de ".repeat(20000);
        String expected="de abc ".repeat(20000).stripTrailing();
        assertEquals(expected,ReversalSelection.wordsByReversals(input));
        assertEquals(expected,ReversalSelection.wordsByBackwardScan(input));
        int[] a=new int[200000];for(int i=0;i<a.length;i++)a[i]=i;
        int[] expectedBlock=ReversalSelection.copiedBlocks(a,777);
        ReversalSelection.reverseBlocks(a,777);
        assertArrayEquals(expectedBlock,a);
    }
}
