package atlas.nextsmaller;

import java.util.Arrays;

/** What a next smaller pass found: the answer per position, the stack work and the reads. */
public final class NsResult {
    private final int[] answers;
    private final int reads;
    private final int pushes;
    private final int pops;

    public NsResult(int[] answers, int reads, int pushes, int pops) {
        this.answers = Arrays.copyOf(answers, answers.length);
        this.reads = reads;
        this.pushes = pushes;
        this.pops = pops;
    }

    public int[] answers() {
        return Arrays.copyOf(answers, answers.length);
    }

    public int at(int index) {
        return answers[index];
    }

    public int size() {
        return answers.length;
    }

    public int reads() {
        return reads;
    }

    public int pushes() {
        return pushes;
    }

    public int pops() {
        return pops;
    }

    public int waiting() {
        return pushes - pops;
    }
}
