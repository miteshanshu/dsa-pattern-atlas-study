package atlas.sorting;

import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import atlas.sorting.adapters.nearlylists.ListNode;

class DisplacementHeapTest {
    private static int displacement(int[] a) {
        // Independent duplicate matching: earliest original equal value gets earliest rank.
        int[] sorted = a.clone(); Arrays.sort(sorted);
        boolean[] used = new boolean[a.length]; int largest = 0;
        for (int rank = 0; rank < a.length; rank++) {
            int original = 0;
            while (used[original] || a[original] != sorted[rank]) original++;
            used[original] = true; largest = Math.max(largest, Math.abs(original - rank));
        }
        return largest;
    }
    @Test void exhaustiveDuplicateArraysAndEveryPromisedBound() {
        var nativeSolver = new atlas.sorting.adapters.nearlygfg.Solution();
        for (int n = 0; n <= 8; n++) {
            int count = 1; for (int i = 0; i < n; i++) count *= 3;
            for (int code = 0; code < count; code++) {
                int[] a = new int[n]; int rest = code;
                for (int i = 0; i < n; i++) { a[i] = rest % 3 - 1; rest /= 3; }
                int[] before = a.clone(), sorted = a.clone(); Arrays.sort(sorted);
                int bound = displacement(a);
                for (int k = 0; k <= n + 1; k++) {
                    assertEquals(bound <= k, DisplacementHeap.hasStableDisplacementAtMost(a, k));
                    if (k >= bound) {
                        assertArrayEquals(sorted, DisplacementHeap.sortedCopy(a, k));
                        int[] inPlace = a.clone(); DisplacementHeap.sortInPlace(inPlace, k);
                        assertArrayEquals(sorted, inPlace);
                        if (n > 0 && k < n) { int[] judged = a.clone(); nativeSolver.nearlySorted(judged, k); assertArrayEquals(sorted, judged); }
                    }
                }
                assertArrayEquals(sorted, DisplacementHeap.insertionReference(a));
                assertArrayEquals(before, a);
            }
        }
    }
    @Test void blockShufflesFullIntsAndOwnership() {
        Random random = new Random(7122026);
        for (int trial = 0; trial < 10000; trial++) {
            int n = random.nextInt(100), k = random.nextInt(30);
            int[] a = new int[n]; for (int i = 0; i < n; i++) a[i] = random.nextInt();
            Arrays.sort(a); int[] expected = a.clone();
            for (int start = 0; start < n; start += k + 1)
                for (int i = Math.min(n - 1, start + k); i > start; i--) {
                    int j = start + random.nextInt(i - start + 1), t = a[i]; a[i] = a[j]; a[j] = t;
                }
            int[] before = a.clone();
            assertTrue(DisplacementHeap.hasStableDisplacementAtMost(a, k));
            assertArrayEquals(expected, DisplacementHeap.sortedCopy(a, k));
            assertArrayEquals(before, a);
            DisplacementHeap.sortInPlace(a, k); assertArrayEquals(expected, a);
        }
        int[] extremes = {Integer.MAX_VALUE, Integer.MIN_VALUE, 0, Integer.MIN_VALUE};
        assertArrayEquals(new int[]{Integer.MIN_VALUE,Integer.MIN_VALUE,0,Integer.MAX_VALUE},
                DisplacementHeap.sortedCopy(extremes,Integer.MAX_VALUE));
        assertThrows(NullPointerException.class,()->DisplacementHeap.sortedCopy(null,0));
        assertThrows(IllegalArgumentException.class,()->DisplacementHeap.sortInPlace(new int[0],-1));
        assertArrayEquals(new int[0],DisplacementHeap.sortedCopy(new int[0],Integer.MAX_VALUE));
        assertFalse(DisplacementHeap.hasStableDisplacementAtMost(new int[]{3,2,1},1));
        assertArrayEquals(new int[]{2,1,3},DisplacementHeap.sortedCopy(new int[]{3,2,1},1));
    }
    @Test void immutableTraceUsesLogicalSortedCandidates() {
        int[] a = {6,5,3,2,8,10,9};
        var trace = DisplacementHeap.trace(a,3);
        assertEquals(List.of(2,3,5,6,8,9,10),trace.result());
        assertEquals(List.of(2,3,5,6),trace.steps().get(0).candidatesAscending());
        assertEquals(List.of(2),trace.steps().get(0).outputPrefix());
        a[0] = -100;
        assertEquals(List.of(2,3,5,6),trace.steps().get(0).candidatesAscending());
        assertThrows(UnsupportedOperationException.class,()->trace.result().clear());
        assertThrows(UnsupportedOperationException.class,()->trace.steps().clear());
        assertThrows(UnsupportedOperationException.class,()->trace.steps().get(0).outputPrefix().clear());
        assertThrows(UnsupportedOperationException.class,()->trace.steps().get(0).candidatesAscending().clear());
        assertThrows(IllegalArgumentException.class,()->DisplacementHeap.trace(new int[49],0));
        assertTrue(DisplacementHeap.trace(new int[0],0).steps().isEmpty());
    }
    @Test void nativeExamplesStoneOracleAndMaximumArray() {
        var stones = new atlas.sorting.adapters.nearlystones.Solution();
        assertEquals(1,stones.lastStoneWeight(new int[]{2,7,4,1,8,1}));
        assertEquals(1,stones.lastStoneWeight(new int[]{1}));
        Random random = new Random(10460712);
        for (int trial = 0; trial < 10000; trial++) {
            int[] input = new int[1+random.nextInt(30)]; List<Integer> reference = new ArrayList<>();
            for(int i=0;i<input.length;i++){input[i]=1+random.nextInt(1000);reference.add(input[i]);}
            while(reference.size()>1){reference.sort(Integer::compare);int h=reference.remove(reference.size()-1),l=reference.remove(reference.size()-1);if(h!=l)reference.add(h-l);}
            int[] before=input.clone();assertEquals(reference.isEmpty()?0:reference.get(0),stones.lastStoneWeight(input));assertArrayEquals(before,input);
        }
        var nearly = new atlas.sorting.adapters.nearlygfg.Solution();
        int[] a={2,3,1,4};nearly.nearlySorted(a,2);assertArrayEquals(new int[]{1,2,3,4},a);
        a=new int[]{7,9,14};nearly.nearlySorted(a,1);assertArrayEquals(new int[]{7,9,14},a);
        a=new int[1000000];for(int i=0;i<a.length;i++)a[i]=a.length-i;
        nearly.nearlySorted(a,a.length-1);for(int i=0;i<a.length;i++)assertEquals(i+1,a[i]);
    }
    private static void checkLists(int[][] values) {
        ListNode[] heads=new ListNode[values.length];Set<ListNode> originals=Collections.newSetFromMap(new IdentityHashMap<>());List<Integer> all=new ArrayList<>();
        for(int i=0;i<values.length;i++){
            ListNode tail=null;
            for(int value:values[i]){ListNode node=new ListNode(value);originals.add(node);all.add(value);if(tail==null)heads[i]=node;else tail.next=node;tail=node;}
        }
        ListNode[] before=heads.clone();all.sort(Integer::compare);ListNode node=new atlas.sorting.adapters.nearlylists.Solution().mergeKLists(heads);Set<ListNode> seen=Collections.newSetFromMap(new IdentityHashMap<>());
        for(int value:all){assertNotNull(node);assertEquals(value,node.val);assertTrue(originals.contains(node));assertTrue(seen.add(node));node=node.next;}
        assertNull(node);assertEquals(originals,seen);assertArrayEquals(before,heads);
    }
    @Test void frontierListMergeReusesEveryNodeExactlyOnce() {
        checkLists(new int[][]{{1,4,5},{1,3,4},{2,6}});checkLists(new int[0][]);checkLists(new int[][]{{}});
        Random r=new Random(230712);
        for(int trial=0;trial<6000;trial++){
            int[][] lists=new int[r.nextInt(15)][];
            for(int i=0;i<lists.length;i++){lists[i]=new int[r.nextInt(20)];for(int j=0;j<lists[i].length;j++)lists[i][j]=r.nextInt(31)-15;Arrays.sort(lists[i]);}checkLists(lists);
        }
        int[][] many=new int[10000][];for(int i=0;i<many.length;i++)many[i]=new int[]{10000-i};checkLists(many);
        int[][] longRuns=new int[20][500];for(int i=0;i<20;i++)for(int j=0;j<500;j++)longRuns[i][j]=j-250;checkLists(longRuns);
    }
}
