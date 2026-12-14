package atlas.twopointers;

public final class FilteredMirrorsDemo {
    private FilteredMirrorsDemo() { }
    public static void main(String[] args) {
        System.out.println("retained mismatch: " + FilteredMirrors.skipping(" .A,b:C,a! "));
        System.out.println("symbols only: " + FilteredMirrors.skipping("!? ,"));
        System.out.println("digits retained: " + FilteredMirrors.skipping("0P"));
        System.out.println("splice: " + PalindromeSplice.matchedShell("ulacfd", "jizalu"));
        System.out.println("no splice: " + PalindromeSplice.matchedShell("xbdef", "xecab"));
    }
}
