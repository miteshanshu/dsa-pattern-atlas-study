package atlas.reclist;

import java.util.Arrays;
import java.util.Random;

public final class RecursiveDemo {
    private RecursiveDemo() {
    }

    public static void main(String[] args) {
        RecursiveReverse a = RecursiveReverse.of(3, 1, 4, 1, 5);
        System.out.println("list A " + Arrays.toString(a.toArray()) + " size=" + a.size());
        a.resetCounters();
        System.out.println("reverse -> " + Arrays.toString(RecNodeArray.toArray(a.reverse())) + " calls=" + a.calls() + " writes=" + a.writes() + " depth=" + a.maxDepth());
        a.resetCounters();
        System.out.println("reverse again -> " + Arrays.toString(RecNodeArray.toArray(a.reverse())) + " calls=" + a.calls() + " writes=" + a.writes() + " depth=" + a.maxDepth());
        RecursiveReverse b = RecursiveReverse.of(3, 1, 4, 1, 5);
        b.resetCounters();
        System.out.println("accumulator -> " + Arrays.toString(RecNodeArray.toArray(b.reverseWithAccumulator())) + " calls=" + b.calls() + " writes=" + b.writes() + " depth=" + b.maxDepth());
        for (int k : new int[] {0, 1, 2, 5}) {
            RecursiveReverse c = RecursiveReverse.of(3, 1, 4, 1, 5);
            c.resetCounters();
            System.out.println("first k " + k + " -> " + Arrays.toString(RecNodeArray.toArray(c.reverseFirstK(k))) + " calls=" + c.calls() + " writes=" + c.writes() + " depth=" + c.maxDepth());
        }
        RecursiveReverse single = RecursiveReverse.of(7);
        single.resetCounters();
        System.out.println("single reverse -> " + Arrays.toString(RecNodeArray.toArray(single.reverse())) + " calls=" + single.calls() + " writes=" + single.writes() + " depth=" + single.maxDepth());
        RecursiveReverse empty = new RecursiveReverse();
        empty.resetCounters();
        System.out.println("empty reverse -> " + Arrays.toString(RecNodeArray.toArray(empty.reverse())) + " calls=" + empty.calls() + " writes=" + empty.writes() + " depth=" + empty.maxDepth());
        System.out.println("oracle agreement=" + oracleAgreement());
        System.out.println("2 -> " + Arrays.toString(RecNodeArray.toArray(AddTwoNumbers2.addTwoNumbers(RecNodeArray.of(2, 4, 3), RecNodeArray.of(5, 6, 4))))
                + " " + Arrays.toString(RecNodeArray.toArray(AddTwoNumbers2.addTwoNumbers(RecNodeArray.of(0), RecNodeArray.of(0))))
                + " " + Arrays.toString(RecNodeArray.toArray(AddTwoNumbers2.addTwoNumbers(RecNodeArray.of(9, 9, 9, 9, 9, 9, 9), RecNodeArray.of(9, 9, 9, 9)))));
        RecNode order = RecNodeArray.of(1, 2, 3, 4, 5);
        ReorderList143.reorderList(order);
        RecNode even = RecNodeArray.of(1, 2, 3, 4);
        ReorderList143.reorderList(even);
        RecNode one = RecNodeArray.of(9);
        ReorderList143.reorderList(one);
        System.out.println("143 -> " + Arrays.toString(RecNodeArray.toArray(order)) + " " + Arrays.toString(RecNodeArray.toArray(even)) + " " + Arrays.toString(RecNodeArray.toArray(one)));
        FlattenTree114.TreeNode tree = tree(1, 2, 5, 3, 4, null, 6);
        FlattenTree114.flatten(tree);
        System.out.println("114 -> " + Arrays.toString(chain(tree)));
    }

