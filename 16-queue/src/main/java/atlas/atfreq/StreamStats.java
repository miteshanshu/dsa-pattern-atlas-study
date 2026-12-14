package atlas.atfreq;

/** The counters of one stream run, printed in one line. */
public final class StreamStats {
    private final int fed;
    private final int trims;
    private final int pending;
    private final int peak;
    private final int repeats;

    StreamStats(int fed, int trims, int pending, int peak, int repeats) {
        this.fed = fed;
        this.trims = trims;
        this.pending = pending;
        this.peak = peak;
        this.repeats = repeats;
    }

    public int fed() {
        return fed;
    }

    public int trims() {
        return trims;
    }

    public int pending() {
        return pending;
    }

    public int peak() {
        return peak;
    }

    public int repeats() {
        return repeats;
    }

    @Override
    public String toString() {
        return "fed " + fed + " trims " + trims + " pending " + pending + " peak " + peak + " repeats " + repeats;
    }
}
