package atlas.twopointers;

import atlas.twopointers.adapters.shared160.ListNode;
import atlas.twopointers.adapters.shared160.Shared160;
import java.util.IdentityHashMap;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SharedNodePracticeTest {
    private static ListNode prefix(int n, ListNode suffix, Random random) {
        while (n-- > 0) { ListNode node = new ListNode(random.nextInt()); node.next = suffix; suffix = node; }
        return suffix;
    }
    private static void check(int a, int b, int c, Random random) {
        ListNode shared = prefix(c, null, random);
        ListNode headA = prefix(a, shared, random), headB = prefix(b, shared, random);
        var before = new IdentityHashMap<ListNode, ListNode>();
        for (ListNode h : new ListNode[]{headA, headB})
            for (ListNode p = h; p != null && !before.containsKey(p); p = p.next) before.put(p, p.next);
        assertSame(shared, new Shared160().getIntersectionNode(headA, headB));
        assertSame(shared, new Shared160().getIntersectionNode(headB, headA));
        before.forEach((node, next) -> assertSame(next, node.next));
    }
    @Test void nativeExhaustiveAndSeededInputsKeepTheExactSharedReference() {
        Random random = new Random(160_918);
        for (int a = 0; a <= 15; a++)
            for (int b = 0; b <= 15; b++)
                for (int c = 0; c <= 10; c++) check(a, b, c, random);
        for (int i = 0; i < 5000; i++) check(random.nextInt(100), random.nextInt(100), random.nextInt(100), random);
    }
    @Test void officialExampleShapesAndLongUnequalDisjointInputs() {
        Random random = new Random(918_160);
        check(2, 3, 3, random); check(3, 1, 2, random); check(3, 2, 0, random);
        check(30000, 29999, 0, random); check(1, 29999, 1, random);
    }
}
