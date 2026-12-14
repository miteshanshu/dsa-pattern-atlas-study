package atlas.atcode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CodeTest {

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
    void thePreorderCodeOfTheLesson() {
        Codec codec = new Codec();
        assertEquals("1,2,#,#,3,4,#,#,5,#,#", codec.serializeDfs(Codec.fromSlots(LESSON)));
        assertEquals(11, codec.tokens());
        assertEquals(5, codec.visits());
    }

    @Test
    void thePreorderCodeReadsBack() {
        Codec codec = new Codec();
        String code = codec.serializeDfs(Codec.fromSlots(LESSON));
        assertEquals("(1(2##)(3(4##)(5##)))", Codec.shape(codec.deserializeDfs(code)));
    }

    @Test
    void theLevelCodeOfTheLesson() {
        Codec codec = new Codec();
        assertEquals("1,2,3,#,#,4,5", codec.serializeBfs(Codec.fromSlots(LESSON)));
        assertEquals(11, codec.tokens());
        assertEquals(5, codec.visits());
    }

    @Test
    void theLevelCodeReadsBack() {
        Codec codec = new Codec();
        String code = codec.serializeBfs(Codec.fromSlots(LESSON));
        assertEquals("(1(2##)(3(4##)(5##)))", Codec.shape(codec.deserializeBfs(code)));
    }

    @Test
    void anEmptyTreeCodesToAMarker() {
        Codec codec = new Codec();
        assertEquals("#", codec.serializeDfs(null));
        assertEquals(1, codec.tokens());
        assertEquals("#", codec.serializeBfs(null));
        assertEquals(0, codec.tokens());
        assertNull(codec.deserializeDfs("#"));
        assertNull(codec.deserializeBfs("#"));
        assertNull(codec.deserializeDfs(""));
    }

    @Test
    void aSingleNodeCodes() {
        Codec codec = new Codec();
        assertEquals("7,#,#", codec.serializeDfs(new CodeNode(7)));
        assertEquals(3, codec.tokens());
        assertEquals("(7##)", Codec.shape(codec.deserializeDfs("7,#,#")));
    }

    @Test
    void theLevelCodeTrimsItsTail() {
        Codec codec = new Codec();
        assertEquals("1,2,#,3", codec.serializeBfs(Codec.fromSlots(new Integer[] {1, 2, null, 3, null})));
        assertEquals(7, codec.tokens());
        assertEquals("(1(2(3##)#)#)", Codec.shape(codec.deserializeBfs("1,2,#,3")));
    }

    @Test
    void theCountersResetBetweenCodes() {
        Codec codec = new Codec();
        codec.serializeDfs(Codec.fromSlots(LESSON));
        codec.serializeBfs(new CodeNode(1));
        assertEquals(3, codec.tokens());
        assertEquals(1, codec.visits());
    }

    @Test
    void bothCodesAgreeWithTheArrayFormOnRandomTrees() {
        Random random = new Random(1825);
        for (int round = 0; round < 150; round++) {
            Integer[] slots = randomSlots(random, 1 + random.nextInt(14));
            Codec codec = new Codec();
            String dfs = codec.serializeDfs(Codec.fromSlots(slots));
            String bfs = codec.serializeBfs(Codec.fromSlots(slots));
            assertEquals(CodeOracle.preorderCode(slots), dfs);
            assertEquals(CodeOracle.levelCode(slots), bfs);
            assertEquals(CodeOracle.shape(slots), Codec.shape(codec.deserializeDfs(dfs)));
            assertEquals(CodeOracle.shape(slots), Codec.shape(codec.deserializeBfs(bfs)));
        }
    }
}
