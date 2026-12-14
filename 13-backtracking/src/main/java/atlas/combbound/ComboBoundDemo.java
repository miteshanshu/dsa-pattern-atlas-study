package atlas.combbound;

import java.util.List;

/** Prints the fifth chapter's sixth lesson numbers and the official examples of problems 728, 1286 and 301. */
public final class ComboBoundDemo {
    private ComboBoundDemo() { }

    /** Runs the demo. */
    public static void main(String[] args) {
        CombinationSumIII.Result plain = CombinationSumIII.bySubsets(3, 7);
        CombinationSumIII.Result bounded = CombinationSumIII.pruned(3, 7);
        System.out.println("lesson k=3 n=7 subsets=" + plain.combinations().size() + " pruned=" + bounded.combinations().size());
        System.out.println("lesson k=3 n=7 order " + bounded.combinations());
        System.out.println("lesson k=3 n=7 calls=" + bounded.calls() + " depth=" + bounded.depth());
        System.out.println("lesson k=3 n=9 answers " + CombinationSumIII.pruned(3, 9).combinations());
        System.out.println("lesson countPruned(3,9)=" + CombinationSumIII.countPruned(3, 9));
        System.out.println("lesson countPruned(9,45)=" + CombinationSumIII.countPruned(9, 45));
        System.out.println("lesson countPruned(4,1)=" + CombinationSumIII.countPruned(4, 1));
        System.out.println("lesson trace k=3 n=7 " + String.join(" | ", CombinationSumIII.trace(3, 7)));
        System.out.println("728 example1 " + SelfDividing.selfDividingNumbers(1, 22));
        System.out.println("728 example2 " + SelfDividing.selfDividingNumbers(47, 85));
        CombinationIterator iterator = new CombinationIterator("abc", 2);
        StringBuilder order = new StringBuilder();
        while (iterator.hasNext()) {
            order.append(order.length() == 0 ? "" : ", ").append(iterator.next());
        }
        System.out.println("1286 example1 order [" + order + "] size=" + iterator.size());
        List<String> first = InvalidParens.removeInvalidParentheses("()())()");
        System.out.println("301 example1 " + first + " removals=" + InvalidParens.minimumRemovals("()())()"));
        System.out.println("301 example2 " + InvalidParens.removeInvalidParentheses("(a)())()"));
        List<String> empty = InvalidParens.removeInvalidParentheses(")(");
        System.out.println("301 example3 size=" + empty.size() + " text=\"" + (empty.isEmpty() ? "" : empty.get(0)) + "\"");
    }
}
