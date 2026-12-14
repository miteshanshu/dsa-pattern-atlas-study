package atlas.twopointers;

public final class ContainerDominanceDemo {
    private ContainerDominanceDemo() {}
    public static void main(String[] args) {
        int[] heights = {1,8,6,2,5,4,8,3,7};
        System.out.println("One-step: " + ContainerDominance.shorterEnd(heights));
        System.out.println("Skip runs: " + ContainerDominance.skipDominated(heights));
        System.out.println("Zero ties, enumeration: " + ContainerDominance.allPairs(new int[]{0,0,0,0}));
        System.out.println("Zero ties, convergence: " + ContainerDominance.shorterEnd(new int[]{0,0,0,0}));
        int[] positions = {0,1,100}, walls = {10,10,1};
        System.out.println("Physical width: " + ContainerDominance.shorterEndAt(positions,walls).area());
        System.out.println("Unit width: " + ContainerDominance.shorterEnd(walls).area());
        System.out.println("Full-int geometry: " + ContainerDominance.shorterEndAt(
                new int[]{Integer.MIN_VALUE,Integer.MAX_VALUE},
                new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE}).area());
    }
}
