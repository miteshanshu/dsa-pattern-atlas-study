package atlas.complexity;

import java.util.List;

/** Judge-style method names backed by the independently tested topic implementations. */
public final class PracticeAdapters {
  private PracticeAdapters() {}

  public static int search(int[] nums, int target) {
    return SearchAndSortPatterns.binarySearch(nums, target);
  }

  public static boolean containsDuplicate(int[] nums) {
    return SearchAndSortPatterns.containsDuplicate(nums);
  }

  public static int[] sortArray(int[] nums) {
    SearchAndSortPatterns.heapSortInPlace(nums);
    return nums;
  }

  public static List<List<Integer>> subsets(int[] nums) {
    return EnumerationPatterns.subsets(nums);
  }

  public static List<List<Integer>> permute(int[] nums) {
    return EnumerationPatterns.permutations(nums);
  }

  public static final class MyQueue {
    private final AmortisedPatterns.TwoStackQueue queue = new AmortisedPatterns.TwoStackQueue();

    public void push(int value) {
      queue.add(value);
    }

    public int pop() {
      return queue.remove();
    }

    public int peek() {
      return queue.peek();
    }

    public boolean empty() {
      return queue.isEmpty();
    }
  }
}
