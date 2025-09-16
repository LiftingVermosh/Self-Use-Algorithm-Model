package searchP1135;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;


public class Main {
	public static int [][] reachableFloor;
	public static int [][] memo;						//记忆化搜索
	public static int resSteps=Integer.MAX_VALUE,n;
	public static Set<Integer> hasVisitedFloor = new HashSet<Integer>(); 
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter
        		(new OutputStreamWriter(System.out));
        Read in = new Read();
        n=in.nextInt();
        int startFloor=in.nextInt(),targetFloor=in.nextInt();
        reachableFloor=new int [n+1][2];
        memo = new int[n + 1][n + 1];
        for (int i = 0; i <= n; ++i) {
            Arrays.fill(memo[i], -1); 
        }
        for(int i=1;i<=n;++i) {
        	reachableFloor[i][0]=in.nextInt();
        	reachableFloor[i][1]=-reachableFloor[i][0];
        }
        dfs(startFloor,targetFloor,0);
        pw.println(resSteps==Integer.MAX_VALUE?-1:resSteps);
    	in.close();
        pw.flush();
    }
    
    public static void dfs(int curFloor,int targetFloor,int curSteps) {
    	if(curFloor==targetFloor) {
    		resSteps=Math.min(curSteps, resSteps);
    		return;
    	}
    	if(hasVisitedFloor.contains(curFloor)) {
    		return;
    	}
    	if (memo[curFloor][curSteps] != -1) { // 如果已经计算过这个状态，直接返回
            resSteps = Math.min(resSteps, memo[curFloor][curSteps]);
            return;
        }
		hasVisitedFloor.add(curFloor);
    	for(int i=0;i<2;++i) {
    		int nextFloor=curFloor+reachableFloor[curFloor][i];
    		if(nextFloor>n || nextFloor<1) {
    			continue;
    		}
    		++curSteps;
    		dfs(nextFloor, targetFloor, curSteps);
    		--curSteps;
    	}
    	hasVisitedFloor.remove(curFloor);
        memo[curFloor][curSteps] = resSteps;
    }
	public static class Read {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer tk = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

        public int nextInt() throws IOException {
            tk.nextToken();
            return (int) tk.nval;
        }

        public long nextLong() throws IOException {
            tk.nextToken();
            return (long) tk.nval;
        }

        public double nextDouble() throws IOException {
            tk.nextToken();
            return (double) tk.nval;
        }

        public void close() throws IOException {
            br.close();
        }
    }
}
