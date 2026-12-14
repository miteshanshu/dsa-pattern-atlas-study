package atlas.ilist;

public final class MergeInBetween1669 {
    private MergeInBetween1669() {
    }

    public static InsNode merge(InsNode list1, int a, int b, InsNode list2) {
        InsNode before = list1;
        for (int i = 0; i < a - 1; i++) before = before.next;
        InsNode after = before;
        for (int i = 0; i < b - a + 2; i++) after = after.next;
        before.next = list2;
        if (list2 == null) return list1;
        InsNode last = list2;
        while (last.next != null) last = last.next;
        last.next = after;
        return list1;
    }
}
