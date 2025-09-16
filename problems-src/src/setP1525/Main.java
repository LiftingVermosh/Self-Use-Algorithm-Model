package setP1525;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
	public static int [] porsionA,porsionB,rankA,rankB;
	public static int n,m;
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		n=in.nextInt();
		m=in.nextInt();
		int [][] p = new int [m][3];
//		System.out.println(n+" "+m);
		for(int i=0;i<m;++i) {
			p[i][0]=in.nextInt();
			p[i][1]=in.nextInt();
			p[i][2]=in.nextInt();

//			System.out.println(p[i][0]+" "+p[i][1]+" "+p[i][2]);
		}
		porsionA = new int [n+1];
		porsionB = new int [n+1];
		rankA = new int [n+1];
		rankB= new int [n+1];
		for(int i=0;i<=n;++i) {
			porsionA[i]=i;
			rankA[i]=rankB[i]=1;
		}

		Arrays.sort(p,(int [] o1,int [] o2)->{
			return o1[2]-o2[2];
		});
		for(int i=0;i<=m;++i) {
			if(i==m) {
				break;
			}
			if(isconnected(p[i][0], p[i][1])) {
				pw.println(p[i][2]);
				for(int j:porsionA) {
					pw.print(j+" ");
				}
				pw.flush();
				return ;
			}else {
				if(porsionB[p[i][0]]==0) {
					porsionB[p[i][0]]=p[i][1];
				}else {
					union(p[i][1], porsionB[p[i][0]]);
				}
				if(porsionB[p[i][1]]==0) {
					porsionB[p[i][1]]=p[i][0];
				}else {
					union(p[i][0], porsionB[p[i][1]]);
				}
			}
		}
		pw.println(0);
		in.close();
		pw.flush();
	}
	
	public static int find(int x) {
		if(porsionA[x]==x) {
			return x;
		}
		return porsionA[x]=find(porsionA[x]);
	}
	
	public static void union(int x,int y) {
		int rootX=find(x),rootY=find(y);
		if(rootX!=rootY) {
			if(rankA[rootX]>rankA[rootY]) {
				porsionA[rootY]=rootX;
			}else if(rankA[rootX]<rankA[rootY]) {
				porsionA[rootX]=rootY;
			}else {
				porsionA[rootY]=rootX;
				++rankA[rootX];
			}
		}
	}
	
	public static boolean isconnected(int x,int y) {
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
