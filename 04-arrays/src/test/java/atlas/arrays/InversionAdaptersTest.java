package atlas.arrays;

import org.junit.jupiter.api.Test;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class InversionAdaptersTest {
    @Test void official315ExamplesAndDetachedLists() {
        CountSmallerFenwick solution = new CountSmallerFenwick();
        assertEquals(List.of(2, 1, 1, 0), solution.countSmaller(new int[]{5, 2, 6, 1}));
        assertEquals(List.of(0), solution.countSmaller(new int[]{-1}));
        assertEquals(List.of(0, 0), solution.countSmaller(new int[]{-1, -1}));
        List<Integer> first = solution.countSmaller(new int[]{2, 1});
        first.set(0, 99);
        assertEquals(List.of(1, 0), solution.countSmaller(new int[]{2, 1}));
    }

    @Test void officialSpojInputAndMixedWhitespace() throws Exception {
        assertEquals("2\n5\n", run("2\n\n3\n3\n1\n2\n\n5\n2\n3\n8\n6\n1\n\n"));
        assertEquals("2\n5\n", run("2 3 3\t1 2 5 2 3 8 6 1"));
    }

    @Test void incompleteInputAndInvalidDigitsFail() {
        assertThrows(EOFException.class, () -> run("1 3 2 1"));
        assertThrows(IOException.class, () -> run("1 x"));
    }

    private static String run(String text) throws Exception {
        InputStream oldIn = System.in;
        PrintStream oldOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            InversionCountInput.main(new String[0]);
        } finally {
            System.setIn(oldIn);
            System.setOut(oldOut);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }
}
