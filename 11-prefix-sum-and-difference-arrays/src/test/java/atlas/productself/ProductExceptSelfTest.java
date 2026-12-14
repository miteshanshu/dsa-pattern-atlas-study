package atlas.productself;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;
import org.junit.jupiter.api.Test;

class ProductExceptSelfTest {
    @Test
    void prefixSuffixAndExceptSelfOnTheLessonArray() {
        int[] a = {3, 2, 5, 4};
        assertArrayEquals(new long[] {1, 3, 6, 30, 120}, ProductExceptSelf.prefixProducts(a));
        assertArrayEquals(new long[] {120, 40, 20, 4, 1}, ProductExceptSelf.suffixProducts(a));
        assertArrayEquals(new long[] {40, 60, 24, 30}, ProductExceptSelf.exceptSelf(a));
        assertArrayEquals(new long[] {40, 60, 24, 30}, ProductExceptSelf.exceptSelfByDivision(a));
    }

    @Test
    void zerosAreHandledByBothRoutes() {
        assertArrayEquals(new long[] {0, 24, 0, 0}, ProductExceptSelf.exceptSelf(new int[] {2, 0, 3, 4}));
        assertArrayEquals(new long[] {0, 24, 0, 0}, ProductExceptSelf.exceptSelfByDivision(new int[] {2, 0, 3, 4}));
        assertArrayEquals(new long[] {0, 0, 0, 0}, ProductExceptSelf.exceptSelf(new int[] {2, 0, 3, 0}));
        assertArrayEquals(new long[] {0, 0, 0, 0}, ProductExceptSelf.exceptSelfByDivision(new int[] {2, 0, 3, 0}));
    }

    @Test
    void exceptSelfMatchesTheDirectProducts() {
        Random rnd = new Random(2501);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(11);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(9) - 4;
            long[] want = ProductExceptSelfOracle.exceptSelf(a);
            assertArrayEquals(want, ProductExceptSelf.exceptSelf(a));
            assertArrayEquals(want, ProductExceptSelf.exceptSelfByDivision(a));
            long[] pre = ProductExceptSelf.prefixProducts(a), suf = ProductExceptSelf.suffixProducts(a);
            for (int i = 0; i < n; i++) assertEquals(want[i], pre[i] * suf[i + 1]);
        }
    }

    @Test
    void emptySingleNullAndOverflowEdges() {
        assertArrayEquals(new long[0], ProductExceptSelf.exceptSelf(new int[0]));
        assertArrayEquals(new long[] {1}, ProductExceptSelf.prefixProducts(new int[0]));
        assertArrayEquals(new long[] {1}, ProductExceptSelf.exceptSelf(new int[] {9}));
        assertArrayEquals(new long[] {300000, 300000, 10_000_000_000L}, ProductExceptSelf.exceptSelf(new int[] {100000, 100000, 3}));
        assertThrows(NullPointerException.class, () -> ProductExceptSelf.exceptSelf(null));
        int m = Integer.MAX_VALUE;
        assertThrows(ArithmeticException.class, () -> ProductExceptSelf.exceptSelf(new int[] {m, m, m, m}));
        assertThrows(ArithmeticException.class, () -> ProductExceptSelf.prefixProducts(new int[] {m, m, m}));
    }

    @Test
    void signMatchesTheBigProduct() {
        assertEquals(1, ProductExceptSelf.signOfProduct(new int[] {-1, -2, -3, -4, 3, 2, 1}));
        assertEquals(0, ProductExceptSelf.signOfProduct(new int[] {1, 5, 0, 2, -3}));
        assertEquals(-1, ProductExceptSelf.signOfProduct(new int[] {-1, 1, -1, 1, -1}));
        assertEquals(1, ProductExceptSelf.signOfProduct(new int[0]));
        Random rnd = new Random(2502);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(30);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(7) - 3;
            assertEquals(ProductExceptSelfOracle.signOfProduct(a), ProductExceptSelf.signOfProduct(a));
        }
    }

    @Test
    void beautySumMatchesTheDirectChecks() {
        assertEquals(2, ProductExceptSelf.beautySum(new int[] {1, 2, 3}));
        assertEquals(1, ProductExceptSelf.beautySum(new int[] {2, 4, 6, 4}));
        assertEquals(0, ProductExceptSelf.beautySum(new int[] {3, 2, 1}));
        assertEquals(0, ProductExceptSelf.beautySum(new int[] {5, 6}));
        Random rnd = new Random(2503);
        for (int round = 0; round < 3000; round++) {
            int n = rnd.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(9);
            assertEquals(ProductExceptSelfOracle.beautySum(a), ProductExceptSelf.beautySum(a));
        }
    }

    @Test
    void inputsAreNotChanged() {
        int[] a = {3, 0, 5, -4};
        ProductExceptSelf.exceptSelf(a);
        ProductExceptSelf.exceptSelfByDivision(a);
        ProductExceptSelf.prefixProducts(a);
        ProductExceptSelf.suffixProducts(a);
        ProductExceptSelf.signOfProduct(a);
        ProductExceptSelf.beautySum(a);
        assertArrayEquals(new int[] {3, 0, 5, -4}, a);
    }
}
