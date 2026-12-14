package atlas.twopointers;
import atlas.twopointers.ReachableCycle.Node;
import atlas.twopointers.MidpointQuery.Bias;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class MidpointQueryTest {
  private static Node[] chain(int n, Random random) {
    Node[] a = new Node[n];
    for (int i=0;i<n;i++) a[i]=new Node(random.nextInt());
    for (int i=1;i<n;i++) a[i-1].next=a[i];
    return a;
  }
  private static void check(Node[] a) {
    Node head=a.length==0?null:a[0];
    for (Bias bias:Bias.values()) {
      int index=a.length==0?-1:bias==Bias.LOWER?(a.length-1)/2:a.length/2;
      Node expected=index<0?null:a[index];
      assertSame(expected,MidpointQuery.byLength(head,bias));
      assertSame(expected,MidpointQuery.bySpeed(head,bias));
      var trace=MidpointQuery.trace(head,bias);
      assertSame(expected,trace.result());
      assertEquals(index<0?0:index+1,trace.steps().size());
      for(int r=0;r<trace.steps().size();r++) {
        long fast=2L*r+(bias==Bias.LOWER?1:0);
        assertEquals(new MidpointQuery.Step(r,r,fast>=a.length?-1:fast),trace.steps().get(r));
      }
      assertThrows(UnsupportedOperationException.class,()->trace.steps().clear());
    }
    for(int i=0;i<a.length;i++) assertSame(i+1<a.length?a[i+1]:null,a[i].next);
  }
  @Test void everyLengthAndBothParityConventionsWithReferenceIdentity() {
    Random random=new Random(917);
    for(int n=0;n<=2000;n++) check(chain(n,random));
    Node[] same=new Node[6];for(int i=0;i<6;i++)same[i]=new Node(7);
    for(int i=1;i<6;i++)same[i-1].next=same[i];check(same);
    assertNotSame(MidpointQuery.bySpeed(same[0],Bias.LOWER),MidpointQuery.bySpeed(same[0],Bias.UPPER));
  }
  @Test void arbitrarySubchainHeadsAndFullSignedPayloadsNeverMatter() {
    Random random=new Random(9172026);
    for(int t=0;t<1000;t++) {
      Node[] a=chain(random.nextInt(300),random);
      int from=random.nextInt(a.length+1);
      check(java.util.Arrays.copyOfRange(a,from,a.length));
    }
  }
  @Test void rejectsEverySmallCycleBeforeReturningOrWriting() {
    Random random=new Random(9172);
    for(int n=1;n<=60;n++)for(int entry=0;entry<n;entry++) {
      Node[]a=chain(n,random);a[n-1].next=a[entry];
      for(Bias b:Bias.values()) {
        assertThrows(IllegalArgumentException.class,()->MidpointQuery.bySpeed(a[0],b));
        assertThrows(IllegalArgumentException.class,()->MidpointQuery.byLength(a[0],b));
        assertThrows(IllegalArgumentException.class,()->MidpointQuery.trace(a[0],b));
      }
      for(int i=0;i<n;i++)assertSame(i+1<n?a[i+1]:a[entry],a[i].next);
    }
  }
  @Test void nullBiasAndDetachedTraceContainer() {
    assertThrows(NullPointerException.class,()->MidpointQuery.bySpeed(null,null));
    assertThrows(NullPointerException.class,()->MidpointQuery.byLength(null,null));
    assertThrows(NullPointerException.class,()->MidpointQuery.trace(null,null));
    List<MidpointQuery.Step>list=new ArrayList<>();list.add(new MidpointQuery.Step(0,0,0));
    var trace=new MidpointQuery.Trace(null,list);list.clear();assertEquals(1,trace.steps().size());
  }
  @Test void longChainNoRecursionInQueries() {
    Node[]a=chain(100000,new Random(9));
    assertSame(a[49999],MidpointQuery.bySpeed(a[0],Bias.LOWER));
    assertSame(a[50000],MidpointQuery.bySpeed(a[0],Bias.UPPER));
  }
}
