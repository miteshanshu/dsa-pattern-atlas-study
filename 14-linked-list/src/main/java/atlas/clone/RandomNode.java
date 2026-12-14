package atlas.clone;

/** One node of the clone lesson: a value, a next link and a random link that may point anywhere. */
public final class RandomNode {
    public int value;
    public RandomNode next;
    public RandomNode random;

    public RandomNode(int value) {
        this.value = value;
    }
}
