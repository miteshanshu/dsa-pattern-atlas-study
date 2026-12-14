package atlas.printing;

import java.util.ArrayList;
import java.util.List;

/** Loop oracle for the print-order lesson: the same answers without recursion. */
public final class PrintOrderOracle {
    private PrintOrderOracle() { }

    /** The numbers n down to 1 by a loop. */
    public static List<Integer> downByLoop(int n) {
        List<Integer> out = new ArrayList<>();
        for (int i = n; i >= 1; i--) out.add(i);
        return out;
    }

    /** The digits of n from left to right, read from its decimal string. */
    public static List<Integer> digitsByString(int n) {
        List<Integer> out = new ArrayList<>();
        for (char c : Integer.toString(n).toCharArray()) out.add(c - '0');
        return out;
    }

    /** The column title of n by repeated division, built from the right and reversed. */
    public static String titleByLoop(int n) {
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            n--;
            sb.append((char) ('A' + n % 26));
            n /= 26;
        }
        return sb.reverse().toString();
    }

    /** The column number of a title, the inverse of titleByLoop. */
    public static long numberOfTitle(String title) {
        long n = 0;
        for (char c : title.toCharArray()) n = n * 26 + (c - 'A' + 1);
        return n;
    }

    /** The English words of num by a loop over groups of three digits, written from the largest group down. */
    public static String wordsByGroups(int num) {
        if (num == 0) return "Zero";
        String[] small = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten", "Eleven", "Twelve",
            "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
        String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};
        String[] unit = {"", "Thousand", "Million", "Billion"};
        List<String> parts = new ArrayList<>();
        int group = 0;
        long rest = num;
        while (rest > 0) {
            int chunk = (int) (rest % 1000);
            rest /= 1000;
            if (chunk != 0) {
                List<String> w = new ArrayList<>();
                if (chunk >= 100) {
                    w.add(small[chunk / 100]);
                    w.add("Hundred");
                }
                int low = chunk % 100;
                if (low >= 20) {
                    w.add(tens[low / 10]);
                    if (low % 10 != 0) w.add(small[low % 10]);
                } else if (low > 0) {
                    w.add(small[low]);
                }
                if (!unit[group].isEmpty()) w.add(unit[group]);
                parts.add(0, String.join(" ", w));
            }
            group++;
        }
        return String.join(" ", parts);
    }

    /** The pairs-swapped list by relinking nodes in a loop with a dummy head. */
    public static ListNode swapByLoop(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode a = prev.next, b = a.next;
            a.next = b.next;
            b.next = a;
            prev.next = b;
            prev = a;
        }
        return dummy.next;
    }

    /** A list with the given values, one new node each. */
    public static ListNode build(int[] values) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    /** The values of a list from head to the end. */
    public static List<Integer> values(ListNode head) {
        List<Integer> out = new ArrayList<>();
        for (ListNode p = head; p != null; p = p.next) out.add(p.val);
        return out;
    }
}
