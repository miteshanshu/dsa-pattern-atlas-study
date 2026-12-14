package atlas.hashing;

import java.util.Arrays;

public final class RollingHashDemo {
    private RollingHashDemo() { }
    public static void main(String[] args) {
        String text = "banana";
        PolynomialHash.Prefix prefix = new PolynomialHash.Prefix(text, 3, 101);
        System.out.println("text=" + text + ", base=3, modulus=101");
        System.out.println("width-three fingerprints="
                + Arrays.toString(PolynomialHash.windows(text, 3, 3, 101)));
        System.out.println("ana ranges=" + prefix.hash(1, 4) + "," + prefix.hash(3, 6));
        System.out.println("exact range equality=" + prefix.equalRanges(1, 3, 3));
        System.out.println("forced collision: hash(aa)=" + PolynomialHash.direct("aa", 0, 2, 1, 2)
                + ", hash(cc)=" + PolynomialHash.direct("cc", 0, 2, 1, 2));
        System.out.println("verified cc in aacc=" + PolynomialHash.firstIndex("aacc", "cc", 1, 2));
        System.out.println("verified cc in aa=" + PolynomialHash.firstIndex("aa", "cc", 1, 2));
    }
}
