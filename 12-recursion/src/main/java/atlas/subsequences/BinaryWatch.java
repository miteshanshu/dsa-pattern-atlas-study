package atlas.subsequences;

import java.util.ArrayList;
import java.util.List;

/** Standalone solution: the watch has 10 LEDs worth 8, 4, 2 and 1 hours and 32, 16, 8, 4, 2 and 1 minutes. One call decides one LED, either picks it or leaves it off, and a call that has picked more LEDs than asked stops. When all 10 LEDs are decided with exactly the asked number on, an hour up to 11 and a minute up to 59 make a time. */
public final class BinaryWatch {
    private static final int[] VALUES = {8, 4, 2, 1, 32, 16, 8, 4, 2, 1};

    public List<String> readBinaryWatch(int turnedOn) {
        List<String> times = new ArrayList<>();
        decide(0, turnedOn, 0, 0, times);
        return times;
    }

    private void decide(int led, int left, int hour, int minute, List<String> times) {
        if (left < 0) return;
        if (led == VALUES.length) {
            if (left == 0 && hour <= 11 && minute <= 59) times.add(hour + ":" + (minute < 10 ? "0" : "") + minute);
            return;
        }
        if (led < 4) {
            decide(led + 1, left - 1, hour + VALUES[led], minute, times);
            decide(led + 1, left, hour, minute, times);
        } else {
            decide(led + 1, left - 1, hour, minute + VALUES[led], times);
            decide(led + 1, left, hour, minute, times);
        }
    }
}
