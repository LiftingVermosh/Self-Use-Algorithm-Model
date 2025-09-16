package graphP3916;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;


public class Main {
    private static int n,m;
    private static int[] A; // 存储每个节点的最终值
    private static ArrayList<ArrayList<Integer>> graph; // 使用List存储图

    public static void main(String[] args) throws IOException {
    	PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in  = new Read();
        
        n=in.nextInt();
        m=in.nextInt();

        A = new int[n + 1];
        graph = new ArrayList<>();
        for (int i=0;i<=n;i++) {
        	graph.add(new ArrayList<>());
        }

        for (int i=0;i<m;i++) {
            int u = in.nextInt();
            int v = in.nextInt();
            graph.get(v).add(u); // 反向建边
        }

        for (int i=n; i>=1; i--) {
            if (A[i]==0) {
                dfs(i, i);
            }
        }

        for (int i = 1; i <= n; i++) {
            pw.print(A[i] + " ");
        }
        pw.flush();
    }

    private static void dfs(int x, int d) {
        if (A[x]!=0) {
        	return;
        }
        A[x]=d;
        for (int neighbor:graph.get(x)) {
            dfs(neighbor, d);
        }
    }
    
	public static class Read{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StreamTokenizer tk = new StreamTokenizer(br);
		public int nextInt() throws IOException{
			tk.nextToken();
			return (int)tk.nval;
		}		
		public long nextLong() throws IOException{
			tk.nextToken();
			return (long)tk.nval;
		}
		public double nextDouble() throws IOException{
			tk.nextToken();
			return (double)tk.nval;
		}
		public void close() throws IOException{
			br.close();
		}
	}
}
