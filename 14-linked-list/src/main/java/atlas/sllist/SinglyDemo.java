package atlas.sllist;

import java.util.Arrays;

/** Prints the lesson's counters on three lists and the official examples of problems 237, 2181 and 2487. */
public final class SinglyDemo {
    public static void main(String[] args) {
        show("A", new int[]{3, 1, 4, 1, 5});
        show("B", new int[]{2, 7});
        show("C", new int[]{});
        int agreements = 0;
        int[][] cases = {{3, 1, 4, 1, 5}, {2, 7}, {}, {9}, {1, 1, 1}, {5, 4, 3, 2, 1}};
        for (int[] values : cases) {
            if (matches(values)) {
                agreements++;
            }
        }
        System.out.println("oracle agreement=" + agreements);

        ListNode four = new ListNode(4, new ListNode(5, new ListNode(1, new ListNode(9))));
        new DeleteNode237().deleteNode(four.next);
        System.out.println("237 -> " + Arrays.toString(SinglyList.toArray(four)));
        MergeZeros2181 zeros = new MergeZeros2181();
        System.out.println("2181 -> " + Arrays.toString(SinglyList.toArray(zeros.mergeNodes(SinglyList.build(new int[]{0, 3, 1, 0, 4, 5, 2, 0}))))
                + " " + Arrays.toString(SinglyList.toArray(zeros.mergeNodes(SinglyList.build(new int[]{0, 1, 0, 3, 0, 2, 2, 0})))));
        RemoveNodes2487 remove = new RemoveNodes2487();
        System.out.println("2487 -> " + Arrays.toString(SinglyList.toArray(remove.removeNodes(SinglyList.build(new int[]{5, 2, 13, 3, 8}))))
                + " " + Arrays.toString(SinglyList.toArray(remove.removeNodes(SinglyList.build(new int[]{1, 1, 1, 1})))));
    }

    private static void show(String name, int[] values) {
        SinglyList list = new SinglyList();
        System.out.println("list " + name + " " + Arrays.toString(values) + " size=" + list.size(SinglyList.build(values)) + " steps=" + list.steps());
        System.out.println("list " + name + " sum=" + list.sum(SinglyList.build(values)) + " steps=" + list.steps());
        System.out.println("list " + name + " prepend 9 -> " + Arrays.toString(SinglyList.toArray(list.prepend(SinglyList.build(values), 9))) + " writes=" + list.writes());
        System.out.println("list " + name + " append 6 -> " + Arrays.toString(SinglyList.toArray(list.append(SinglyList.build(values), 6))) + " steps=" + list.steps() + " writes=" + list.writes());
        ListNode head = SinglyList.build(values);
        ListNode fresh = list.insertAfter(head, 8);
        System.out.println("list " + name + " insert 8 after head -> " + Arrays.toString(SinglyList.toArray(head)) + " saves=" + list.saves() + " writes=" + list.writes());
        if (fresh == null) {
            System.out.println("list " + name + " insert refused a null node");
        }
        System.out.println("list " + name + " remove 1 -> " + Arrays.toString(SinglyList.toArray(list.removeValue(SinglyList.build(values), 1))) + " steps=" + list.steps() + " writes=" + list.writes());
        System.out.println("list " + name + " reverse -> " + Arrays.toString(SinglyList.toArray(list.reverse(SinglyList.build(values)))) + " steps=" + list.steps() + " saves=" + list.saves() + " writes=" + list.writes());
    }

    private static boolean matches(int[] values) {
        SinglyList list = new SinglyList();
        boolean same = list.size(SinglyList.build(values)) == values.length
                && list.sum(SinglyList.build(values)) == ListOracle.sum(values)
                && Arrays.equals(SinglyList.toArray(list.prepend(SinglyList.build(values), 9)), ListOracle.prepend(values, 9))
                && Arrays.equals(SinglyList.toArray(list.append(SinglyList.build(values), 6)), ListOracle.append(values, 6))
                && Arrays.equals(SinglyList.toArray(list.removeValue(SinglyList.build(values), 1)), ListOracle.removeValue(values, 1))
                && Arrays.equals(SinglyList.toArray(list.reverse(SinglyList.build(values))), ListOracle.reverse(values));
        if (values.length > 0) {
            ListNode head = SinglyList.build(values);
            list.insertAfter(head, 8);
            same = same && Arrays.equals(SinglyList.toArray(head), ListOracle.insertAfter(values, 0, 8));
        }
        return same;
    }
}
