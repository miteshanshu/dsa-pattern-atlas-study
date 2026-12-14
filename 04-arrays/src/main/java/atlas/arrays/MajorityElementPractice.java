package atlas.arrays;

/** Official 169 guarantees a strict majority. These wrappers reject a missing answer. */
public final class MajorityElementPractice {
  private MajorityElementPractice() {}

  public static int byRescanning(int[] values) {
    return MajorityVotes.byRescanning(values)
        .orElseThrow(() -> new IllegalArgumentException("no strict majority"));
  }

  public static int byFrequency(int[] values) {
    return MajorityVotes.byFrequency(values)
        .orElseThrow(() -> new IllegalArgumentException("no strict majority"));
  }

  public static int majorityElement(int[] values) {
    return MajorityVotes.byVoting(values)
        .orElseThrow(() -> new IllegalArgumentException("no strict majority"));
  }
}
