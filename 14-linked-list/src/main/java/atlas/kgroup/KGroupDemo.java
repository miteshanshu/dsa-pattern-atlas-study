package atlas.kgroup;

import java.util.Arrays;

/** Prints the k group lesson's measured numbers and the official examples of its two problems. */
public final class KGroupDemo {
    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5, 6, 7, 8};
        KGroupReverser reversal = new KGroupReverser();
        KNode out = reversal.byReversal(KNodeList.of(values), 3);
        System.out.println("eight nodes, k three " + KNodeList.text(KNodeList.of(values)));
        System.out.println("reversal route " + KNodeList.text(out) + " moves=" + reversal.moves() + " writes=" + reversal.writes() + " groups=" + reversal.groups());
        KGroupReverser stack = new KGroupReverser();
        KNode stacked = stack.byStack(KNodeList.of(values), 3);
        System.out.println("stack route " + KNodeList.text(stacked) + " moves=" + stack.moves() + " writes=" + stack.writes() + " groups=" + stack.groups());
        KGroupReverser recursion = new KGroupReverser();
        KNode recursed = recursion.byRecursion(KNodeList.of(values), 3);
        System.out.println("recursion route " + KNodeList.text(recursed) + " moves=" + recursion.moves() + " writes=" + recursion.writes() + " groups=" + recursion.groups());
        KGroupReverser exact = new KGroupReverser();
        System.out.println("eight nodes, k two " + KNodeList.text(exact.byReversal(KNodeList.of(values), 2)) + " moves=" + exact.moves() + " writes=" + exact.writes() + " groups=" + exact.groups());
        KGroupReverser whole = new KGroupReverser();
        System.out.println("eight nodes, k eight " + KNodeList.text(whole.byReversal(KNodeList.of(values), 8)) + " moves=" + whole.moves() + " writes=" + whole.writes() + " groups=" + whole.groups());
        KGroupReverser shortTail = new KGroupReverser();
        System.out.println("five nodes, k three " + KNodeList.text(shortTail.byReversal(KNodeList.of(1, 2, 3, 4, 5), 3)) + " moves=" + shortTail.moves() + " writes=" + shortTail.writes() + " groups=" + shortTail.groups());
        KGroupReverser one = new KGroupReverser();
        System.out.println("k one " + KNodeList.text(one.byReversal(KNodeList.of(values), 1)) + " moves=" + one.moves() + " writes=" + one.writes() + " groups=" + one.groups());
        KGroupReverser single = new KGroupReverser();
        System.out.println("single node " + KNodeList.text(single.byReversal(KNodeList.of(9), 3)) + " moves=" + single.moves() + " writes=" + single.writes());
        ReverseOnlyLetters917 letters = new ReverseOnlyLetters917();
        System.out.println("917 example one " + letters.reverseOnlyLetters("ab-cd") + " swaps=" + letters.swaps());
        System.out.println("917 example two " + letters.reverseOnlyLetters("a-bC-dEf-ghIj"));
        System.out.println("917 example three " + letters.reverseOnlyLetters("Test1ng-Leet=code-Q!"));
        ShuffleString1528 shuffle = new ShuffleString1528();
        System.out.println("1528 example one " + shuffle.restoreString("codeleet", new int[] {4, 5, 6, 7, 0, 2, 1, 3}));
        System.out.println("1528 example two " + shuffle.restoreString("abc", new int[] {0, 1, 2}));
        System.out.println("1528 order " + Arrays.toString(new int[] {4, 5, 6, 7, 0, 2, 1, 3}));
    }
}
