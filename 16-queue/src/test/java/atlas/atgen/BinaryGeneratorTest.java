package atlas.atgen;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class BinaryGeneratorTest {

    @Test
    void lessonProducesSixNumbers() {
        BinaryGenerator generator = new BinaryGenerator(2);
        assertEquals(List.of("1", "10", "11", "100", "101", "110"), generator.generate(6));
        assertEquals("produced 6 enqueues 13 dequeues 6 peak 7", generator.stats().toString());
        assertEquals(7, generator.pending());
    }

    @Test
    void oneNumberOnly() {
        BinaryGenerator generator = new BinaryGenerator(1);
        assertEquals(List.of("1"), generator.generate(1));
        assertEquals("produced 1 enqueues 3 dequeues 1 peak 2", generator.stats().toString());
    }

    @Test
    void agreesWithTheIntegers() {
        BinaryGeneratorOracle oracle = new BinaryGeneratorOracle();
        Random random = new Random(1609);
        for (int round = 0; round < 150; round++) {
            int count = 1 + random.nextInt(200);
            BinaryGenerator generator = new BinaryGenerator(1 + random.nextInt(3));
            assertEquals(oracle.generate(count), generator.generate(count));
        }
    }

    @Test
    void everyValueIsBinaryAndInOrder() {
        BinaryGenerator generator = new BinaryGenerator(2);
        List<String> values = generator.generate(100);
        assertEquals(100, values.size());
        for (int i = 0; i < values.size(); i++) {
            String value = values.get(i);
            assertTrue(value.matches("[01]+"));
            assertEquals('1', value.charAt(0));
            assertEquals(Integer.parseInt(value, 2), i + 1);
        }
    }

    @Test
    void lineGrowsAndKeepsItsOrder() {
        TextLine line = new TextLine(2);
        for (int value = 0; value < 40; value++) {
            line.enqueue(Integer.toString(value));
        }
        assertEquals(40, line.size());
        assertEquals(40, line.enqueues());
        for (int value = 0; value < 40; value++) {
            assertEquals(Integer.toString(value), line.dequeue());
        }
        assertEquals(40, line.dequeues());
    }

    @Test
    void emptyLineRefuses() {
        TextLine line = new TextLine(2);
        assertThrows(IllegalStateException.class, line::dequeue);
        assertThrows(IllegalStateException.class, line::front);
    }

    @Test
    void badCountsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new TextLine(0));
        assertThrows(IllegalArgumentException.class, () -> new BinaryGenerator(2).generate(0));
    }

    @Test
    void childrenKeepTheParentPrefix() {
        BinaryGenerator generator = new BinaryGenerator(2);
        List<String> values = generator.generate(12);
        for (String value : values) {
            if (value.length() > 1) {
                String parent = value.substring(0, value.length() - 1);
                assertTrue(values.contains(parent), value);
            }
        }
    }
}
