package atlas.hashing.adapters.custom;
import java.util.*;
import java.math.BigInteger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class CustomPracticeTest {
    private static int dominoOracle(int[][] a) {
        int result=0;
        for(int i=0;i<a.length;i++)for(int j=i+1;j<a.length;j++)
            if((a[i][0]==a[j][0]&&a[i][1]==a[j][1])||(a[i][0]==a[j][1]&&a[i][1]==a[j][0]))result++;
        return result;
    }
    private static boolean blocked(int[][] a,int x,int y) {
        for(int[] p:a)if(p[0]==x&&p[1]==y)return true;
        return false;
    }
    // Independent linear obstacle search and heading transition, no encoded state.
    private static int robotOracle(int[] commands,int[][] obstacles) {
        int x=0,y=0,dx=0,dy=1;long best=0;
        for(int c:commands) {
            if(c==-1) {int old=dx;dx=dy;dy=-old;}
            else if(c==-2) {int old=dx;dx=-dy;dy=old;}
            else for(int step=0;step<c;step++) {
                if(blocked(obstacles,x+dx,y+dy))break;
                x+=dx;y+=dy;best=Math.max(best,(long)x*x+(long)y*y);
            }
        }
        return Math.toIntExact(best);
    }
    // Exact cross products, rather than normalized directions or floating division.
    private static int lineOracle(int[][] a) {
        int best=a.length==0?0:1;
        for(int i=0;i<a.length;i++)for(int j=i+1;j<a.length;j++) {
            long dx=(long)a[j][0]-a[i][0],dy=(long)a[j][1]-a[i][1];
            if(dx==0&&dy==0)continue;
            int count=0;
            for(int[] p:a) {
                BigInteger lhs=BigInteger.valueOf(dx).multiply(BigInteger.valueOf((long)p[1]-a[i][1]));
                BigInteger rhs=BigInteger.valueOf(dy).multiply(BigInteger.valueOf((long)p[0]-a[i][0]));
                if(lhs.equals(rhs))count++;
            }
            best=Math.max(best,count);
        }
        if(a.length>0&&Arrays.stream(a).allMatch(p->Arrays.equals(p,a[0])))return a.length;
        return best;
    }
    @Test void randomizedOraclesAndNoMutation() {
        Random r=new Random(1128874149L);long checks=0;
        Domino1128 domino=new Domino1128();Robot874 robot=new Robot874();Line149 line=new Line149();
        for(int k=0;k<3000;k++) {
            int[][] d=new int[r.nextInt(35)][2];for(int[] p:d){p[0]=1+r.nextInt(9);p[1]=1+r.nextInt(9);}
            String before=Arrays.deepToString(d);int expected=dominoOracle(d);
            assertEquals(expected,domino.numEquivDominoPairs(d));assertEquals(expected,domino.numEquivDominoPairs(d));assertEquals(before,Arrays.deepToString(d));checks+=3;
            int[] commands=new int[r.nextInt(40)];for(int i=0;i<commands.length;i++){int v=r.nextInt(11);commands[i]=v<2?-1-v:v-1;}
            int[][] o=new int[r.nextInt(25)][2];for(int[] p:o){p[0]=r.nextInt(25)-12;p[1]=r.nextInt(25)-12;}
            String cb=Arrays.toString(commands),ob=Arrays.deepToString(o);int result=robotOracle(commands,o);
            assertEquals(result,robot.robotSim(commands,o));assertEquals(result,robot.robotSim(commands,o));assertEquals(cb,Arrays.toString(commands));assertEquals(ob,Arrays.deepToString(o));checks+=4;
            int[][] pts=new int[r.nextInt(10)][2];for(int[] p:pts){p[0]=r.nextInt(13)-6;p[1]=r.nextInt(13)-6;}
            String pb=Arrays.deepToString(pts);int most=lineOracle(pts);
            assertEquals(most,line.maxPoints(pts));assertEquals(most,line.maxPoints(pts));assertEquals(pb,Arrays.deepToString(pts));checks+=3;
        }
        System.out.println("custom practice independent checks: "+checks);
    }
    @Test void boundariesAndOfficialExamples() {
        Domino1128 d=new Domino1128();Robot874 r=new Robot874();Line149 l=new Line149();
        assertEquals(1,d.numEquivDominoPairs(new int[][]{{1,2},{2,1},{3,4},{5,6}}));
        int[][] many=new int[40000][2];for(int[] p:many)Arrays.fill(p,1);
        assertEquals(799980000,d.numEquivDominoPairs(many));
        assertEquals(25,r.robotSim(new int[]{4,-1,3},new int[0][2]));
        assertEquals(65,r.robotSim(new int[]{4,-1,4,-2,4},new int[][]{{2,4}}));
        assertEquals(36,r.robotSim(new int[]{6,-1,-1,6},new int[][]{{0,0}}));
        int[] longWalk=new int[5149];Arrays.fill(longWalk,9);longWalk[5148]=8;
        assertEquals(2147395600,r.robotSim(longWalk,new int[][]{{30000,30000}}));
        int[][] extreme={{Integer.MIN_VALUE,Integer.MIN_VALUE},{0,0},{Integer.MAX_VALUE,Integer.MAX_VALUE},{0,1}};
        assertEquals(lineOracle(extreme),l.maxPoints(extreme));
        int[][] all=new int[300][2];for(int i=0;i<all.length;i++){all[i][0]=i;all[i][1]=-2*i;}
        assertEquals(300,l.maxPoints(all));
        assertEquals(4,l.maxPoints(new int[][]{{1,1},{3,2},{5,3},{4,1},{2,3},{1,4}}));
    }
}
