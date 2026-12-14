package atlas.reorder;

import java.util.Arrays;

/** Prints the reorder lesson's measured numbers and the official examples of its two problems. */
public final class ReorderDemo {
    public static void main(String[] args) {
        int[] odd = {1, 2, 3, 4, 5};
        Reorderer splitter = new Reorderer();
        RNode result = splitter.bySplitting(RNodeList.of(odd));
        System.out.println("odd chain " + RNodeList.text(RNodeList.of(odd)));
        System.out.println("split route " + RNodeList.text(result) + " moves=" + splitter.moves() + " writes=" + splitter.writes());
        Reorderer copier = new Reorderer();
        RNode copied = copier.byArray(RNodeList.of(odd));
        System.out.println("array route " + RNodeList.text(copied) + " moves=" + copier.moves() + " writes=" + copier.writes());
        Reorderer stacker = new Reorderer();
        RNode stacked = stacker.byStack(RNodeList.of(odd));
        System.out.println("stack route " + RNodeList.text(stacked) + " moves=" + stacker.moves() + " writes=" + stacker.writes());
        int[] even = {1, 2, 3, 4};
        Reorderer evenSplit = new Reorderer();
        System.out.println("even chain " + RNodeList.text(evenSplit.bySplitting(RNodeList.of(even))) + " moves=" + evenSplit.moves() + " writes=" + evenSplit.writes());
        Reorderer evenStack = new Reorderer();
        System.out.println("even stack " + RNodeList.text(evenStack.byStack(RNodeList.of(even))) + " moves=" + evenStack.moves() + " writes=" + evenStack.writes());
        Reorderer single = new Reorderer();
        System.out.println("single node " + RNodeList.text(single.bySplitting(RNodeList.of(7))) + " moves=" + single.moves() + " writes=" + single.writes());
        Reorderer two = new Reorderer();
        System.out.println("two nodes " + RNodeList.text(two.bySplitting(RNodeList.of(1, 2))) + " moves=" + two.moves() + " writes=" + two.writes());
        Reorderer empty = new Reorderer();
        System.out.println("empty " + RNodeList.text(empty.bySplitting(null)) + " moves=" + empty.moves() + " writes=" + empty.writes());
        Shuffle1470 shuffle = new Shuffle1470();
        System.out.println("1470 example one " + Arrays.toString(shuffle.shuffle(new int[] {2, 5, 1, 3, 4, 7}, 3)));
        System.out.println("1470 example two " + Arrays.toString(shuffle.shuffle(new int[] {1, 2, 3, 4, 4, 3, 2, 1}, 4)));
        System.out.println("1470 example three " + Arrays.toString(shuffle.shuffle(new int[] {1, 1, 2, 2}, 2)));
        ReverseWords557 words = new ReverseWords557();
        System.out.println("557 example one " + words.reverseWords("Let's take LeetCode contest"));
        System.out.println("557 example two " + words.reverseWords("Mr Ding"));
    }
}
