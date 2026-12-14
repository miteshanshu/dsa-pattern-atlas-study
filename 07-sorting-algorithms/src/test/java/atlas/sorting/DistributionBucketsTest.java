package atlas.sorting;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
class DistributionBucketsTest {
    private void check(int[] values, int buckets) {
        int[] old = values.clone(), expected = values.clone(); Arrays.sort(expected);
        assertArrayEquals(expected, DistributionBuckets.sorted(values, buckets));
        Integer[] positions = new Integer[values.length];
        for (int i = 0; i < positions.length; i++) positions[i] = i;
        Arrays.sort(positions, Comparator.comparingInt((Integer i) -> values[i]).thenComparingInt(i -> i));
        int[] actual = DistributionBuckets.order(values, buckets);
        for (int i = 0; i < positions.length; i++) assertEquals(positions[i].intValue(), actual[i]);
        assertArrayEquals(old, values);
    }
    @Test void exhaustiveTernaryStablePayloads() {
        int total = 1;
        for (int length = 0; length <= 8; length++) {
            for (int code = 0; code < total; code++) {
                int[] a = new int[length]; int rest = code;
                for (int i = 0; i < length; i++) { a[i] = rest % 3 - 1; rest /= 3; }
                for (int count : new int[]{1, 2, 5, 17}) check(a, count);
            }
            total *= 3;
        }
    }
    @Test void signedArithmeticAndDenseOccupancies() {
        Random r = new Random(709);
        for (int t = 0; t < 6000; t++) {
            int[] a = new int[r.nextInt(90)];
            for (int i = 0; i < a.length; i++) a[i] = t % 2 == 0 ? r.nextInt() : r.nextInt(19) - 9;
            check(a, 1 + r.nextInt(64));
        }
        check(new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE,0,-1,1,Integer.MIN_VALUE}, 1000000);
        int[] reverse = new int[1500]; for (int i = 0; i < reverse.length; i++) reverse[i] = -i; check(reverse,1);
        int[] spread = new int[100000]; for (int i = 0; i < spread.length; i++) spread[i] = r.nextInt(); check(spread,100000);
    }
    @Test void normalizedDoublesAndEndpoints() {
        Random r = new Random(1709);
        for (int t = 0; t < 1500; t++) {
            double[] a = new double[r.nextInt(100)]; for (int i = 0; i < a.length; i++) a[i] = r.nextDouble();
            double[] old = a.clone(), expected = a.clone(); Arrays.sort(expected);
            assertArrayEquals(expected, DistributionBuckets.unitSorted(a, 1+r.nextInt(40))); assertArrayEquals(old,a);
        }
        double[] zeros = {0.0,-0.0,Double.MIN_VALUE,Math.nextDown(1.0),0.0,-0.0};
        double[] expected = zeros.clone(); Arrays.sort(expected);
        assertArrayEquals(expected,DistributionBuckets.unitSorted(zeros,1000000));
        for (double bad : new double[]{1.0,-Double.MIN_VALUE,Double.NaN,Double.POSITIVE_INFINITY,Double.NEGATIVE_INFINITY})
            assertThrows(IllegalArgumentException.class,()->DistributionBuckets.unitSorted(new double[]{bad},4));
    }
    @Test void immutableTraceAndResourceContracts() {
        var trace = DistributionBuckets.trace(new int[]{42,7,38,7,91,15,30},4);
        assertEquals(List.of(List.of(7,7,15),List.of(42,38,30),List.of(),List.of(91)),trace.distributed());
        assertEquals(List.of(List.of(7,7,15),List.of(30,38,42),List.of(),List.of(91)),trace.locallySorted());
        assertThrows(UnsupportedOperationException.class,()->trace.distributed().get(0).add(8));
        assertThrows(UnsupportedOperationException.class,()->trace.locallySorted().add(List.of()));
        List<List<Integer>> mutable = new ArrayList<>();mutable.add(new ArrayList<>(List.of(2)));
        var detached = new DistributionBuckets.Trace(mutable,mutable);mutable.get(0).set(0,8);assertEquals(2,detached.distributed().get(0).get(0));
        assertThrows(IllegalArgumentException.class,()->DistributionBuckets.trace(new int[65],4));
        assertThrows(IllegalArgumentException.class,()->DistributionBuckets.trace(new int[1],65));
        assertThrows(NullPointerException.class,()->DistributionBuckets.order(null,4));
        assertThrows(NullPointerException.class,()->DistributionBuckets.unitSorted(null,4));
        for (int bad : new int[]{0,-1,1000001,Integer.MAX_VALUE}) {
            assertThrows(IllegalArgumentException.class,()->DistributionBuckets.order(new int[0],bad));
            assertThrows(IllegalArgumentException.class,()->DistributionBuckets.unitSorted(new double[0],bad));
        }
        int[] a={3,2,1},first=DistributionBuckets.sorted(a,2);first[0]=55;assertArrayEquals(new int[]{1,2,3},DistributionBuckets.sorted(a,2));
    }
}
