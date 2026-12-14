package atlas.window;

public final class MinimumCoverDemo {
    public static void main(String[] args) {
        String source="AAABBC",target="AABC";
        var answer=MinimumCoverWindow.shortest(source,target);
        System.out.println("source="+source+" target="+target+" answer="+answer);
        for(var step:MinimumCoverWindow.trace(source,target,20))System.out.println(step);
        System.out.println("noMatch="+MinimumCoverWindow.shortest("a","aa"));
        System.out.println("emptyTarget="+MinimumCoverWindow.shortest("abc",""));
        System.out.println("codePoints="+MinimumCoverWindow.shortest("\ud83d\ude00ab\ud83d\ude00","a\ud83d\ude00"));
    }
}
