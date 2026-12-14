package atlas.twopointers.adapters.restoration;

public final class Duplicate1089 {
    public void duplicateZeros(int[] arr) {
        long zeros = 0;
        for (int value : arr) if (value == 0) zeros++;
        long write = arr.length + zeros - 1;
        for (int read = arr.length - 1; read >= 0; read--) {
            int item = arr[read];
            if (write < arr.length) arr[(int) write] = item;
            write--;
            if (item == 0) {
                if (write < arr.length) arr[(int) write] = 0;
                write--;
            }
        }
    }
}
