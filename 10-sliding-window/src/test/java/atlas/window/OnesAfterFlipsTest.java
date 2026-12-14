package atlas.window;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OnesAfterFlipsTest {
    private void all(int[] a, int k, OnesAfterFlips.Range expected) {
        assertEquals(expected, OnesAfterFlips.quadratic(a,k));
        assertEquals(expected, OnesAfterFlips.prefixSearch(a,k));
        assertEquals(expected, OnesAfterFlips.zeroBlocks(a,k));
        assertEquals(expected, OnesAfterFlips.sliding(a,k));
        assertEquals(expected.length(), OnesAfterFlips.lazyLength(a,k));
        assertEquals(expected, OnesAfterFlips.plan(a,k).range());
    }
    @Test void emptyZeroBudgetAndEarliestTie() {
        all(new int[0],0,new OnesAfterFlips.Range(0,0,0));
        all(new int[]{0,0},0,new OnesAfterFlips.Range(0,0,0));
        all(new int[]{1,1,0,1,1},0,new OnesAfterFlips.Range(0,2,0));
        all(new int[]{0,1,0,1},1,new OnesAfterFlips.Range(1,4,1));
        all(new int[]{0,1,0},Integer.MAX_VALUE,new OnesAfterFlips.Range(0,3,2));
    }
    @Test void ledgerAndLazyWindowContrast() {
        int[] a={1,0,1,1,0,0,1,1,1,0};
        all(a,2,new OnesAfterFlips.Range(2,9,2));
        assertEquals(List.of(4,5),OnesAfterFlips.plan(a,2).flipIndices());
        var t=OnesAfterFlips.trace(a,2,20);
        assertEquals(2,t.steps().get(5).left());assertEquals(2,t.steps().get(5).removed());
        assertEquals(5,t.steps().get(9).left());assertEquals(3,t.steps().get(9).removed());
        all(new int[]{1,1,0,0},0,new OnesAfterFlips.Range(0,2,0));
    }
    @Test void capAndDetachedPlan() {
        int[] a={0,1,0,1};var full=OnesAfterFlips.trace(a,1,20);var shortTrace=OnesAfterFlips.trace(a,1,1);var plan=OnesAfterFlips.plan(a,1);
        Arrays.fill(a,0);assertEquals(full.best(),shortTrace.best());assertEquals(4,shortTrace.inspected());assertEquals(1,shortTrace.steps().size());assertTrue(shortTrace.truncated());
        assertEquals(List.of(2),plan.flipIndices());assertThrows(UnsupportedOperationException.class,()->plan.flipIndices().clear());assertThrows(UnsupportedOperationException.class,()->shortTrace.steps().clear());
    }
    @Test void wholeValidationAndShapeNotProvenance() {
        assertThrows(NullPointerException.class,()->OnesAfterFlips.sliding(null,0));
        assertThrows(IllegalArgumentException.class,()->OnesAfterFlips.sliding(new int[]{1,1,2},Integer.MAX_VALUE));
        assertThrows(IllegalArgumentException.class,()->OnesAfterFlips.zeroBlocks(new int[]{1,-1},0));
        assertThrows(IllegalArgumentException.class,()->OnesAfterFlips.quadratic(new int[0],-1));
        assertThrows(IllegalArgumentException.class,()->OnesAfterFlips.trace(new int[]{1},0,-1));
        assertThrows(IllegalArgumentException.class,()->new OnesAfterFlips.Range(1,1,0));
        assertThrows(IllegalArgumentException.class,()->new OnesAfterFlips.Plan(new OnesAfterFlips.Range(0,3,2),List.of(1,1)));
        assertEquals(List.of(1),new OnesAfterFlips.Plan(new OnesAfterFlips.Range(0,3,1),List.of(1)).flipIndices());
    }
    @Test void independentEnumerationAndFlipWitness() {
        Random r=new Random(1013);
        for(int trial=0;trial<3000;trial++){
            int[] a=new int[r.nextInt(18)];for(int i=0;i<a.length;i++)a[i]=r.nextInt(2);int k=r.nextInt(22);
            int best=0,start=0,count=0;
            for(int l=0;l<a.length;l++)for(int end=l+1;end<=a.length;end++){
                int z=0;for(int j=l;j<end;j++)if(a[j]==0)z++;
                if(z<=k&&end-l>best){best=end-l;start=l;count=z;}
            }
            all(a,k,new OnesAfterFlips.Range(start,start+best,count));
            var p=OnesAfterFlips.plan(a,k);int[] flipped=a.clone();for(int i:p.flipIndices())flipped[i]=1;
            for(int i=p.range().start();i<p.range().end();i++)assertEquals(1,flipped[i]);
        }
    }
}