    private static FlattenTree114.TreeNode tree(Integer... values) {
        FlattenTree114.TreeNode[] nodes = new FlattenTree114.TreeNode[values.length];
        for (int i = 0; i < values.length; i++) {
            if (values[i] != null) nodes[i] = new FlattenTree114.TreeNode(values[i]);
        }
        int child = 1;
        for (int i = 0; i < values.length && child < values.length; i++) {
            if (nodes[i] == null) continue;
            if (child < values.length) nodes[i].left = nodes[child++];
            if (child < values.length) nodes[i].right = nodes[child++];
        }
        return nodes[0];
    }

    private static int[] chain(FlattenTree114.TreeNode root) {
        int count = 0;
        for (FlattenTree114.TreeNode node = root; node != null; node = node.right) count++;
        int[] out = new int[count];
        int i = 0;
        for (FlattenTree114.TreeNode node = root; node != null; node = node.right) out[i++] = node.value;
        return out;
    }

    private static int oracleAgreement() {
        Random random = new Random(1408);
        int families = 0;
        for (int family = 0; family < 5; family++) {
            for (int round = 0; round < 200; round++) {
                int length = random.nextInt(9);
                int[] values = new int[length];
                for (int i = 0; i < length; i++) values[i] = random.nextInt(20);
                if (!Arrays.equals(RevExpected(values), RecNodeArray.toArray(RecursiveReverse.of(values).reverse()))) return -1;
                if (!Arrays.equals(RevExpected(values), RecNodeArray.toArray(RecursiveReverse.of(values).reverseWithAccumulator()))) return -1;
                int k = random.nextInt(length + 3);
                if (!Arrays.equals(RecursiveOracle.reversedFirstK(values, k), RecNodeArray.toArray(RecursiveReverse.of(values).reverseFirstK(k)))) return -1;
                int[] other = new int[random.nextInt(5)];
                for (int i = 0; i < other.length; i++) other[i] = random.nextInt(10);
                int[] first = values.length == 0 ? new int[] {0} : values;
                int[] second = other.length == 0 ? new int[] {0} : other;
                if (!Arrays.equals(RecursiveOracle.added(first, second),
                        RecNodeArray.toArray(AddTwoNumbers2.addTwoNumbers(RecNodeArray.of(first), RecNodeArray.of(second))))) return -1;
                RecNode reordered = RecNodeArray.of(values);
                ReorderList143.reorderList(reordered);
                if (!Arrays.equals(reorderedExpected(values), RecNodeArray.toArray(reordered))) return -1;
                FlattenTree114.TreeNode root = smallTree(values);
                int[] before = preorder(root);
                FlattenTree114.flatten(root);
                if (!Arrays.equals(before, chain(root))) return -1;
            }
            families++;
        }
        return families;
    }

    private static int[] RevExpected(int[] values) {
        return RecursiveOracle.reversed(values);
    }

    private static int[] reorderedExpected(int[] values) {
        int[] out = new int[values.length];
        int left = 0;
        int right = values.length - 1;
        int i = 0;
        while (left <= right) {
            out[i++] = values[left++];
            if (left <= right) out[i++] = values[right--];
        }
        return out;
    }

    private static FlattenTree114.TreeNode smallTree(int[] values) {
        FlattenTree114.TreeNode root = null;
        for (int i = values.length - 1; i >= 0; i--) {
            FlattenTree114.TreeNode node = new FlattenTree114.TreeNode(values[i]);
            node.left = root;
            root = node;
        }
        return root;
    }

    private static int[] preorder(FlattenTree114.TreeNode node) {
        int[] out = new int[size(node)];
        int[] at = {0};
        fill(node, out, at);
        return out;
    }

    private static int size(FlattenTree114.TreeNode node) {
        if (node == null) return 0;
        return 1 + size(node.left) + size(node.right);
    }

    private static void fill(FlattenTree114.TreeNode node, int[] out, int[] at) {
        if (node == null) return;
        out[at[0]++] = node.value;
        fill(node.left, out, at);
        fill(node.right, out, at);
    }
}
