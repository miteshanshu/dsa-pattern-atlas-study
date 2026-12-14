package atlas.atdecode;

/** Prints the decode row's lesson, its shapes and the official examples of both practice problems. */
public final class DecodeDemo {
    private DecodeDemo() {
    }

    public static void main(String[] args) {
        String lesson = "3[a]2[bc]";
        DecodeResult brute = DecodeString.brute(lesson);
        DecodeResult stack = DecodeString.stack(lesson);
        System.out.println("lesson " + lesson);
        System.out.println("brute  gives " + brute.text() + " reads " + brute.reads() + " pushes " + brute.pushes() + " pops " + brute.pops());
        System.out.println("stack  gives " + stack.text() + " reads " + stack.reads() + " pushes " + stack.pushes() + " pops " + stack.pops() + " waiting " + stack.waiting());
        System.out.println("nested gives " + DecodeString.stack("3[a2[c]]").text());
        System.out.println("plain  gives " + DecodeString.stack("abc").text());
        System.out.println("mixed  gives " + DecodeString.stack("2[abc]3[cd]ef").text());
        System.out.println("388 first gives " + Q388.lengthLongestPath("dir\n\tsubdir1\n\tsubdir2\n\t\tfile.ext")
                + ", second gives " + Q388.lengthLongestPath("dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext")
                + ", third gives " + Q388.lengthLongestPath("a"));
        System.out.println("591 first gives " + Q591.isValid("<DIV>This is the first line <![CDATA[<div>]]></DIV>")
                + ", second gives " + Q591.isValid("<DIV>>>  ![cdata[]] <![CDATA[<div>]>]]>]]>>]</DIV>")
                + ", third gives " + Q591.isValid("<A>  <B> </A>   </B>"));
    }
}
