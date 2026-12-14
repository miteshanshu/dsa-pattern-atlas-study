package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.*;
import atlas.sorting.adapters.multiway23.ListNode;
import static org.junit.jupiter.api.Assertions.*;

class MultiwayNativeTest {
    @Test void backwardMergeExamplesAndRandomPrefixes() {
        var solution=new atlas.sorting.adapters.multiway88.Solution(); Random random=new Random(88);
        for(int t=0;t<8000;t++) {
            int m=random.nextInt(25),n=random.nextInt(25);
            int[] a=new int[m+n],b=new int[n];
            for(int i=0;i<m;i++)a[i]=random.nextInt(21)-10;
            for(int i=0;i<n;i++)b[i]=random.nextInt(21)-10;
            Arrays.sort(a,0,m);Arrays.sort(b); int[] oldB=b.clone();
            int[] expected=new int[m+n];System.arraycopy(a,0,expected,0,m);System.arraycopy(b,0,expected,m,n);Arrays.sort(expected);
            solution.merge(a,m,b,n);assertArrayEquals(expected,a);assertArrayEquals(oldB,b);
        }
        int[] a={1,2,3,0,0,0};solution.merge(a,3,new int[]{2,5,6},3);assertArrayEquals(new int[]{1,2,2,3,5,6},a);
    }
    @Test void pairRowsMatchFullProductWithDeterministicTies() {
        var solution=new atlas.sorting.adapters.multiway373.Solution();Random random=new Random(373);
        for(int t=0;t<8000;t++) {
            int[] a=new int[1+random.nextInt(8)],b=new int[1+random.nextInt(8)];
            for(int i=0;i<a.length;i++)a[i]=t%5==0?random.nextInt():random.nextInt(15)-7;
            for(int i=0;i<b.length;i++)b[i]=t%5==0?random.nextInt():random.nextInt(15)-7;
            Arrays.sort(a);Arrays.sort(b);int k=1+random.nextInt(a.length*b.length);
            List<int[]> all=new ArrayList<>();for(int i=0;i<a.length;i++)for(int j=0;j<b.length;j++)all.add(new int[]{i,j});
            all.sort(Comparator.comparingLong((int[] p)->(long)a[p[0]]+b[p[1]])
                    .thenComparingInt(p->p[0]).thenComparingInt(p->p[1]));
            List<List<Integer>> expected=new ArrayList<>();for(int i=0;i<k;i++)expected.add(List.of(a[all.get(i)[0]],b[all.get(i)[1]]));
            int[] ac=a.clone(),bc=b.clone();assertEquals(expected,solution.kSmallestPairs(a,b,k));assertArrayEquals(ac,a);assertArrayEquals(bc,b);
        }
        assertEquals(List.of(List.of(1,2),List.of(1,4),List.of(1,6)),solution.kSmallestPairs(new int[]{1,7,11},new int[]{2,4,6},3));
        assertEquals(List.of(List.of(1,1),List.of(1,1)),solution.kSmallestPairs(new int[]{1,1,2},new int[]{1,2,3},2));
        assertEquals(List.of(),solution.kSmallestPairs(new int[0],new int[]{1},1));
    }
    @Test void copiedListMergeKeepsAllOriginalNodesAndLinks() {
        var solution=new atlas.sorting.adapters.multiway23.Solution();Random random=new Random(23);
        for(int t=0;t<8000;t++) {
            ListNode[] lists=new ListNode[random.nextInt(12)]; List<Integer> values=new ArrayList<>();
            IdentityHashMap<ListNode,ListNode> links=new IdentityHashMap<>();
            for(int r=0;r<lists.length;r++) {
                int[] a=new int[random.nextInt(12)];for(int i=0;i<a.length;i++)a[i]=random.nextInt(21)-10;Arrays.sort(a);
                ListNode head=null;for(int i=a.length-1;i>=0;i--)head=new ListNode(a[i],head);lists[r]=head;
                for(ListNode p=head;p!=null;p=p.next){values.add(p.val);links.put(p,p.next);}
            }
            values.sort(Integer::compare);ListNode node=solution.mergeKLists(lists);Set<ListNode> output=Collections.newSetFromMap(new IdentityHashMap<>());
            for(int expected:values){assertNotNull(node);assertEquals(expected,node.val);assertFalse(links.containsKey(node));assertTrue(output.add(node));node=node.next;}
            assertNull(node);for(var e:links.entrySet())assertSame(e.getValue(),e.getKey().next);
        }
        ListNode shared=new ListNode(1,new ListNode(2)); ListNode merged=solution.mergeKLists(new ListNode[]{shared,shared});
        for(int expected:new int[]{1,1,2,2}){assertEquals(expected,merged.val);merged=merged.next;}assertNull(merged);
    }
}
