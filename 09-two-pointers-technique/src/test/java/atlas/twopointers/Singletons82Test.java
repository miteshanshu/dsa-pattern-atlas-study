package atlas.twopointers;

import atlas.twopointers.adapters.dedup.ListNode;
import atlas.twopointers.adapters.dedup.Singletons82;
import java.util.*;
import org.junit.jupiter.api.Test;

class Singletons82Test {
  static long cases;
  static Singletons82 solution = new Singletons82();

  static void check(int[] a) {
    List<ListNode> nodes = new ArrayList<>();
    for (int x : a) nodes.add(new ListNode(x));
    for (int i = 1; i < nodes.size(); i++) nodes.get(i - 1).next = nodes.get(i);
    List<ListNode> expected = new ArrayList<>();
    TreeMap<Integer, Integer> counts = new TreeMap<>();
    for (int x : a) counts.merge(x, 1, Integer::sum);
    Set<Integer> seen = new HashSet<>();
    for (ListNode node : nodes) if (counts.get(node.val) == 1) expected.add(node);
    ListNode at = solution.deleteDuplicates(nodes.isEmpty() ? null : nodes.get(0));
    for (ListNode node : expected) {
      if (at != node) throw new AssertionError("wrong object or chain");
      at = at.next;
    }
    if (at != null) throw new AssertionError("extra node or cycle");
    for (int i = 0; i < a.length; i++)
      if (nodes.get(i).val != a[i]) throw new AssertionError("changed value");
    cases++;
  }

  static void gen(int[] a, int i, int low) {
    if (i == a.length) {
      check(a);
      return;
    }
    for (int x = low; x <= 2; x++) {
      a[i] = x;
      gen(a, i + 1, x);
    }
  }

  @Test
  void independentFrequencyOracleAndNodeIdentity() {
    for (int n = 0; n <= 12; n++) gen(new int[n], 0, -2);
    Random r = new Random(906);
    for (int q = 0; q < 30000; q++) {
      int[] a = new int[r.nextInt(301)];
      for (int i = 0; i < a.length; i++) a[i] = r.nextInt(201) - 100;
      Arrays.sort(a);
      check(a);
    }
    check(new int[] {1, 1, 2});
    check(new int[] {1, 1, 2, 3, 3});
    check(new int[] {1, 2, 3, 3, 4, 4, 5});
    check(new int[] {1, 1, 1, 2, 3});
    int[] a = new int[200000];
    for (int i = 0; i < a.length; i++) a[i] = i / 3;
    check(a);
    for (int i = 0; i < a.length; i++) a[i] = i;
    check(a);
    Arrays.fill(a, -1);
    check(a);
    System.out.println(
        "PASS "
            + cases
            + " independent frequency/first-object cases,30000 official-domain random"
            + " lists,max300,officialexamples,200000-node stress extension,retained"
            + " objectidentity/order/values/exactlinks and nulltermination");
  }
}
