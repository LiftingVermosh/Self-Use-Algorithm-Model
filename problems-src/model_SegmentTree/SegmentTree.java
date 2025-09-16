package model_SegmentTree;

public class SegmentTree {
	private int [] nums;
	private int [] trees;
	private int [] lazy;
	
	public SegmentTree(int [] nums) {
		this.nums = nums;
		// 节点最多 2n - 1 ,总计最多四倍大小
		this.trees = new int [nums.length * 4];
		this.lazy = new int [nums.length * 4];
	}
	
	// 线段树构建
	public void build(int treeIndex, int left, int right) {
		// 当前为叶子结点则直接赋值
		if(left == right) {
			this.trees[treeIndex] = nums[left];
			return;
		}
		int mid = left + (right - left) / 2;
		// 递归构建左右子树
		build(treeIndex * 2 + 1, left, mid);
		build(treeIndex * 2 + 2, mid + 1, right);
		// 合并左右子树结果
		trees[treeIndex] = trees[treeIndex * 2 + 1] + trees[treeIndex * 2 + 2];
	}
	
	// 区间查询(外部接口)
	public int query(int targetLeft, int targetRight) {
		return query(targetLeft, targetRight, 0, nums.length - 1, 0);
	}
	
	// 区间查询
	private int query(int targetLeft, int targetRight, int left, int right, int treeIndex) {
		// 不包含直接返回
		if(targetLeft > right || targetRight < left) {
			return -1;
		}
		// 完全包含返回区间值
		if(targetLeft <= left && targetRight >= right) {
			return trees[treeIndex];
		}
		// 部分包含则递归查找
		int mid = left + (right - left) / 2;
		int leftSum = query(targetLeft, targetRight, left, mid, treeIndex);
		int rightSum = query(targetLeft, targetRight, mid + 1, right, treeIndex);
		
		return leftSum + rightSum;
	}
	
	// 单点修改
	public void updateSinglePoint(int treeIndex, int left, int right, int index, int value) {
		if(left == right) {
			trees[treeIndex] = value;
		}else {
			int mid = left + (right - left) / 2;
			int leftChild = treeIndex * 2 + 1;
			int rightChild = treeIndex * 2 + 2;
			if(mid > index) {
				updateSinglePoint(leftChild, left, mid, index, value);
			}else {
				updateSinglePoint(rightChild, mid + 1, right, index, value);
			}
			
			trees[treeIndex] = trees[leftChild] + trees[rightChild];
		}
	}
	// 区间修改(LazyTag)
	public void update(int treeIndex, int targetLeft, int targetRight, int left, int right, int val) {
		if(lazy[treeIndex] != 0) {
			// 存在则操作当前区间并将 lazyTag 转移给孩子 (Core)
			trees[treeIndex] += (targetRight - targetLeft + 1) * val;
			if(targetLeft != targetRight) {
				lazy[treeIndex * 2 + 1] += val;
				lazy[treeIndex * 2 + 2] += val;
			}
			// 记得归零
			lazy[treeIndex] = 0;
		}
		
		if(targetLeft > right || targetRight < left) {
			return;
		}
		
		int mid = left + (right - left) / 2;
		update(treeIndex, targetLeft, targetRight, left, mid, val);
		update(treeIndex, targetLeft, targetRight, mid + 1, right, val);
		
		trees[treeIndex] = trees[2 * treeIndex + 1] + trees[2 * treeIndex + 2];
	}
}
