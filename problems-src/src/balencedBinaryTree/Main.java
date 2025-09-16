package balencedBinaryTree;

public class Main {
	public static class BalancedBianryTree{
		public int val;
		public BalancedBianryTree leftChild,rightChild;
		public static BalancedBianryTree Root;
		public BalancedBianryTree() {
			Root.val=-1;
			Root.leftChild=Root;
			Root.rightChild=Root;
		}
		public BalancedBianryTree(int v) {
			this.val=v;
			this.leftChild=this;
			this.rightChild=this;
		}
		public BalancedBianryTree(int v,BalancedBianryTree l,BalancedBianryTree r) {
			this.val=v;
			this.leftChild=l;
			this.rightChild=r;
		}
		public BalancedBianryTree(int v,BalancedBianryTree b) {
			this.val=v;
			if(b.val>v) {
				this.rightChild=b;
				this.leftChild=null;
			}else if(b.val<v){
				this.leftChild=b;
				this.rightChild=null;
			}
		}
		public static BalancedBianryTree find(int v) {
			BalancedBianryTree p = Root;
			while(p!=null) {
				if(p.val==v) {
					return p;
				}else if(p.val<v) {
					p=p.leftChild;
				}else {
					p=p.rightChild;
				}
			}
			return null;
		}
		public void insert(int v) {
			BalancedBianryTree p = Root;
			while(p.leftChild!=null || p.rightChild!=null) {
				if(p.leftChild!=null && p.leftChild.val>v) {
					p=p.leftChild;
				}else if(p.leftChild!=null && p.leftChild.val<v){
					BalancedBianryTree b = new BalancedBianryTree(v);
					b.leftChild=p.leftChild;
					p.leftChild=b;
					return;
				}
			}
		}
	}
}
