package binarySearchTreeP5076;
/*
 *您需要写一种数据结构，来维护一些数（都是绝对值 10e9 以内的数）的集合，最开始时集合是空的。其中需要提供以下操作，操作次数 q 不超过 10e4：
 *
 *1. 定义数 x 的排名为集合中小于 x 的数的个数 +1。查询数 x 的排名。（注意 x 不一定在集合里）。
 *2. 查询排名为 x 的数。保证集合里至少有 x 个数。
 *3. 求 x 的前驱（前驱定义为小于 x，且最大的数）。若不存在则输出 -2147483647。
 *4. 求 x 的后继（后继定义为大于 x，且最小的数）。若不存在则输出 2147483647。
 *5. 插入一个数 x。
 *
 *[注]：本题保证在保证执行 1,3,4 操作时，集合中有至少一个元素,对于操作 5 ，保证插入前 x 不在集合中。
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StreamTokenizer;
import java.util.ArrayList;

public class Main {
	/* @Method main() 主函数，实现Inquire操作
	 * @param q Inquire次数
	 * @prama trees 二叉搜索树
	 * @prama res Inquire结果列表
	 * @prama op 单次问询操作类型
	 * @prama x 单次问询操作参数
	 */
	public static void main(String [] args) throws IOException{
		//快读快写部分
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(System.out));
		Read in = new Read();
		int q = in.nextInt();
		BinarySearchTree trees = new BinarySearchTree();
		ArrayList<Integer> res = new ArrayList<Integer>();
		while(q-->0) {
			int op = in.nextInt();
			int x = in.nextInt();
			if(op==5) {								//操作5:插入
				trees.insert(x);
			}else if(op==1) {						//操作1：查询数x的排名
				ArrayList<Integer> curList = trees.toList();
				int cnt=1;
				pw.println(curList.toString());
				for(int i=0;i<curList.size();++i) {
					if(curList.get(i)<x) {
						++cnt;
						continue;
					}
					break;
				}
				
				res.add(cnt);
				
			}else if(op==2) {						//操作2：查询排名x的数
				ArrayList<Integer> curList = trees.toList();
				pw.println(curList.toString());
				res.add(curList.get(x));
			}else if(op==3) {						//操作3：查询数x的最大前置
				res.add(trees.findPre(x));
			}else if(op==4) {						//操作4：查询数x的最小后置
				res.add(trees.findPost(x));
			}
		}
		for(int i:res) {
			pw.println(i);
		}
		in.close();
		pw.flush();
	}
	
	/*
	 * @Class TreeNode 树节点：二叉搜索树的节点实现类
	 * @parma val 节点值
	 * @parma cnt 当前节点出现次数
	 * @parma leftChild 左孩子
	 * @parma rightChild 右孩子
	 */
	public static class TreeNode{
		public int val,cnt;
		public TreeNode leftChild,rightChild;
		public 	TreeNode(int val) {
			this.val=val;
			this.cnt=1;
		}
	}
	
	/*
	 * @Class BinarySearchTree 二叉搜索树
	 * @parma Root 预实例化根节点
	 * @parma resList 当前二叉搜索树中序遍历结果列表
	 */
	public static class BinarySearchTree{
		TreeNode Root;
		static ArrayList<Integer> resList = new ArrayList<Integer>();
		
		/*
		 * @Method BinarySearchTree() 空参构造
		 */
		public BinarySearchTree() {
			Root=null;
		}
		
		/*
		 * @Method BinarySearchTree() 含参构造
		 */
		public void insert(int v) {
			Root=insertSec(Root, v);
			return;
		}
		
		/*
		 * @Method remove() 删除操作的外部调用口
		 */
		public void remove(int v) {
			Root=removeSec(Root, v);
			return;
		}
		
		/*
		 * @Method findPre() 查询前置操作的外部调用口
		 */
		public int findPre(int v) {
			Root=findPreSec(Root,v);
			return Root.val;
		}
		
		/*
		 * @Method findPost() 查询后置操作的外部调用口
		 */
		public int findPost(int v) {
			Root=findPostSec(Root,v);
			return Root.val;
		}
		
		/*
		 * @Method find() 查询操作的外部调用口
		 */
		public int find(int v) {
			Root=findSec(Root,v);
			return Root.val;
		}
		
		/*
		 * @Method toList() 前序遍历二叉搜索树的外部调用口
		 */
		public ArrayList<Integer> toList() {
			resList=toListSec(Root);
			return resList;
		}
		
		/*
		 * @Method insertSec() 插入函数
		 */
		private static TreeNode insertSec(TreeNode Root,int v) {
			if(Root==null) {
				Root = new TreeNode(v);
				return Root;
			}
			if(Root.val<v) {
				insertSec(Root.rightChild,v);
			}else if(Root.val>v) {
				insertSec(Root.leftChild, v);
			}else {
				++Root.cnt;
			}
			return Root;
		}
		
		/*
		 * @Method removeSec() 删除函数
		 */
		private static TreeNode removeSec(TreeNode Root,int v) {
			if(Root==null) {
				return Root;
			}
			if(Root.val<v) {
				Root.rightChild=removeSec(Root.rightChild, v);
			}else if(Root.val>v) {
				Root.leftChild=removeSec(Root.leftChild, v);
			}else {
				if(Root.leftChild==null) {
					return Root.rightChild;
				}else if(Root.rightChild==null) {
					return Root.leftChild;
				}
				Root.val=minValue(Root.rightChild);
				Root.rightChild=removeSec(Root.rightChild, Root.val);
			}
			return Root;
		}
		
		/*
		 * @Method minValue() 查询最小值函数
		 */
		private static int minValue(TreeNode Root) {
			int min=Root.val;
			while(Root.leftChild!=null) {
				min=Root.leftChild.val;
				Root=Root.leftChild;
			}
			return min;
		}
		
		/*
		 * @Method findSec() 查询函数
		 */
		public static TreeNode findSec(TreeNode Root,int v) {
			if(Root==null || Root.val==v) {
				return Root;
			}
			if(Root.val>v) {
				return findSec(Root.leftChild, v);
			}
			return findSec(Root.rightChild, v);
		}
		
		/*
		 * @Method findPreSec() 查询前置函数
		 */
		private static TreeNode findPreSec(TreeNode Root,int v) {
			if(Root==null) {
				return new TreeNode(Integer.MIN_VALUE);
			}
			if(Root.val>v) {
				return Root.leftChild.val>=v?Root:findPreSec(Root.leftChild, v);
			}else if(Root.val<v) {
				return Root.rightChild.val<=v?Root:findPreSec(Root.rightChild, v);
			}
			return Root;
		}
		
		/*
		 * @Method findPostSec() 查询后置函数
		 */
		private static TreeNode findPostSec(TreeNode Root,int v) {
			if(Root==null) {
				return new TreeNode(Integer.MAX_VALUE);
			}
			if(Root.val>v) {
				return Root.leftChild.val>=v?findPostSec(Root.leftChild, v):Root;
			}else if(Root.val<v) {
				return Root.rightChild.val<=v?findPostSec(Root.rightChild, v):Root;
			}
			return Root;
		}
		
		/*
		 * @Method toListSec() 前序遍历二叉搜索树
		 */
		private static ArrayList<Integer> toListSec(TreeNode Root){
			if(Root!=null) {
				toListSec(Root.leftChild);
				resList.add(Root.val);
				toListSec(Root.rightChild);
			}
			return resList;
		}
	}
	
	/*
	 * @Class Read 快读类
	 */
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
