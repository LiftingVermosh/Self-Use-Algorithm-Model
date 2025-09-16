package searchP1605;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static int [][] Action = {{0,1},{0,-1},{-1,0},{1,0}},Maze;
	public static boolean [][] hasVisited;
	public static int n,m,res=0;
	public static void main(String[] args) throws IOException {
	    PrintWriter pw = new PrintWriter
	    		(new OutputStreamWriter(System.out));
	    Read in = new Read();
	    n=in.nextInt();m=in.nextInt();
	    int t=in.nextInt();
	    Maze = new int [n+1][m+1];
	    hasVisited = new boolean [n+1][m+1];
	    for(int i=0;i<=n;++i) {
			for(int j=0;j<=m;++j) {
				hasVisited[i][j]=false;
				Maze[i][j]=0;
			}
	    }
	    int sx=in.nextInt(),sy=in.nextInt();
	    Maze[sx][sy]=0;Maze[in.nextInt()][in.nextInt()]=1;
	    while(t-->0) {
	    	Maze[in.nextInt()][in.nextInt()]=-1;
	    }
	    dfs(sx, sy);
	    pw.println(res);
		in.close();
	    pw.flush();
    }
	
	public static void dfs(int curX,int curY) {
		if(Maze[curX][curY]==1) {
			++res;
			return;
		}
		for(int[] a:Action) {
			int nextX=curX+a[0],nextY=curY+a[1];
			if(nextX<1 || nextY<1 || nextX>n || nextY>n 
					|| Maze[nextX][nextY]==-1 || hasVisited[nextX][nextY]) {
				continue;
			}
			hasVisited[curX][curY]=true;
			dfs(nextX, nextY);
			hasVisited[curX][curY]=false;
		}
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
