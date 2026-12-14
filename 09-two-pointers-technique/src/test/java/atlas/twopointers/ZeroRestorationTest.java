package atlas.twopointers;

import java.util.*;
import java.util.function.Function;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ZeroRestorationTest {
    private static final List<Function<int[],ZeroRestoration.Work>> METHODS = List.of(
        ZeroRestoration::byShifting, ZeroRestoration::copyThenFill,
        ZeroRestoration::changedSlotsOnly, ZeroRestoration::zeroGapSwaps);

    private static int[] oracle(int[] input) {
        ArrayList<Integer> kept = new ArrayList<>();
        for (int x : input) if (x != 0) kept.add(x);
        int[] result = new int[input.length];
        for (int i = 0; i < kept.size(); i++) result[i] = kept.get(i);
        return result;
    }

    private static void check(int[] input) {
        int[] before = input.clone(), expected = oracle(input);
        int kept = 0, mismatch = 0, displaced = 0;
        for (int i = 0; i < input.length; i++) {
            if (input[i] != 0) { if (i != kept) displaced++; kept++; }
            if (input[i] != expected[i]) mismatch++;
        }
        int[] copied = ZeroRestoration.copied(input);
        assertNotSame(input,copied);
        assertArrayEquals(expected,copied);
        assertArrayEquals(before,input);
        for (int method = 0; method < METHODS.size(); method++) {
            int[] values = input.clone();
            ZeroRestoration.Work work = METHODS.get(method).apply(values);
            assertArrayEquals(expected,values);
            assertEquals(kept,work.kept());
            assertTrue(work.writes() >= mismatch);
            if (method == 1) assertEquals(input.length,work.writes());
            if (method == 2) assertEquals(mismatch,work.writes());
            if (method == 3) assertEquals(2L*displaced,work.writes());
            ZeroRestoration.Work again = ZeroRestoration.changedSlotsOnly(values);
            assertEquals(0,again.writes());
            assertArrayEquals(expected,values);
        }
    }

    @Test void exhaustiveFourValueArraysThroughSevenSlots() {
        int[] alphabet={0,-1,1,2};
        for(int n=0;n<=7;n++) {
            int total=1<<(2*n);
            for(int code=0;code<total;code++) {
                int[] a=new int[n];int c=code;
                for(int i=0;i<n;i++){a[i]=alphabet[c&3];c>>>=2;}
                check(a);
            }
        }
    }

    @Test void seededFullIntegerArrays() {
        Random random=new Random(907283);
        for(int trial=0;trial<6000;trial++) {
            int[] a=new int[random.nextInt(80)];
            for(int i=0;i<a.length;i++)a[i]=random.nextInt(3)==0?0:random.nextInt();
            check(a);
        }
        check(new int[]{Integer.MIN_VALUE,0,Integer.MAX_VALUE,0,Integer.MIN_VALUE});
    }

    @Test void counterexampleToGuardedSwapDominance() {
        int[] a={0,7,7,7,7},b=a.clone(),c=a.clone();
        assertEquals(5,ZeroRestoration.copyThenFill(a).writes());
        assertEquals(8,ZeroRestoration.zeroGapSwaps(b).writes());
        assertEquals(2,ZeroRestoration.changedSlotsOnly(c).writes());
        assertArrayEquals(a,b);assertArrayEquals(b,c);
    }

    @Test void shiftingCanHaveQuadraticWrites() {
        int[] a=new int[200];Arrays.fill(a,100,200,9);
        assertEquals(10100,ZeroRestoration.byShifting(a).writes());
        assertArrayEquals(oracle(new int[]{0,0,9,9}),new int[]{9,9,0,0});
    }

    @Test void linearMethodsHandleLongArrays() {
        int[] original=new int[200000];
        for(int i=0;i<original.length;i++)original[i]=i%5==0?0:i;
        int[] expected=oracle(original);
        for(var method:METHODS.subList(1,4)){
            int[] a=original.clone();method.apply(a);assertArrayEquals(expected,a);
        }
    }

    @Test void rejectNullWithoutHiddenSentinels() {
        assertThrows(NullPointerException.class,()->ZeroRestoration.copied(null));
        for(var method:METHODS)assertThrows(NullPointerException.class,()->method.apply(null));
        check(new int[0]);check(new int[]{0});check(new int[]{Integer.MIN_VALUE});
    }
}
