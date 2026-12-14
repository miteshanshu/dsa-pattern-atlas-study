package atlas.twopointers;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class MidpointPracticeTest {
  @Test void middleOfficialExamplesAndEverySmallLength() {
    var solver=new atlas.twopointers.adapters.p876.Middle876();
    for(int n=1;n<=100;n++) {
      var a=new atlas.twopointers.adapters.p876.ListNode[n];
      for(int i=0;i<n;i++)a[i]=new atlas.twopointers.adapters.p876.ListNode(i+1);
      for(int i=1;i<n;i++)a[i-1].next=a[i];
      assertSame(a[n/2],solver.middleNode(a[0]));
      for(int i=0;i<n;i++)assertSame(i+1<n?a[i+1]:null,a[i].next);
    }
  }
  @Test void deletionUsesSecondMiddleAndPreservesAllOtherIdentities() {
    var solver=new atlas.twopointers.adapters.p2095.Splice2095();
    Random random=new Random(2095);
    for(int n=1;n<=1000;n++) {
      var a=new atlas.twopointers.adapters.p2095.ListNode[n];
      for(int i=0;i<n;i++)a[i]=new atlas.twopointers.adapters.p2095.ListNode(random.nextInt());
      for(int i=1;i<n;i++)a[i-1].next=a[i];
      var p=solver.deleteMiddle(a[0]);
      for(int i=0;i<n;i++)if(i!=n/2){assertSame(a[i],p);p=p.next;}
      assertNull(p);assertNull(a[n/2].next);
    }
  }
  private static void sorted(int[]values) {
    var a=new atlas.twopointers.adapters.p148.ListNode[values.length];
    for(int i=0;i<a.length;i++)a[i]=new atlas.twopointers.adapters.p148.ListNode(values[i]);
    for(int i=1;i<a.length;i++)a[i-1].next=a[i];
    List<atlas.twopointers.adapters.p148.ListNode>expected=new ArrayList<>(List.of(a));
    expected.sort(java.util.Comparator.comparingInt(x->x.val));
    var p=new atlas.twopointers.adapters.p148.Split148().sortList(a.length==0?null:a[0]);
    for(var node:expected){assertSame(node,p);p=p.next;}
    assertNull(p);for(int i=0;i<a.length;i++)assertEquals(values[i],a[i].val);
  }
  @Test void sortOfficialExamplesAndStableDuplicateNodeOrder() {
    sorted(new int[]{4,2,1,3});sorted(new int[]{-1,5,3,4,0});sorted(new int[0]);
    sorted(new int[]{2,1,2,1,2});sorted(new int[]{Integer.MAX_VALUE,Integer.MIN_VALUE});
  }
  @Test void exhaustiveSmallSortAndSeededLargerModels() {
    for(int n=0,total=1;n<=8;n++,total*=3)for(int code=0;code<total;code++) {
      int[]a=new int[n];for(int i=0,x=code;i<n;i++,x/=3)a[i]=x%3-1;sorted(a);
    }
    Random random=new Random(148917);
    for(int t=0;t<2000;t++)sorted(random.ints(random.nextInt(300),-20,21).toArray());
  }
  @Test void fiftyThousandNodesSplitIntoStrictlySmallerSubproblems() {
    int[]a=new int[50000];for(int i=0;i<a.length;i++)a[i]=a.length-i;sorted(a);
  }
}
