package atlas.sorting;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class SortedSourcesTest {
    @Test void examplesEmptyExtremesAndFreshOwnership() {
        int[][][] cases = { {}, {{},{}}, {{-3,2,2},{},{-3,0,7},{2}},
                {{Integer.MIN_VALUE,0,Integer.MAX_VALUE},{Integer.MIN_VALUE,-1,Integer.MAX_VALUE}},
                {{1,1,1}}, {{},{5},{}}, {{7},{-9},{0}} };
        for (int[][] rows : cases) verify(rows);
        int[][] one = {{1,2,3}}; int[] result = SortedSources.balancedMerge(one);
        result[0] = 99; assertEquals(1, one[0][0]);
    }
    @Test void randomizedRaggedRowsAgainstIndependentSort() {
        Random random = new Random(7132026);
        for (int trial=0; trial<8000; trial++) {
            int[][] rows = new int[random.nextInt(18)][];
            for (int r=0; r<rows.length; r++) {
                rows[r] = new int[random.nextInt(14)];
                for (int c=0; c<rows[r].length; c++) rows[r][c] = trial%7==0 ? random.nextInt() : random.nextInt(17)-8;
                Arrays.sort(rows[r]);
            }
            verify(rows);
        }
    }
    @Test void stableOriginOrderAndAliasedInputRows() {
        int[] shared={-1,2,2}; int[][] rows={shared,{},shared,{2}};
        List<SortedSources.Occurrence> expected=new ArrayList<>();
        for(int r=0;r<rows.length;r++) for(int c=0;c<rows[r].length;c++)
            expected.add(new SortedSources.Occurrence(rows[r][c],r,c));
        expected.sort(Comparator.comparingInt(SortedSources.Occurrence::value)
                .thenComparingInt(SortedSources.Occurrence::row).thenComparingInt(SortedSources.Occurrence::column));
        var actual=SortedSources.mergeWithOrigins(rows); assertEquals(expected,actual);
        assertThrows(UnsupportedOperationException.class,()->actual.clear()); verify(rows);
    }
    @Test void rejectsNullUnsortedAndCapsTrace() {
        assertThrows(NullPointerException.class,()->SortedSources.heapMerge(null));
        int[][] bad={{1,0}};
        assertThrows(IllegalArgumentException.class,()->SortedSources.heapMerge(bad));
        assertThrows(IllegalArgumentException.class,()->SortedSources.scanHeads(bad));
        assertThrows(IllegalArgumentException.class,()->SortedSources.balancedMerge(bad));
        assertThrows(IllegalArgumentException.class,()->SortedSources.flattenAndSort(bad));
        assertThrows(IllegalArgumentException.class,()->SortedSources.trace(bad));
        assertThrows(IllegalArgumentException.class,()->SortedSources.mergeWithOrigins(bad));
        assertThrows(NullPointerException.class,()->SortedSources.heapMerge(new int[][]{null}));
        assertThrows(IllegalArgumentException.class,()->SortedSources.trace(new int[49][0]));
        assertThrows(IllegalArgumentException.class,()->SortedSources.trace(new int[][]{new int[49]}));
    }
    @Test void traceFrontierPrefixAndSnapshotsMatch() {
        int[][] rows={{-3,2,2},{},{-3,0,7},{2}};
        var trace=SortedSources.trace(rows); var origins=SortedSources.mergeWithOrigins(rows);
        assertEquals(origins.size(),trace.steps().size()); int[] position=new int[rows.length];
        List<Integer> prefix=new ArrayList<>();
        for(int i=0;i<origins.size();i++) {
            var step=trace.steps().get(i); assertEquals(origins.get(i),step.emitted());
            int active=0;
            for(int r=0;r<rows.length;r++) if(position[r]<rows[r].length) {
                active++; assertTrue(step.candidates().contains(new SortedSources.Occurrence(rows[r][position[r]],r,position[r])));
            }
            assertEquals(active,step.candidates().size());
            assertEquals(step.emitted(),step.candidates().get(0)); position[step.emitted().row()]++;
            prefix.add(step.emitted().value()); assertEquals(prefix,step.prefix());
            assertThrows(UnsupportedOperationException.class,()->step.prefix().clear());
            assertThrows(UnsupportedOperationException.class,()->step.candidates().clear());
        }
        assertEquals(prefix,trace.result()); rows[0][0]=99;
        assertEquals(-3,trace.steps().get(0).emitted().value());
        assertThrows(UnsupportedOperationException.class,()->trace.steps().clear());
        assertThrows(UnsupportedOperationException.class,()->trace.result().clear());
    }
    @Test void manyEmptyRowsOneLongRunAndBalancedOddLevels() {
        int[][] rows=new int[10001][0]; rows[9999]=new int[3000];
        for(int i=0;i<3000;i++) rows[9999][i]=i-1500;
        assertArrayEquals(rows[9999],SortedSources.heapMerge(rows));
        assertArrayEquals(rows[9999],SortedSources.balancedMerge(rows));
        verify(new int[][]{{0,4,8},{1,5},{2},{3,6,9},{7}});
    }
    private static void verify(int[][] rows) {
        int[][] before=Arrays.stream(rows).map(int[]::clone).toArray(int[][]::new);
        int[] expected=Arrays.stream(rows).flatMapToInt(Arrays::stream).sorted().toArray();
        assertArrayEquals(expected,SortedSources.heapMerge(rows));
        assertArrayEquals(expected,SortedSources.scanHeads(rows));
        assertArrayEquals(expected,SortedSources.balancedMerge(rows));
        assertArrayEquals(expected,SortedSources.flattenAndSort(rows));
        for(int r=0;r<rows.length;r++) assertArrayEquals(before[r],rows[r]);
    }
}
