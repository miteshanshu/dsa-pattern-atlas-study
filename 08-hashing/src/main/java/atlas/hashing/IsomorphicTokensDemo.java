package atlas.hashing;

import java.util.Arrays;

public final class IsomorphicTokensDemo {
    private IsomorphicTokensDemo() { }
    public static void main(String[] args) {
        int[] source = {7, 4, 4, 7}, target = {-2, 9, 9, -2};
        System.out.println(IsomorphicTokens.byBidirectionalMaps(source, target));
        System.out.println(Arrays.toString(IsomorphicTokens.canonicalPattern(source)));
        System.out.println(IsomorphicTokens.byBidirectionalMaps(new int[]{7, 4}, new int[]{9, 9}));
        String twoFaces = "\uD83D\uDE00\uD83D\uDE42";
        System.out.println(IsomorphicTokens.byUtf16Units(twoFaces, "ab"));
        System.out.println(IsomorphicTokens.byDecodedCodePoints(twoFaces, "ab"));
    }
}
