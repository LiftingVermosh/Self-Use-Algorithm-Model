package searchP2895;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Main {
	public static int broad=302,resTime=Integer.MAX_VALUE;
	public static int [][] Pasture = new int [broad][broad];
	public static boolean [][] hasVisited = new boolean [broad][broad];
	public static int [][] Action = {{1,0},{0,-1},{-1,0},{0,1}};
	public static Queue<Coordinate> coordinates = new LinkedList<Main.Coordinate>();
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter
        		(new OutputStreamWriter(System.out));
        Read in = new Read();
        int m=in.nextInt();
        Coordinate start = new Coordinate(1,1);
        for(int [] i:Pasture) {
        	Arrays.fill(i, -1);
        }
        while(m-->0) {
        	int x=in.nextInt()+1,y=in.nextInt()+1,t=in.nextInt();
        	if(x>=broad || y>=broad) {
        		continue;
        	}
        	Pasture[x][y]=Pasture[x][y]==-1?t:Math.min(t, Pasture[x][y]);
			Pasture[x-1][y]=Pasture[x-1][y]==-1?t:Math.min(t, Pasture[x-1][y]);
			Pasture[x+1][y]=Pasture[x+1][y]==-1?t:Math.min(t, Pasture[x+1][y]);
			Pasture[x][y-1]=Pasture[x][y-1]==-1?t:Math.min(t, Pasture[x][y-1]);
			Pasture[x][y+1]=Pasture[x][y+1]==-1?t:Math.min(t, Pasture[x][y+1]);;			 				
        }
        coordinates.add(start);
        bfs(0);
//        for(int i=1;i<=6;++i) {
//        	for(int j=1;j<=6;++j) {
//        		pw.print(String.format("%3d", Pasture[i][j]));
//        	}
//        	pw.println();
//        }
        pw.println(resTime==Integer.MAX_VALUE?-1:resTime);
    	in.close();
        pw.flush();
    }
    
    public static void bfs(int curTime) {
    	while(!coordinates.isEmpty()) {
    		int size=coordinates.size();
    		while(size-->0) {
            	Coordinate curCoordinate = coordinates.poll();
            	if(curTime>=Pasture[curCoordinate.x][curCoordinate.y]) {
        			continue;
        		}
            	hasVisited[curCoordinate.x][curCoordinate.y]=true;;
            	for(int [] a:Action) {
            		int nx=curCoordinate.x+a[0],ny=curCoordinate.y+a[1];
                	if(nx<1 || ny<1 || nx>broad-1 || ny>broad-1 || hasVisited[nx][ny]) {
                		continue;
                	}
            		if(Pasture[nx][ny]==-1) {
            			hasVisited[nx][ny]=true;
            			resTime=Math.min(resTime, curTime+1);
            			return;
            		}
            		if(curTime>=Pasture[nx][ny]) {
            			continue;
            		}
        			hasVisited[nx][ny]=true;
        			Coordinate nextCoordinate = new Coordinate(nx, ny);
            		coordinates.add(nextCoordinate);
            	}
    		}
        	++curTime;
    	}
    	return;
    }
    public static class Coordinate{
    	public int x,y;
    	public Coordinate() {
    		
    	}
    	public Coordinate(int x,int y) {
    		this.x=x;
    		this.y=y;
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
