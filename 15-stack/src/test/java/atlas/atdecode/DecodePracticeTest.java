package atlas.atdecode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class DecodePracticeTest {
    @Test
    void decodeStringOfficialExamples() {
        assertEquals("aaabcbc", DecodeString.stack("3[a]2[bc]").text());
        assertEquals("accaccacc", DecodeString.stack("3[a2[c]]").text());
        assertEquals("abcabccdcdcdef", DecodeString.stack("2[abc]3[cd]ef").text());
    }

    @Test
    void longestPathOfficialExamples() {
        assertEquals(20, Q388.lengthLongestPath("dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext"));
        assertEquals(32, Q388.lengthLongestPath("dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext"));
        assertEquals(0, Q388.lengthLongestPath("a"));
    }

    @Test
    void longestPathCountsOnlyFiles() {
        assertEquals(0, Q388.lengthLongestPath("dir\n\tsubdir1"));
        assertEquals(9, Q388.lengthLongestPath("dir\n\tf.txt"));
        assertEquals(9, Q388.lengthLongestPath("a\n\tb\n\t\tc.txt"));
    }

    @Test
    void tagValidatorOfficialExamples() {
        assertEquals(true, Q591.isValid("<DIV>This is the first line <![CDATA[<div>]]></DIV>"));
        assertEquals(true, Q591.isValid("<DIV>>>  ![cdata[]] <![CDATA[<div>]>]]>]]>>]</DIV>"));
        assertEquals(false, Q591.isValid("<A>  <B> </A>   </B>"));
    }

    @Test
    void tagValidatorEdges() {
        assertEquals(false, Q591.isValid("<A></A>"));
        assertEquals(false, Q591.isValid("<A><B></B></A>"));
        assertEquals(true, Q591.isValid("<A><B>x</B></A>"));
        assertEquals(false, Q591.isValid("abc<A></A>"));
        assertEquals(false, Q591.isValid("<A>text</A><B></B>"));
        assertEquals(false, Q591.isValid("<A>text"));
        assertEquals(false, Q591.isValid("<ABCDEFGHIJ></ABCDEFGHIJ>"));
        assertEquals(false, Q591.isValid("<a></a>"));
    }

    @Test
    void longestPathMatchesAPathList() {
        Random random = new Random(3880);
        String[] names = {"dir", "sub", "x.txt", "deep", "f.c"};
        for (int t = 0; t < 120; t++) {
            int n = 1 + random.nextInt(8);
            StringBuilder in = new StringBuilder();
            int prev = 0;
            for (int i = 0; i < n; i++) {
                if (i > 0) {
                    in.append('\n');
                }
                int depth = i == 0 ? 0 : Math.min(prev + 1, random.nextInt(3) + 1);
                prev = depth;
                for (int d = 0; d < depth; d++) {
                    in.append('\t');
                }
                in.append(names[random.nextInt(names.length)]);
            }
            assertEquals(DecodeOracle.longestPath(in.toString()), Q388.lengthLongestPath(in.toString()), in.toString());
        }
    }
}
