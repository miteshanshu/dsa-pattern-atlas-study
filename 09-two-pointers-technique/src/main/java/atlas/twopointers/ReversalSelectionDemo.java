package atlas.twopointers;
import java.util.Arrays;
public class ReversalSelectionDemo {
    public static void main(String[] args) {
        int[] input = {9,2,7,4,5};
        int[] copied = ReversalSelection.copiedBlocks(input, 3);
        System.out.println("original: " + Arrays.toString(input));
        System.out.println("reverse 3, skip 3: " + Arrays.toString(copied));
        ReversalSelection.reverseBlocks(input, 3);
        System.out.println("same object now: " + Arrays.toString(input));
        System.out.println("541: " + ReversalSelection.reverseUnitBlocks("abcdefg", 2));
        System.out.println("huge k: " + ReversalSelection.reverseUnitBlocks("abcd", Integer.MAX_VALUE));
        char[] words = "  red   blue ".toCharArray();
        int length = ReversalSelection.wordsInPlace(words);
        System.out.println("words prefix: " + new String(words,0,length) + "; length " + length);
        System.out.println("backward words: " + ReversalSelection.wordsByBackwardScan("  red   blue "));
    }
}
