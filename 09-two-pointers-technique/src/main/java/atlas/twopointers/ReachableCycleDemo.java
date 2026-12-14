package atlas.twopointers;

public final class ReachableCycleDemo {
  private ReachableCycleDemo() {}
  public static void main(String[] args) {
    ReachableCycle.Node[] nodes = new ReachableCycle.Node[5];
    for (int i = 0; i < nodes.length; i++) nodes[i] = new ReachableCycle.Node(7);
    for (int i = 1; i < nodes.length; i++) nodes[i - 1].next = nodes[i];
    nodes[4].next = nodes[2];
    ReachableCycle.Shape shape = ReachableCycle.analyze(nodes[0]);
    System.out.println("entry is node 2: " + (shape.entry() == nodes[2]));
    System.out.println("prefix=" + shape.prefixLength() + ", cycle=" + shape.cycleLength()
        + ", distinct=" + shape.distinctReachable());
    nodes[4].next = null;
    shape = ReachableCycle.analyze(nodes[0]);
    System.out.println("same payloads, acyclic=" + !shape.cyclic() + ", length=" + shape.prefixLength());
    System.out.println("all-component longest=" + SuccessorCycles.longest(new int[] {3, 3, 4, 2, 3}));
  }
}
