[Queue](../README.md) | [Repository root](../../README.md)

# 433. Minimum Genetic Mutation

## What the problem asks

A gene is eight letters long and each letter is one of A, C, G and T. One mutation changes exactly one letter, and only genes that appear in the bank may be used, with the start gene and the end gene counting as usable. The question is the fewest mutations that turn the start gene into the end gene, or `-1` when no run of bank genes does it.

The official contract is at https://leetcode.com/problems/minimum-genetic-mutation/ and its examples answer `1` and `2`.

## Three hints, in order

- Genes are nodes and a one-letter difference is a road, so the answer is a distance in an unweighted graph.
- Answer `-1` before the walk when the end gene is not in the bank, because a gene outside the bank can never be entered.
- Walk the bank one layer at a time from the start gene, offering only unused genes one letter away, and answer the layer in which the end gene is taken.

## The solution

```java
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
```

The bank is the list of genes that may be entered, so the walk keeps one seen flag per bank entry and holds the start gene apart from it as the node it begins from. A gene is offered only when it differs in exactly one letter, and the layer in which the end gene comes out is the number of mutations, because every gene in a layer is that many changes from the start.

## What it costs

- One comparison of the taken gene with every unused bank gene, so the walk costs the bank's length per gene taken.
- One seen flag per bank entry and a queue no wider than one layer.
- Eight letter comparisons per pair of genes, which is the fixed gene length.
- Nothing is sorted and no distance is kept beyond the layer count.

## What the tests check

- Both official examples, which answer 1 and 2.
- An empty bank and a bank without the end gene, which both answer -1.
- A start equal to the end, which answers 0.
- A bank that needs four changes, which answers 4.
- A null gene, a short gene, a gene with a letter that is not a base, a null bank and a bank gene of the wrong length, all refused.

![Diagram: the start gene, one letter at a time](../diagrams/sp-solution-433.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at the gene"]
 A --> B["Change one letter"]
 B --> C["Count the changes"]
```

</details>
