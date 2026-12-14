package atlas.atrotate;

/** The counters of one rotating stack, printed in one line. */
public final class RotationStats {
    private final int pushes;
    private final int pops;
    private final int peeks;
    private final int rotations;
    private final int peak;

    RotationStats(int pushes, int pops, int peeks, int rotations, int peak) {
        this.pushes = pushes;
        this.pops = pops;
        this.peeks = peeks;
        this.rotations = rotations;
        this.peak = peak;
    }

    public int pushes() {
        return pushes;
    }

    public int pops() {
        return pops;
    }

    public int peeks() {
        return peeks;
    }

    public int rotations() {
        return rotations;
    }

    public int peak() {
        return peak;
    }

    @Override
    public String toString() {
        return "pushes " + pushes + " pops " + pops + " peeks " + peeks
                + " rotations " + rotations + " peak " + peak;
    }
}
