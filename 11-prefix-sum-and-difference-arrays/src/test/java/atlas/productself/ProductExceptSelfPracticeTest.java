package atlas.productself;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ProductExceptSelfPracticeTest {
    @Test
    void officialExamples() {
        assertEquals(1, new SignOfProduct().arraySign(new int[] {-1, -2, -3, -4, 3, 2, 1}));
        assertEquals(0, new SignOfProduct().arraySign(new int[] {1, 5, 0, 2, -3}));
        assertEquals(-1, new SignOfProduct().arraySign(new int[] {-1, 1, -1, 1, -1}));
        assertEquals(2, new BeautySum().sumOfBeauties(new int[] {1, 2, 3}));
        assertEquals(1, new BeautySum().sumOfBeauties(new int[] {2, 4, 6, 4}));
        assertEquals(0, new BeautySum().sumOfBeauties(new int[] {3, 2, 1}));
        ProductOfNumbers p = new ProductOfNumbers();
        for (int v : new int[] {3, 0, 2, 5, 4}) p.add(v);
        assertEquals(20, p.getProduct(2));
        assertEquals(40, p.getProduct(3));
        assertEquals(0, p.getProduct(4));
        p.add(8);
        assertEquals(32, p.getProduct(2));
    }

    @Test
    void signMatchesTheOracleAndTheMainClass() {
        Random rnd = new Random(2504);
        for (int round = 0; round < 3000; round++) {
            int n = 1 + rnd.nextInt(30);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(201) - 100;
            int want = ProductExceptSelfOracle.signOfProduct(a);
            assertEquals(want, new SignOfProduct().arraySign(a));
            assertEquals(want, ProductExceptSelf.signOfProduct(a));
        }
    }

    @Test
    void streamMatchesTheDirectProductOfTheLastK() {
        Random rnd = new Random(2505);
        for (int round = 0; round < 1000; round++) {
            ProductOfNumbers p = new ProductOfNumbers();
            java.util.List<Integer> seen = new java.util.ArrayList<>();
            for (int step = 0; step < 14; step++) {
                if (seen.isEmpty() || rnd.nextInt(3) > 0) {
                    int v = rnd.nextInt(4);
                    p.add(v);
                    seen.add(v);
                } else {
                    int k = 1 + rnd.nextInt(seen.size());
                    int want = 1;
                    for (int i = seen.size() - k; i < seen.size(); i++) want *= seen.get(i);
                    assertEquals(want, p.getProduct(k));
                }
            }
        }
        ProductOfNumbers ones = new ProductOfNumbers();
        for (int i = 0; i < 40000; i++) ones.add(1);
        assertEquals(1, ones.getProduct(40000));
    }

    @Test
    void beautyMatchesTheOracleAndLargeInputsRun() {
        Random rnd = new Random(2506);
        for (int round = 0; round < 3000; round++) {
            int n = 3 + rnd.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(9);
            long want = ProductExceptSelfOracle.beautySum(a);
            assertEquals(want, new BeautySum().sumOfBeauties(a));
            assertEquals(want, ProductExceptSelf.beautySum(a));
        }
        int[] up = new int[100000];
        for (int i = 0; i < up.length; i++) up[i] = i + 1;
        assertEquals(2 * 99998, new BeautySum().sumOfBeauties(up));
    }
}
