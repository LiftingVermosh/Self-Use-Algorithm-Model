package CombinationDFS;

import java.util.ArrayList;
import java.util.List;

public class CombinationDFS {
    public static void main(String[] args) {
        int n = 5; // 总数
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        for(int i=1;i<=n;++i) {
            dfs(1, n, i, path, result);
        }
        for (List<Integer> combination : result) {
            System.out.println(combination);
        }
    }

    // DFS函数
    private static void dfs(int start, int n, int k, List<Integer> path, List<List<Integer>> result) {
        // 如果path的大小等于k，说明已经找到一个组合
        if (path.size() == k) {
            result.add(new ArrayList<>(path));
            return;
        }

        // 从start开始，到n为止
        for (int i = start; i <= n; i++) {
            // 将当前数字加入路径
            path.add(i);
            // 递归调用DFS，从下一个数字开始
            dfs(i + 1, n, k, path, result);
            // 回溯，移除最后一个数字
            path.remove(path.size() - 1);
        }
    }
}