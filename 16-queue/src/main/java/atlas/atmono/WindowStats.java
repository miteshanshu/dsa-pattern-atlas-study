package atlas.atmono;

/** The counters of one sweep, printed in one line. */
public final class WindowStats {
    private final int fed;
    private final int offers;
    private final int popsBack;
    private final int popsFront;
    private final int answers;
    private final int peak;

    WindowStats(int fed, int offers, int popsBack, int popsFront, int answers, int peak) {
        this.fed = fed;
        this.offers = offers;
        this.popsBack = popsBack;
        this.popsFront = popsFront;
        this.answers = answers;
        this.peak = peak;
    }

    public int fed() {
        return fed;
    }

    public int offers() {
        return offers;
    }

    public int popsBack() {
        return popsBack;
    }

    public int popsFront() {
        return popsFront;
    }

    public int answers() {
        return answers;
    }

    public int peak() {
        return peak;
    }

    @Override
    public String toString() {
        return "fed " + fed + " offers " + offers + " popsBack " + popsBack
                + " popsFront " + popsFront + " answers " + answers + " peak " + peak;
    }
}
