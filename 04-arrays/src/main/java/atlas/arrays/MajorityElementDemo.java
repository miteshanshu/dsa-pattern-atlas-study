package atlas.arrays;

public final class MajorityElementDemo {
  private MajorityElementDemo() {}

  public static void main(String[] args) {
    int[] majority = {2, 2, 1, 1, 1, 2, 2};
    System.out.println(MajorityVotes.byRescanning(majority).orElseThrow());
    System.out.println(MajorityVotes.byFrequency(majority).orElseThrow());
    System.out.println(MajorityVotes.byVoting(majority).orElseThrow());
    System.out.println(MajorityVotes.byVoting(new int[] {1, 2, 3}).isPresent());
    System.out.println(MajorityVotes.byVoting(new int[] {0, -1, 0}).orElseThrow());
    System.out.println(ThirdMajorities.majorityElement(new int[] {1, 2}));
    System.out.println(ThirdMajorities.majorityElement(new int[] {1, 2, 3}));
    System.out.println(ThirdMajorities.majorityElement(new int[] {2, 1, 2, 1, 2, 1, 3}));
  }
}
