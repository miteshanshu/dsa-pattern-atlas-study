package atlas.sortlist;

/** Prints the twenty second lesson's numbers and the official examples of the two problems. */
public final class SortDemo {
    public static void main(String[] args) {
        ChainSorter sorter = new ChainSorter();
        System.out.println("seven values, four two seven one nine three eight");
        SortNode top = sorter.byMergeSort(SortChain.of(4, 2, 7, 1, 9, 3, 8));
        System.out.println("  merge sort    " + SortChain.toText(top) + " moves " + sorter.moves()
                + " writes " + sorter.writes() + " splits " + sorter.splits() + " merges " + sorter.merges());
        SortNode bottom = sorter.byBottomUp(SortChain.of(4, 2, 7, 1, 9, 3, 8));
        System.out.println("  bottom up     " + SortChain.toText(bottom) + " moves " + sorter.moves()
                + " writes " + sorter.writes() + " splits " + sorter.splits() + " merges " + sorter.merges());
        SortNode values = sorter.byValueArray(SortChain.of(4, 2, 7, 1, 9, 3, 8));
        System.out.println("  value array   " + SortChain.toText(values) + " moves " + sorter.moves()
                + " writes " + sorter.writes() + " splits " + sorter.splits() + " merges " + sorter.merges());
        System.out.println("already sorted  " + SortChain.toText(sorter.byMergeSort(SortChain.of(1, 2, 3, 4)))
                + " moves " + sorter.moves() + " writes " + sorter.writes());
        System.out.println("reverse order   " + SortChain.toText(sorter.byMergeSort(SortChain.of(5, 4, 3, 2, 1)))
                + " moves " + sorter.moves() + " writes " + sorter.writes());
        System.out.println("single node     " + SortChain.toText(sorter.byMergeSort(SortChain.of(7)))
                + " moves " + sorter.moves() + " writes " + sorter.writes());
        System.out.println("Sort by bits 1356");
        SortByBits1356 byBits = new SortByBits1356();
        System.out.println("  zero one two three four    " + java.util.Arrays.toString(byBits.sortByBits(new int[] {0, 1, 2, 3, 4})));
        System.out.println("  large numbers              " + java.util.Arrays.toString(byBits.sortByBits(new int[] {1024, 512, 256, 128, 64, 32, 16, 8, 4, 2, 1})));
        System.out.println("Seat moves 2037");
        SeatMoves2037 seats = new SeatMoves2037();
        System.out.println("  seats three one five        " + seats.minMovesToSeat(new int[] {3, 1, 5}, new int[] {2, 7, 4}));
        System.out.println("  seats four one five nine    " + seats.minMovesToSeat(new int[] {4, 1, 5, 9}, new int[] {1, 3, 2, 6}));
        System.out.println("  seats two two six six       " + seats.minMovesToSeat(new int[] {2, 2, 6, 6}, new int[] {1, 3, 2, 6}));
    }
}
