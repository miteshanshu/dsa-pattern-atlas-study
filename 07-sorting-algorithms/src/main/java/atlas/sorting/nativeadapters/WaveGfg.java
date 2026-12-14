package atlas.sorting.nativeadapters;

public class WaveGfg {
    public void sortInWave(int[] arr) {
        for (int i = 0; i < arr.length - 1; i += 2) {
            int held = arr[i]; arr[i] = arr[i + 1]; arr[i + 1] = held;
        }
    }
}
