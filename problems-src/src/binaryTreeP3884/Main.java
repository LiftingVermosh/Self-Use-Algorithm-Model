package binaryTreeP3884;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;
public class Main {
	public static int n,depth=0,width=0;
	public static int [][] binaryTrees;
	public static int [] parents,preDepth,preWidth;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int n = in.nextInt(),x,y,x0,y0,ast=0,lca=-1;
		boolean hasSwaped=false;
		binaryTrees = new int [n+1][2];
		parents = new int [n+1];
		preDepth = new int [n+1];
		for(int i=1;i<=n;++i) {
			parents[i]=-1;
			preDepth[i]=-1;
		}
		preDepth[1]=1;
		for(int [] i :binaryTrees) {
			Arrays.fill(i, -1);
		}
		while(n-->1) {
			int root = in.nextInt();
			int child = in.nextInt();
			parents[child]=root;
			if(binaryTrees[root][0]==-1) {
				binaryTrees[root][0]=child;
			}else {
				binaryTrees[root][1]=child;
				}
		}
		
		x=in.nextInt();
		y=in.nextInt();

		dfsForDepth(1, 1);
		preWidth = new int [depth+1];
		for(int i=1;i<preDepth.length;++i) {
			++preWidth[preDepth[i]];
			width=Math.max(preWidth[preDepth[i]], width);
		}
		pw.println(depth);
		pw.println(width);
		
		//保证x<y
		if(preDepth[x]>preDepth[y]) {
			int t=x;
			x=y;
			y=t;
			hasSwaped=true;
		}
		
		y0=y;
		x0=x;
		
		for(int i=0;i<preDepth[y]-preDepth[x];++i) {
			y0=parents[y0];
		}
		
		//因为有向，所以需要考虑起点终点
		//如果x为y的双亲
		//	如果交换，则原本x>y，由叶向根，距离为2*(preDepth[y]-preDepth[x])
		//	如果未交换，则由根向叶，距离为preDepth[y]-preDepth[x];
		if(y0==x0) {
			pw.println(hasSwaped?2*(preDepth[y]-preDepth[x]):preDepth[y]-preDepth[x]);
			return;
		}
		
		//如果不为双亲，找到最近的公共祖先
		//	如果交换，则原本x>y,距离为2*preDpth[y]+preDepth[x];
		//	如果未交换，则原本x<y,距离为2*preDepth[x]+preDepth[y];
		while(parents[x0]!=-1 || parents[x0]!=parents[y0]) {
			x0=parents[x0];
			y0=parents[y0];
			++ast;
		}
		//计算最近公共祖先深度
		lca=preDepth[x]-ast;
		pw.println(hasSwaped?2*(preDepth[y]-lca)+(preDepth[x]-lca):2*(preDepth[x]-lca)+(preDepth[y]-lca));
		
		in.close();
		pw.flush();
	}
	
	public static void dfsForDepth(int x,int curDepth) {
		preDepth[x]=curDepth;
		if(binaryTrees[x][0]!=-1) {
			dfsForDepth(binaryTrees[x][0], curDepth+1);
		}
		if(binaryTrees[x][1]!=-1) {
			dfsForDepth(binaryTrees[x][1], curDepth+1);
		}
		if(binaryTrees[x][0]==-1 && binaryTrees[x][1]==-1){
			depth=Math.max(depth, curDepth);
			return;			
		}
	}
	
	public static int find(int [] parents,int x) {
		if(parents[x]==-1) {
			return x;
		}
		return find(parents, parents[x]);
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
