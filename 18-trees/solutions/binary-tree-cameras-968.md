[Trees](../README.md) | [Repository root](../../README.md)

# 968. Binary Tree Cameras

## The statement

A camera on a node watches that node, its parent and its two children. Given a tree, return the fewest cameras that watch every node.

## Hints

1. A leaf cannot be watched from below, so its parent must hold a camera.
2. Each subtree can report one of three states: a camera here, covered by a child, or still needing one.
3. A child that still needs a camera forces one at the parent, and the root is the one node with no parent above it.

## The solution

```java
public final class Q968 {

    private static final int NEEDS = 0;
    private static final int COVERED = 1;
    private static final int CAMERA = 2;

    private static int cameras;

    private Q968() {
    }

    public static int minCameraCover(DpNode root) {
        cameras = 0;
        if (watch(root) == NEEDS) {
            cameras++;
        }
        return cameras;
    }

    private static int watch(DpNode node) {
        if (node == null) {
            return COVERED;
        }
        int left = watch(node.left);
        int right = watch(node.right);
        if (left == NEEDS || right == NEEDS) {
            cameras++;
            return CAMERA;
        }
        if (left == CAMERA || right == CAMERA) {
            return COVERED;
        }
        return NEEDS;
    }
}
```

## Why it is right

Consider any node whose child still needs a camera. That child can only be watched from above, so the node must take a camera, and taking it can never hurt because it also covers the node and its other child. When no child needs one but a child holds a camera, the node is already watched and taking another would only add cost. When neither applies, nothing below can watch the node, so it asks its parent. Each decision follows from the children's states alone, so the pass gives the fewest cameras for every subtree, and the root's own check covers the case where nothing above it can help.

## Cost

One visit per node, so the time is linear, and the extra space is the height for the recursion.

## Edges

- The first example answers one, with a camera at the root's left child.
- The second example answers two.
- A chain of three answers one, with the camera in the middle.
- A single node answers one, since nothing else can watch it.

![Diagram: the states](../diagrams/dp-solution-968.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read both children] --> B[A child needs one]
  B --> C[The parent takes a camera]
  C --> D[The root adds one if needed]
```

</details>
