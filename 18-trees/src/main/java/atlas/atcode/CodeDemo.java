package atlas.atcode;

/** The 18.25 lesson: writing a tree out and reading it back, and the two problems. */
public final class CodeDemo {

    private CodeDemo() {
    }

    public static void main(String[] args) {
        Codec codec = new Codec();
        Integer[] lesson = {1, 2, 3, null, null, 4, 5};
        CodeNode tree = Codec.fromSlots(lesson);

        String dfs = codec.serializeDfs(tree);
        System.out.println("lesson: preorder code " + dfs + " tokens " + codec.tokens() + " visits " + codec.visits());
        System.out.println("lesson: read back " + Codec.shape(codec.deserializeDfs(dfs)));
        String bfs = codec.serializeBfs(tree);
        System.out.println("lesson: level code " + bfs + " tokens " + codec.tokens() + " visits " + codec.visits());
        System.out.println("lesson: read back " + Codec.shape(codec.deserializeBfs(bfs)));
        System.out.println("lesson: empty tree " + codec.serializeDfs(null) + " and " + codec.serializeBfs(null)
                + " tokens " + codec.tokens());
        System.out.println("lesson: single node " + codec.serializeDfs(new CodeNode(7))
                + " tokens " + codec.tokens());
        System.out.println("lesson: the two codes agree on the shape "
                + Codec.shape(codec.deserializeDfs(dfs)).equals(Codec.shape(codec.deserializeBfs(bfs))));
        String narrow = codec.serializeBfs(Codec.fromSlots(new Integer[] {1, 2, null, 3, null}));
        System.out.println("lesson: a narrow tree trims to " + narrow + " tokens " + codec.tokens());
        System.out.println("297 round trip " + Codec.shape(Q297.deserialize(Q297.serialize(tree))));
        System.out.println("297 single " + Codec.shape(Q297.deserialize(Q297.serialize(new CodeNode(4)))));
        CodeNode search = Codec.searchTree(new int[] {5, 3, 8, 2, 4, 7, 9});
        System.out.println("449 preorder code " + Q449.serialize(search));
        System.out.println("449 round trip " + Codec.shape(Q449.deserialize(Q449.serialize(search))));
        System.out.println("oracle -> preorder " + CodeOracle.preorderCode(lesson) + " level " + CodeOracle.levelCode(lesson));
    }
}
