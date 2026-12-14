package atlas.searching;

public final class UnknownSizeSearchDemo {
    private UnknownSizeSearchDemo() { }
    public static void main(String[] args) {
        var reader = UnknownSizeSearch.checkedArray(new int[]{-1, 0, 3, 5, 9, 12});
        System.out.println(UnknownSizeSearch.firstIndexOf(reader, 9));
        System.out.println(UnknownSizeSearch.firstIndexOf(reader, 2));
        System.out.println(UnknownSizeSearch.lowerBound(reader, 2));
        var trace = UnknownSizeSearch.trace(reader, 9);
        for (var probe : trace.probes())
            System.out.println(probe.phase() + " " + probe.index() + " "
                    + (probe.value().isPresent() ? probe.value().getAsInt() : "END"));
    }
}
