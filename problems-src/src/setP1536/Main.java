package setP1536;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.LinkedList;

public class Main {
	public static int n,m;
	public static int [] parents,rank;
	public static LinkedList<Integer> res =new LinkedList<Integer>();
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
        //奇怪的Java读取方式增加了
		while(true) {
			n=in.nextInt();
			if(n==0) {
				for(int i:res) {
					pw.println(i);
				}
				in.close();
				pw.flush();
				return;
			}
			m=in.nextInt();
			parents = new int [n+1];
			rank = new int [n+1];
            //并查集初始化
			for(int i=0;i<=n;++i) {
				parents[i]=i;
				rank[i]=1;
			}
            //O(n^2)优化
            //最简单的思路似乎是维护完并查集后对每个结点进行检查，但是双重循环的复杂度来到了O(n^2)
            //不妨从反面出发，记录已经相连的节点hasConnected(这在读取的时候很容易做到)，那么需要修的路(即连接未相连的点)的数量就为n-hasConnected=needToBuild-1了
			int needToBuild=n;
			while(m-->0) {
				int v1=in.nextInt(),v2=in.nextInt();
				if(!isConnected(v1, v2)) {
					--needToBuild;
					union(v1, v2);
				}
			}
			res.add(needToBuild-1);
		}
	}

    //路径压缩并查集
	public static int find(int x) {
	    if (parents[x]!=x) {
	        parents[x]=find(parents[x]);
	    }
	    return parents[x];
	}

    //合并
	public static void union(int x,int y) {
		int rootX=find(x),rootY=find(y);
		if(rootX!=rootY) {
			if(rank[x]>rank[y]) {
				parents[rootY]=parents[rootX];
			}else if(rank[x]<rank[y]) {
				parents[rootX]=parents[rootY];
			}else {
				parents[rootY]=rootX;
				++rank[rootX];
			}
		}
	}

    //判断是否有LCA
	public static boolean isConnected(int x,int y) {
		return find(x)==find(y);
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