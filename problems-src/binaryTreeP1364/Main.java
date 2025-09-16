package binaryTreeP1364;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
	public static void main(String [] args) throws IOException{
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int res = Integer.MAX_VALUE,n = in.nextInt(),p=0;
		int [][] adjacencyMatrix = new int [n][n];
		int [] roots = new int [n];
		for(int [] i:adjacencyMatrix) {
			Arrays.fill(i, 101);
		}
		
		while(p<n) {
			roots[p]=in.nextInt();
			adjacencyMatrix[p][p]=0;
			int l = in.nextInt()-1,
				r = in.nextInt()-1;
			if(l>=0) {
				adjacencyMatrix[p][l]=adjacencyMatrix[l][p]=1;
			}
			if(r>=0) {
				adjacencyMatrix[p][r]=adjacencyMatrix[r][p]=1;
			}
			++p;
		}
		
		adjacencyMatrix=floyd(adjacencyMatrix);
		
		for(int i=0;i<n;++i) {
			int ans=0;
			for(int j=0;j<n;++j) {
				ans+=adjacencyMatrix[i][j]*roots[j];
			}
			res=Math.min(res,ans);
		}
		
		pw.println(res);
		
		in.close();
		pw.flush();
	}
	
	public static int [][] floyd(int [][] graphMatrix){
		int n =graphMatrix.length;
		for(int k=0;k<n;++k) {
			for(int i=0;i<n;++i) {
				if(k!=i) {
					for(int j=0;j<n;++j) {
						if(graphMatrix[i][k]!=101 && graphMatrix[k][j]!=101 
						   && graphMatrix[i][j]>graphMatrix[i][k]+graphMatrix[k][j]) {
							graphMatrix[i][j]=graphMatrix[i][k]+graphMatrix[k][j];
						}
					}
				}
			}
		}
		return graphMatrix;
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
