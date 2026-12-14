package atlas.greedy;

import java.util.Arrays;
import java.util.Random;

/** Prints the cases the assign-cookies row's ledger records. */
public final class AssignCookiesDemo {

    private AssignCookiesDemo() {
    }

    /** Runs the demo. */
    public static void main(String[] args) {
        int[] lessonGreed = {1, 2, 3};
        int[] lessonJar = {1, 1};
        AssignCookies.Run run = AssignCookies.assign(lessonGreed, lessonJar);
        System.out.println("lesson content " + run.content() + " spent " + run.spent() + " steps " + run.steps()
                + " search " + AssignCookies.bySearch(lessonGreed, lessonJar)
                + " brute " + AssignCookies.brute(lessonGreed, lessonJar));

        int[] enoughGreed = {1, 2};
        int[] enoughJar = {1, 2, 3};
        System.out.println("enough cookies content " + AssignCookies.assign(enoughGreed, enoughJar).content()
                + " steps " + AssignCookies.assign(enoughGreed, enoughJar).steps()
                + " search " + AssignCookies.bySearch(enoughGreed, enoughJar));

        int[] oneGreed = {1, 2, 3};
        int[] oneJar = {3};
        System.out.println("one big cookie content " + AssignCookies.assign(oneGreed, oneJar).content()
                + " steps " + AssignCookies.assign(oneGreed, oneJar).steps()
                + " search " + AssignCookies.bySearch(oneGreed, oneJar));

        int[] gapGreed = {10, 9, 8, 7};
        int[] gapJar = {5, 6, 7, 8};
        System.out.println("a gap content " + AssignCookies.assign(gapGreed, gapJar).content()
                + " steps " + AssignCookies.assign(gapGreed, gapJar).steps()
                + " search " + AssignCookies.bySearch(gapGreed, gapJar)
                + " brute " + AssignCookies.brute(gapGreed, gapJar));

        Random random = new Random(2111);
        int[] manyGreed = new int[100];
        int[] manyJar = new int[100];
        for (int i = 0; i < 100; i++) {
            manyGreed[i] = random.nextInt(50) + 1;
            manyJar[i] = random.nextInt(50) + 1;
        }
        AssignCookies.Run many = AssignCookies.assign(manyGreed, manyJar);
        System.out.println("a hundred children content " + many.content() + " steps " + many.steps()
                + " search " + AssignCookies.bySearch(manyGreed, manyJar));

        int[] thousandGreed = new int[1000];
        int[] thousandJar = new int[1000];
        for (int i = 0; i < 1000; i++) {
            thousandGreed[i] = random.nextInt(1000) + 1;
            thousandJar[i] = random.nextInt(1000) + 1;
        }
        AssignCookies.Run thousand = AssignCookies.assign(thousandGreed, thousandJar);
        System.out.println("a thousand children content " + thousand.content() + " steps " + thousand.steps()
                + " search " + AssignCookies.bySearch(thousandGreed, thousandJar));

        System.out.println("boats two people " + Q881.numRescueBoats(new int[] {1, 2}, 3)
                + " brute " + Q881.brute(new int[] {1, 2}, 3));
        System.out.println("boats three people " + Q881.numRescueBoats(new int[] {3, 2, 2, 1}, 3)
                + " brute " + Q881.brute(new int[] {3, 2, 2, 1}, 3));
        System.out.println("boats four people " + Q881.numRescueBoats(new int[] {3, 5, 3, 4}, 5)
                + " brute " + Q881.brute(new int[] {3, 5, 3, 4}, 5));

        System.out.println("pairs four " + Q561.arrayPairSum(new int[] {1, 4, 3, 2})
                + " brute " + Q561.brute(new int[] {1, 4, 3, 2}));
        System.out.println("pairs six " + Q561.arrayPairSum(new int[] {6, 2, 6, 5, 1, 2})
                + " brute " + Q561.brute(new int[] {6, 2, 6, 5, 1, 2}));
    }
}
