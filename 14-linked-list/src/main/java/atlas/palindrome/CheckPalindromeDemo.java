package atlas.palindrome;

/** Runs the lesson chains through every route and prints what each route did. */
public final class CheckPalindromeDemo {
    public static void main(String[] args) {
        PalindromeChecker checker = new PalindromeChecker();
        PNode odd = PNodeList.of(1, 2, 3, 4, 3, 2, 1);
        System.out.println("odd chain " + PNodeList.text(odd));
        System.out.println("array route " + checker.byArray(odd) + " moves=" + checker.moves() + " comparisons=" + checker.comparisons());
        System.out.println("stack route " + checker.byStack(odd) + " moves=" + checker.moves() + " comparisons=" + checker.comparisons());
        System.out.println("half route " + checker.byReversedHalf(PNodeList.of(1, 2, 3, 4, 3, 2, 1)) + " moves=" + checker.moves() + " writes=" + checker.writes() + " comparisons=" + checker.comparisons());
        PNode even = PNodeList.of(1, 2, 3, 3, 2, 1);
        System.out.println("even chain " + PNodeList.text(even));
        System.out.println("half route " + checker.byReversedHalf(PNodeList.of(1, 2, 3, 3, 2, 1)) + " moves=" + checker.moves() + " writes=" + checker.writes() + " comparisons=" + checker.comparisons());
        System.out.println("half route without restore " + checker.byReversedHalf(PNodeList.of(1, 2, 3, 3, 2, 1), false) + " writes=" + checker.writes());
        System.out.println("broken chain half route " + checker.byReversedHalf(PNodeList.of(1, 2, 3, 4, 2, 1)) + " comparisons=" + checker.comparisons());
        PNode single = PNodeList.of(5);
        System.out.println("single node " + checker.byReversedHalf(single) + " moves=" + checker.moves() + " writes=" + checker.writes());
        PNode two = PNodeList.of(7, 7);
        System.out.println("two equal nodes " + checker.byReversedHalf(two) + " writes=" + checker.writes());
        PNode pair = PNodeList.of(7, 8);
        System.out.println("two different nodes " + checker.byReversedHalf(pair) + " comparisons=" + checker.comparisons());
        ReverseVowels345 vowels = new ReverseVowels345();
        System.out.println("345 example one " + vowels.reverseVowels("IceCreAm") + " swaps=" + vowels.swaps() + " steps=" + vowels.steps());
        System.out.println("345 example two " + vowels.reverseVowels("leetcode") + " swaps=" + vowels.swaps() + " steps=" + vowels.steps());
        System.out.println("345 no vowels " + vowels.reverseVowels("xyz") + " swaps=" + vowels.swaps() + " steps=" + vowels.steps());
        PalindromePartition131 parts = new PalindromePartition131();
        System.out.println("131 example one " + parts.partition("aab") + " checks=" + parts.checks());
        System.out.println("131 example two " + parts.partition("a") + " checks=" + parts.checks());
    }
}
