package atlas.atgen;

import java.util.Arrays;

/** Prints the generation lesson, the pending count, and the official examples of both problems. */
public final class BinaryDemo {
    private BinaryDemo() {}

    public static void main(String[] args) {
        BinaryGenerator generator = new BinaryGenerator(2);
        System.out.println("binary  " + String.join(" ", generator.generate(6)));
        System.out.println("counts  " + generator.stats() + " pending " + generator.pending());
        System.out.println("oracle  " + String.join(" ", new BinaryGeneratorOracle().generate(6)));
        Q752 lock = new Q752();
        System.out.println("752     " + lock.openLock(new String[] {"0201", "0101", "0102", "1212", "2002"}, "0202")
                + " " + lock.openLock(new String[] {"8888"}, "0009")
                + " " + lock.openLock(new String[] {"8887", "8889", "8878", "8898", "8788", "8988", "7888", "9888"}, "8888"));
        Q338 bits = new Q338();
        System.out.println("338     " + Arrays.toString(bits.countBits(2)) + " " + Arrays.toString(bits.countBits(5)));
    }
}
