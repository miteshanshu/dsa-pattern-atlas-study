package atlas.atcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class CodePracticeTest {

    static final Integer[] LESSON = {1, 2, 3, null, null, 4, 5};

    static Integer[] randomSlots(Random random, int size) {
        Integer[] slots = new Integer[size];
        int next = 1;
        slots[0] = next++;
        for (int i = 1; i < size; i++) {
            int parent = (i - 1) / 2;
            if (slots[parent] == null || random.nextInt(3) == 0) {
                slots[i] = null;
            } else {
                slots[i] = next++;
            }
        }
        return slots;
    }

    @Test
    void problem297RoundTripsTheLesson() {
        CodeNode tree = Codec.fromSlots(LESSON);
        assertEquals(Codec.shape(tree), Codec.shape(Q297.deserialize(Q297.serialize(tree))));
    }

    @Test
    void problem297RoundTripsNegativeValues() {
        CodeNode tree = Codec.fromSlots(new Integer[] {-1, -2, -3, null, -4});
        assertEquals(Codec.shape(tree), Codec.shape(Q297.deserialize(Q297.serialize(tree))));
    }

    @Test
    void problem297RoundTripsASingleNode() {
        CodeNode tree = new CodeNode(4);
        assertEquals("4,#,#", Q297.serialize(tree));
        assertEquals(Codec.shape(tree), Codec.shape(Q297.deserialize("4,#,#")));
    }

    @Test
    void problem449WritesThePreorder() {
        CodeNode tree = Codec.searchTree(new int[] {5, 3, 8, 2, 4, 7, 9});
        assertEquals("5,3,2,4,8,7,9", Q449.serialize(tree));
    }

    @Test
    void problem449RoundTrips() {
        CodeNode tree = Codec.searchTree(new int[] {5, 3, 8, 2, 4, 7, 9});
        assertEquals(Codec.shape(tree), Codec.shape(Q449.deserialize(Q449.serialize(tree))));
    }

    @Test
    void problem449RoundTripsAChain() {
        CodeNode chain = Codec.searchTree(new int[] {3, 2, 1});
        assertEquals("3,2,1", Q449.serialize(chain));
        assertEquals(Codec.shape(chain), Codec.shape(Q449.deserialize("3,2,1")));
    }

    @Test
    void bothProblemsAgreeWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1825);
        for (int round = 0; round < 200; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(14));
            CodeNode tree = Codec.fromSlots(slots);
            assertEquals(CodeOracle.shape(slots), Codec.shape(Q297.deserialize(Q297.serialize(tree))));
            List<Integer> values = new ArrayList<>();
            for (int value = 1; value <= 1 + random.nextInt(12); value++) {
                values.add(value);
            }
            Collections.shuffle(values, random);
            int[] ordered = new int[values.size()];
            for (int at = 0; at < ordered.length; at++) {
                ordered[at] = values.get(at);
            }
            CodeNode search = Codec.searchTree(ordered);
            assertEquals(Codec.shape(search), Codec.shape(Q449.deserialize(Q449.serialize(search))));
        }
    }
}
