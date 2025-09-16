package searchAdvanceP1120;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;

public class Main {
	public static final int MAXLL = 51;
	public static int totalLength;
	public static int [] pieces = new int [MAXLL];
	public static int [][] piecesNum;
	public static boolean alreadyMatched = false;
	public static void main(String [] args) throws IOException{
	    PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
	    Read in = new Read();
	    int n = in.nextInt(), curTarget = 0, size =0;
	    // 数据读入 桶排
	    for(int i = 0; i < n; ++i) {
	        int curPieceLength = in.nextInt();
	        if(curPieceLength >= MAXLL) {
	            continue;
	        }
	        if(pieces[curPieceLength] == 0) {
	            ++size;
	        }
	        totalLength += curPieceLength;
	        ++pieces[curPieceLength];
	        curTarget = Math.max(curTarget, curPieceLength);
	    }

	    piecesNum = new int [size+1][2];
	    size = 1;
	    // 排序压缩
	    for(int i = MAXLL - 1; i > 0; --i) {
	        if(pieces[i] == 0) {
	            continue;
	        }
	        piecesNum[size][0] = i;
	        piecesNum[size++][1] = pieces[i];
	    }
	    // 尝试匹配
	    boolean found = false;
	    while(!found) {
	        if(curTarget > totalLength / 2) {
	            break;
	        }
	        while(totalLength % curTarget != 0) {
	            ++curTarget;
	        }
	        found = tryToMatch(curTarget, 0, totalLength / curTarget, piecesNum.length - 1);
	        if(found) {
	            break;
	        }
	        ++curTarget; // 确保继续更新 curTarget
	    }
	    // 输出结果
	    pw.println(curTarget>totalLength / 2 ? totalLength : curTarget);
	    in.close();
	    pw.flush();
	}

	public static boolean tryToMatch(int target, int curLength,
	        int needJointNums, int curLoc) {
	    // 总长 - 已匹配 = 目标 说明只剩一根无需再配；直接返回当前长度作为结果
	    if(needJointNums == 1) {
	        return true;
	    }
	    // 达到目标长度则重置进行下一根木棍拼接
	    if(curLength == target) {
	        return tryToMatch(target, 0, needJointNums - 1, piecesNum.length - 1);
	    }
	    for(int l = curLoc; l > 0; --l) {
	        if(piecesNum[l][1] == 0 || curLength + piecesNum[l][0] > target) {
	            continue;
	        }
	        --piecesNum[l][1];
	        if(tryToMatch(target, curLength + piecesNum[l][0], needJointNums, l)) {
	            return true;
	        }
	        ++piecesNum[l][1];
	        if(curLength == 0 || curLength + piecesNum[l][0] == target) {
	            return false;
	        }
	    }
	    return false;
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