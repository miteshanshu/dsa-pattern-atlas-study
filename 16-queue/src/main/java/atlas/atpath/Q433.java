package atlas.atpath;

/** 433. Minimum Genetic Mutation. */
public final class Q433 {

    private static final char[] BASES = {'A', 'C', 'G', 'T'};
    private static final int LENGTH = 8;

    private Q433() {
    }

    /** The fewest one-letter mutations from the start gene to the end gene, using only genes in the bank. */
    public static int minMutation(String startGene, String endGene, String[] bank) {
        check(startGene, "start gene");
        check(endGene, "end gene");
        if (bank == null) {
            throw new IllegalArgumentException("bank must not be null");
        }
        for (String gene : bank) {
            check(gene, "bank gene");
        }
        boolean endInBank = false;
        for (String gene : bank) {
            if (gene.equals(endGene)) {
                endInBank = true;
            }
        }
        if (!endInBank) {
            return -1;
        }
        boolean[] seen = new boolean[bank.length];
        PathQueue frontier = new PathQueue();
        frontier.offer(-1);
        int mutations = 0;
        while (!frontier.isEmpty()) {
            int width = frontier.size();
            for (int i = 0; i < width; i++) {
                int at = frontier.poll();
                String gene = at < 0 ? startGene : bank[at];
                if (gene.equals(endGene)) {
                    return mutations;
                }
                for (int index = 0; index < bank.length; index++) {
                    if (seen[index] || !oneChange(gene, bank[index])) {
                        continue;
                    }
                    seen[index] = true;
                    frontier.offer(index);
                }
            }
            mutations++;
        }
        return -1;
    }

    private static boolean oneChange(String from, String to) {
        int changed = 0;
        for (int i = 0; i < LENGTH; i++) {
            if (from.charAt(i) != to.charAt(i)) {
                changed++;
            }
        }
        return changed == 1;
    }

    private static void check(String gene, String what) {
        if (gene == null || gene.length() != LENGTH) {
            throw new IllegalArgumentException(what + " is eight letters long");
        }
        for (int i = 0; i < LENGTH; i++) {
            char letter = gene.charAt(i);
            boolean known = false;
            for (char base : BASES) {
                if (letter == base) {
                    known = true;
                }
            }
            if (!known) {
                throw new IllegalArgumentException(what + " uses A, C, G and T");
            }
        }
    }
}
