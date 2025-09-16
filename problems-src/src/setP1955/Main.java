package setP1955;

/*
 * 在实现程序自动分析的过程中，常常需要判定一些约束条件是否能被同时满足。
 * 考虑一个约束满足问题的简化版本：假设 x_1,x_2,x_3代表程序中出现的变量，
 * 给定n个形如 x_i=x_j 或 x_i\neq x_j 的变量相等/不等的约束条件，
 * 请判定是否可以分别为每一个变量赋予恰当的值，使得上述所有约束条件同时被满足。
 * 例如，一个问题中的约束条件为：
 * x_1=x_2,x_2=x_3,x_3=x_4,x_4\neq x_1，
 * 这些约束条件显然是不可能同时被满足的，因此这个问题应判定为不可被满足。
 * 现在给出一些约束满足问题，请分别对它们进行判定。
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.HashSet;

public class Main {
	public static int [] parents= new int [(int)1e5+1],rank = new int [(int)1e5+1];
	public static int [][] neqActions = new int [(int)1e5+1][2];
	public static HashSet<Integer> curNums = new HashSet<Integer>();
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int t = in.nextInt();
		boolean hasCollsion = false;
		while(t-->0) {
			curNums.clear();
			for(int i=0;neqActions[i][0]!=0;++i) {
				neqActions[i][0]=neqActions[i][1]=0;
			}
			int n=in.nextInt(),q=0;
			while(n-->0) {
				int a =in.nextInt(),b=in.nextInt();
				if(!curNums.contains(a)) {
					curNums.add(a);
					parents[hashNum(a)]=a;
					rank[hashNum(a)]=1;
				}				
				if(!curNums.contains(b)) {
					curNums.add(b);
					parents[hashNum(b)]=b;
					rank[hashNum(b)]=1;
				}
				int e = in.nextInt();
				if(e==0) {
					neqActions[q][0]=a;
					neqActions[q++][1]=b;
				}else {
					union(a, b);
				}
				for(int i=0;neqActions[i][0]!=0;++i) {
					if(isConnected(neqActions[i][0], neqActions[i][1])) {
						hasCollsion=true;
						break;
					}
				}
			}
			if(hasCollsion) {
				pw.println("NO");
			}else {
				pw.println("YES");
			}
			hasCollsion=false;
		}
		in.close();
		pw.flush();
	}
	
	public static int hashNum(int x) {
		return (x^(x>>16))%99991;
	}
	
	public static int find(int x,int i) {
		if(parents[i]==x) {
			return parents[i];
		}
		return parents[i]=find(parents[i],hashNum(parents[i]));
	}
	
	public static boolean isConnected(int x,int y) {
		return find(x, hashNum(x))==find(y, hashNum(y));
	}
	public static void union (int x,int y) {
		int rootx=find(x, hashNum(x)),rooty=find(y, hashNum(y));
		if(rootx!=rooty) {
			if(rank[rootx]>rank[rooty]) {
				parents[rooty]=rootx;
			}else if(rank[rootx]<rank[rooty]) {
				parents[rootx]=rooty;
			}else {
				parents[rooty]=rootx;
				++rank[rootx];
			}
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
