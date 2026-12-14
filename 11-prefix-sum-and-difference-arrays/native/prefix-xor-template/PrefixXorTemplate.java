/** Template: build the prefix XORs of an array so the XOR of any range falls out of one cancellation. */
public final class PrefixXorTemplate {
    private PrefixXorTemplate() { }

    /** The prefix XORs of arr: pre[0] is 0 and pre[i + 1] is pre[i] ^ arr[i]. */
    public static int[] prefixXors(int[] arr) {
        int[] pre = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) pre[i + 1] = pre[i] ^ arr[i];
        return pre;
    }

    /** The XOR of arr[left..right], from the prefix XORs. */
    public static int rangeXor(int[] arr, int left, int right) {
        int[] pre = prefixXors(arr);
        return pre[right + 1] ^ pre[left];
    }
}
