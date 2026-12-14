package atlas.atmiss;

/** 2433. Find The Original Array of Prefix Xor. */
public final class Q2433 {

    private Q2433() {
    }

    public static int[] findArray(int[] pref) {
        if (pref == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (pref.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int[] arr = new int[pref.length];
        arr[0] = pref[0];
        for (int i = 1; i < pref.length; i++) {
            arr[i] = pref[i - 1] ^ pref[i];
        }
        return arr;
    }
}
