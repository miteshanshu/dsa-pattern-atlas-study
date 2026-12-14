package atlas.sllist;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SinglyPracticeTest {
    @Test
    void theDeleteProblemMatchesItsOfficialCase() {
        ListNode head = SinglyList.build(new int[]{4, 5, 1, 9});
        new DeleteNode237().deleteNode(head.next);
        assertArrayEquals(new int[]{4, 1, 9}, SinglyList.toArray(head));
    }

    @Test
    void theDeleteProblemKeepsTheChainIntact() {
        Random random = new Random(4103);
        for (int round = 0; round < 100; round++) {
            int n = 2 + random.nextInt(8);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                values[i] = random.nextInt(50);
            }
            ListNode head = SinglyList.build(values);
            ListNode target = head;
            int at = random.nextInt(n - 1);
            for (int i = 0; i < at; i++) {
                target = target.next;
            }
            new DeleteNode237().deleteNode(target);
            int[] expected = new int[n - 1];
            int keep = 0;
            for (int i = 0; i < n; i++) {
                if (i != at) {
                    expected[keep++] = values[i];
                }
            }
            assertArrayEquals(expected, SinglyList.toArray(head));
        }
    }

    @Test
    void theDeleteProblemRefusesATailNode() {
        ListNode head = SinglyList.build(new int[]{1, 2});
        new DeleteNode237().deleteNode(head.next);
        assertArrayEquals(new int[]{1, 2}, SinglyList.toArray(head));
    }

    @Test
    void theMergeProblemMatchesItsOfficialCases() {
        MergeZeros2181 merge = new MergeZeros2181();
        assertArrayEquals(new int[]{4, 11}, SinglyList.toArray(merge.mergeNodes(SinglyList.build(new int[]{0, 3, 1, 0, 4, 5, 2, 0}))));
        assertArrayEquals(new int[]{1, 3, 4}, SinglyList.toArray(merge.mergeNodes(SinglyList.build(new int[]{0, 1, 0, 3, 0, 2, 2, 0}))));
    }

    @Test
    void theMergeProblemAgreesWithAnArrayWalk() {
        Random random = new Random(4104);
        for (int round = 0; round < 100; round++) {
            int runs = 1 + random.nextInt(4);
            List<Integer> values = new ArrayList<>();
            values.add(0);
            int[] expected = new int[runs];
            for (int r = 0; r < runs; r++) {
                int width = 1 + random.nextInt(3);
                int total = 0;
                for (int i = 0; i < width; i++) {
                    int v = 1 + random.nextInt(9);
                    values.add(v);
                    total += v;
                }
                expected[r] = total;
                values.add(0);
            }
            int[] raw = values.stream().mapToInt(Integer::intValue).toArray();
            assertArrayEquals(expected, SinglyList.toArray(new MergeZeros2181().mergeNodes(SinglyList.build(raw))));
        }
    }

    @Test
    void theRemoveProblemMatchesItsOfficialCases() {
        RemoveNodes2487 remove = new RemoveNodes2487();
        assertArrayEquals(new int[]{13, 8}, SinglyList.toArray(remove.removeNodes(SinglyList.build(new int[]{5, 2, 13, 3, 8}))));
        assertArrayEquals(new int[]{1, 1, 1, 1}, SinglyList.toArray(remove.removeNodes(SinglyList.build(new int[]{1, 1, 1, 1}))));
    }

    @Test
    void theRemoveProblemAgreesWithAScanToTheRight() {
        Random random = new Random(4105);
        for (int round = 0; round < 100; round++) {
            int n = 1 + random.nextInt(8);
            int[] values = new int[n];
            for (int i = 0; i < n; i++) {
                values[i] = 1 + random.nextInt(9);
            }
            List<Integer> expected = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                boolean greater = false;
                for (int j = i + 1; j < n; j++) {
                    if (values[j] > values[i]) {
                        greater = true;
                        break;
                    }
                }
                if (!greater) {
                    expected.add(values[i]);
                }
            }
            int[] want = expected.stream().mapToInt(Integer::intValue).toArray();
            assertArrayEquals(want, SinglyList.toArray(new RemoveNodes2487().removeNodes(SinglyList.build(values))));
        }
    }

    @Test
    void theSingleNodeCasesAnswer() {
        assertArrayEquals(new int[]{7}, SinglyList.toArray(new RemoveNodes2487().removeNodes(SinglyList.build(new int[]{7}))));
        assertArrayEquals(new int[]{5}, SinglyList.toArray(new MergeZeros2181().mergeNodes(SinglyList.build(new int[]{0, 5, 0}))));
        assertEquals(0, SinglyList.toArray(new MergeZeros2181().mergeNodes(SinglyList.build(new int[]{0, 0}))).length);
    }
}
