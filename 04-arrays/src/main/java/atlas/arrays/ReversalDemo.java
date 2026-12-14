package atlas.arrays;

import java.util.Arrays;

public final class ReversalDemo {
  private ReversalDemo() {}

  public static void main(String[] args) {
    int[] values = {9, 2, 7, 4, 5};
    int[] fresh = ArrayReversal.reversedCopy(values);
    System.out.println("fresh whole reversal = " + Arrays.toString(fresh));
    System.out.println("original remains = " + Arrays.toString(values));
    System.out.println("fresh object = " + (fresh != values));
    System.out.println(
        "only reversed range = " + Arrays.toString(ArrayReversal.copyReversedRange(values, 1, 4)));
    int[] alias = values;
    ArrayReversal.reverseRangeInPlace(values, 1, 4);
    System.out.println("alias sees range writes = " + Arrays.toString(alias));
    ArrayReversal.reverseRangeInPlace(values, 1, 4);
    System.out.println("same reversal twice = " + Arrays.toString(values));
    ArrayReversal.reverseInPlace(values);
    System.out.println("caller-visible whole reversal = " + Arrays.toString(values));
    char[] hello = {'h', 'e', 'l', 'l', 'o'};
    ReverseStringPractice.reverseString(hello);
    System.out.println("constant-workspace char reversal = " + Arrays.toString(hello));
    char[] capitals = {'H', 'a', 'n', 'n', 'a', 'h'};
    ReverseStringPractice.byBuffer(capitals);
    System.out.println("buffer baseline = " + Arrays.toString(capitals));
    String word = "abcdefd";
    System.out.println(
        "first matching prefix = " + PrefixReversalPractice.reversePrefix(word, 'd'));
    System.out.println(
        "direct mapped prefix = " + PrefixReversalPractice.byDirectMapping(word, 'd'));
    System.out.println("immutable original = " + word);
    System.out.println(
        "first match already at zero = " + PrefixReversalPractice.reversePrefix("abac", 'a'));
    System.out.println("absent match = " + PrefixReversalPractice.reversePrefix("abcd", 'z'));
  }
}
