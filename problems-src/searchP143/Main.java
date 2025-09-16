package searchP143;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.Arrays;

public class Main {
	
	/** 类TSP问题，差别在于本题不要求返回原点
	 * 	数据规模不大，可以状压解决
	 * @reference novax
	 * @param n 奶酪总数量
	 * @param cheeseCoordinate[][] 原点(cheeseCoordinate[0][0] = (0,0))及各奶酪坐标
	 * @param eachDistance[][] 原点及各奶酪之间距离
	 * @param stateCompressdp[][] 状压数组
	 * @return res 吃掉所有奶酪需要的最小移动距离
	 */
	
    public static int n;
    public static double [][] cheeseCoordinate,eachDistance,stateCompressdp;
	public static void main(String[] args) throws IOException {
	    PrintWriter pw = new PrintWriter
	    		(new OutputStreamWriter(System.out));
	    Read in = new Read();
	    
	    //奶酪总数 && 初始化
	    int n=in.nextInt();
	    double res = Double.MAX_VALUE;
	    cheeseCoordinate = new double[n+1][2];
	    eachDistance = new double [n+1][n+1];
	    stateCompressdp = new double [n+1][1<<n+1];
	    
	    //初始化状压DP数组为最大值
	    for(double [] i:stateCompressdp) {
	    	Arrays.fill(i, Double.MAX_VALUE);
	    }
	    
	    //原点 && 奶酪坐标
	    cheeseCoordinate[0][0]=cheeseCoordinate[0][1]=0;
	    for(int i=1;i<=n;++i) {
	    	cheeseCoordinate[i][0]=in.nextDouble();
	    	cheeseCoordinate[i][1]=in.nextDouble();
	    }
	    
	    //每个奶酪之间距离
	    for(int i=0;i<=n;++i) {
	    	for(int j=i+1;j<=n;++j) {
	    		eachDistance[i][j]=eachDistance[j][i]=computeDistance(i, j);
	    	}
	    }
	    
	    //初始化:原点直达目标奶酪的距离为eachDistance[0][i]
	    for(int i=1;i<=n;++i) {
	    	stateCompressdp[i][1<<(i-1)]=eachDistance[0][i];
	    }
	    
	    //状态转移
	    	//第一层：遍历所有可能的状态——n块奶酪，每一块选与不选，合计2^n种状态
	    for(int i=1;i<(1<<n);++i) {
	    	//第二层：遍历所有奶酪
	    	for(int j=1;j<=n;++j) {
	    		//当前奶酪在状态中不选的话则跳过
	    		//筛选原理是1左移j次生成j位2进制数10...0(j-1个0)后与当前状态数进行与运算
	    		//与运算：同1异0
	    		if((i&(1<<(j-1)))==0) {
	    			continue;
	    		}
	    		//第三层，遍历余下奶酪
	    		for(int k=1;k<=n;++k) {
	    			//同第二层相关部分，当前奶酪不选或是奶酪j则跳过
	    			if(j==k || (i&(1<<(k-1)))==0) {
	    				continue;
	    			}
	    			//状态转移方程：sCdp[j][i]=min(sCdp[j][i],sCdp[k][i-(1<<(j-1)))]+eD[j][k]
	    			//其意为：在i状态下原点到第j块奶酪的最短距离为——
	    			//途径第k块奶酪？是/否
	    			//	是：将i状态下原点到第k块奶酪的最短距离与第j块、第k块奶酪之间的距离相加
	    			//	否：原距离
	    			//比较取最小值
		    		stateCompressdp[j][i]
		    				=Math.min(stateCompressdp[j][i],
		    				stateCompressdp[k][i-(1<<(j-1))]+eachDistance[j][k]);
	    		}
	    	}
	    }
	    
	    //计算最终结果：遍历在第i块奶酪作为终点时的最短距离，对应状态数为 
	    //	(1<<n)-1 <=> 01...1(n个1)
	    //	即所有奶酪都取一遍
	    for(int i=1;i<=n;++i) {
	    	res=Math.min(res,stateCompressdp[i][(1<<n)-1]);
	    }
	    //输出
	    pw.println(String.format("%.2f", res));
	    
		in.close();
	    pw.flush();
    }
    
	public static double computeDistance(int x,int y) {
		return Math.sqrt((cheeseCoordinate[x][0]-cheeseCoordinate[y][0])*(cheeseCoordinate[x][0]-cheeseCoordinate[y][0])+
						((cheeseCoordinate[x][1]-cheeseCoordinate[y][1])*(cheeseCoordinate[x][1]-cheeseCoordinate[y][1])));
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
