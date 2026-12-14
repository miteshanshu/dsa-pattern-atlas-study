package atlas.choices;

import atlas.trees.TreeBuild;

/** Prints actual results of the decision tree class and the official examples of the practice problems. */
public final class ChoicesDemo {
    private ChoicesDemo() { }

    public static void main(String[] args) {
        System.out.println("lesson abc n=3 no repeat=" + DecisionTree.words("abc", 3, true) + " calls=" + DecisionTree.callsByRunning("abc", 3, true));
        System.out.println("lesson abc n=2 free=" + DecisionTree.words("abc", 2, false) + " calls=" + DecisionTree.callsByRunning("abc", 2, false));
        System.out.println("lesson abc n=3 free count=" + DecisionTree.words("abc", 3, false).size() + " calls=" + DecisionTree.callsByRunning("abc", 3, false));
        System.out.println("lesson ab n=0 count=" + DecisionTree.words("ab", 0, false).size() + " calls=" + DecisionTree.callsByRunning("ab", 0, false));
        System.out.println("257 example1 answer=" + new BinaryTreePaths().binaryTreePaths(TreeBuild.fromLevelOrder(1, 2, 3, null, 5)));
        System.out.println("257 example2 answer=" + new BinaryTreePaths().binaryTreePaths(TreeBuild.fromLevelOrder(1)));
        LetterCombinations l = new LetterCombinations();
        System.out.println("17 example1 answer=" + l.letterCombinations("23"));
        System.out.println("17 example2 answer=" + l.letterCombinations("2"));
        System.out.println("17 digits 7 and 9 count=" + l.letterCombinations("79").size());
        ExpressionAddOperators e = new ExpressionAddOperators();
        System.out.println("282 example1 answer=" + e.addOperators("123", 6));
        System.out.println("282 example2 answer=" + e.addOperators("232", 8));
        System.out.println("282 example3 answer=" + e.addOperators("3456237490", 9191));
        System.out.println("282 zeros answer=" + e.addOperators("105", 5) + " " + e.addOperators("00", 0));
    }
}
