package searchP1443;

/*
 * 开始看题，第一思路写了个DFS，不出所料交上去TLE了
 * 考虑剪枝，AC3个点
 * 深搜的问题出现在过程中出现大量无需进行搜索的点，而剪枝剪的并不完全
 * 为了避免这种情况，可以考虑BFS，即一次搜索搜索完当前所有节点再进行下一层搜索
 * 
 * 最简单的BFS是基于队列Queue的FIFO操作，记录当前层的节点数量然后遍历加入即可
 * 然鹅代码跑了30分，其余点MLE了（甚至和DFS做法TLE的点相同）
 * （所以我为什么要BFS（小声bb））
 * 
 * 思来想去可能是Java的Queue是基于List实现，而List的空间开销要高于Arrays
 * 最后没办法，伪双指针手动复现了FIFO操作，AC了
 * 
 * 最后其实还有问题，在AC的代码中，chooseLine的大小开始初始化为400^3，然后交的时候全MLE了
 * 自己稍微试了下，保证400\times 400大小棋盘的内存又不MLE的范围在6e6左右
 * 
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

//	AC代码
public class Main {
		public static int n,m,p=0;                                                                       
        public static int [] chooseLine;
        public static int [][] chessBroad;
        public static int [][] Actions = {{1,2},{1,-2},{-1,2},{-1,-2},
        								  {2,1},{2,-1},{-2,1},{-2,-1}};
    public static void main(String[] args) throws IOException {
        PrintWriter pw = new PrintWriter
        		(new OutputStreamWriter(System.out));
        Read in = new Read();
        n=in.nextInt();
        m=in.nextInt();
        int x=in.nextInt(),y=in.nextInt();
        chooseLine = new int [(int) 6e6+4];
        chessBroad=new int[n+1][m+1];
        Arrays.fill(chooseLine,-1);
        for(int [] row:chessBroad) {
        	Arrays.fill(row, -1);
        }
        chooseLine[p++]=x;
        chooseLine[p++]=y;
        bfs(2,0);
        for(int i=1;i<=n;++i) {
        	for(int j=1;j<=m;++j) {
        		pw.print(chessBroad[i][j]+" ");
        	}
        	pw.println();
        }
    	in.close();
        pw.flush();
    }
    
    public static void bfs(int curSize,int curSteps) {
    	if(chooseLine[p-1]==-1) {
    		return;
    	}
    	int p0=p,nextSize=0;
    	for(p0-=curSize;p0<p;) {
    		int px=chooseLine[p0],py=chooseLine[p0+1];
    		if(px<1 || py<1 || px>n || py>m || chessBroad[px][py]!=-1) {
    			p0+=2;
    			continue;
    		}
    		chessBroad[px][py]=curSteps;
        	if(p>=chooseLine.length) {
        		return;
        	}
        	for(int [] a:Actions) {
        		int nx=px+a[0],ny=py+a[1];
        		if(nx<1 || ny<1 || nx>n || ny>m || chessBroad[nx][ny]!=-1) {
        			continue;
        		}
        		chooseLine[p+nextSize]=nx;
        		++nextSize;
        		chooseLine[p+nextSize]=ny;
        		++nextSize;
        	}
        	p0+=2;
    	}
    	++curSteps;
    	if(nextSize==0) {
    		return;
    	}
    	p+=nextSize;
    	bfs(nextSize,curSteps);
    	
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


//	剪枝DFS：TLE

//public static void backTracking(int x, int y,int n,int m,int steps) {
//	// TODO 自动生成的方法存根
//	if(x<=0 || y<=0 || x>n || y>m || vis[x][y]) {
//		return;
//	}
//	if(chessBoard[x][y]!=-1 && chessBoard[x][y]<steps) {
//		return;
//	}
//	chessBoard[x][y]=steps;
//	vis[x][y]=true;
//	for(int [] a:Action) {
//		backTracking(x+a[0], y+a[1], n, m, steps+1);	
//	}
//	vis[x][y]=false;
//}

//	队列BFS：MLE

//public class Main {
//	public static int [][] Action= {{1,2},{2,1},{1,-2},{2,-1},
//									{-1,2},{-2,1},{-1,-2},{-2,-1}};
//	public static int [][] chessBoard;
//	public static boolean [][] vis;
//	public static Queue<Location> queue = new LinkedList<Location>();
//    public static void main(String[] args) throws IOException {
//        PrintWriter pw = new PrintWriter
//        		(new OutputStreamWriter(System.out));
//        Read in = new Read();
//        int n=in.nextInt(),m=in.nextInt();
//        Location loc =new Location(in.nextInt(),in.nextInt());
//        chessBoard=new int [n+1][m+1];
//        vis=new boolean[n+1][m+1];
//        for(int i=0;i<=n;++i) {
//        	for(int j=0;j<=m;++j) {
//        		chessBoard[i][j]=-1;
//        		vis[i][j]=false;
//        	}
//        }
//        chessBoard[loc.x][loc.y]=0;
//        queue.add(loc);
//        backTracking(n,m,0);
//        for(int i=1;i<=n;++i) {
//        	for(int j=1;j<=m;++j) {
//        		pw.print(chessBoard[i][j]+" ");
//        	}
//        	pw.println();
//        }
//    	in.close();
//        pw.flush();
//    }
//    
//	public static void backTracking(int n,int m,int steps) {
//	// TODO 自动生成的方法存根
//	if(queue.isEmpty()) {
//		return;
//	}
//	int curSize = queue.size();
//	 while(curSize-->0) {
//			Location curloc=queue.poll();
//			vis[curloc.x][curloc.y]=true;
//			chessBoard[curloc.x][curloc.y]=steps;
//			for(int [] a:Action) {
//				Location nextLoc = new Location(); 
//				nextLoc.x=curloc.x+a[0];
//				nextLoc.y=curloc.y+a[1];
//				if(nextLoc.x<=0 || nextLoc.y<=0 || nextLoc.x>n || nextLoc.y>m || vis[nextLoc.x][nextLoc.y] || 
//					(chessBoard[nextLoc.x][nextLoc.y]!=-1 &&chessBoard[nextLoc.x][nextLoc.y] <= steps)) {
//					continue;
//				}
//				queue.add(nextLoc);
//			}
//	 }
//	backTracking(n, m, steps+1);
//}
//    public static class Location{
//		public int x;
//		public int y;
//		public Location() {
//			
//		}
//		public Location(int x,int y) {
//			this.x=x;
//			this.y=y;
//		}
//	}