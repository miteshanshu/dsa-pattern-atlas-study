package atlas.twopointers;
import atlas.twopointers.ReachableCycle.Node;
public final class MidpointQueryDemo {
  private MidpointQueryDemo() { }
  public static void main(String[] args) {
    Node[] nodes = new Node[6];
    for (int i = 0; i < nodes.length; i++) nodes[i] = new Node(7);
    for (int i = 1; i < nodes.length; i++) nodes[i-1].next = nodes[i];
    for (var bias : MidpointQuery.Bias.values()) {
      var trace = MidpointQuery.trace(nodes[0], bias);
      int index = 0; while (nodes[index] != trace.result()) index++;
      System.out.println(bias + " index=" + index + " value=" + trace.result().value);
      System.out.println(trace.steps());
    }
    System.out.println("empty=" + MidpointQuery.bySpeed(null, MidpointQuery.Bias.UPPER));
  }
}
