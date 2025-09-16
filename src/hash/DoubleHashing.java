package hash;

/**
 * 双重哈希实现类
 * 用于解决哈希冲突
 */
public class DoubleHashing {
    
    /**
     * 主哈希函数
     * @param key 键值
     * @param tableSize 哈希表大小
     * @return 主哈希值
     */
    public static int primaryHash(int key, int tableSize) {
        return Math.abs(key) % tableSize;
    }
    
    /**
     * 辅助哈希函数（用于双重哈希）
     * @param key 键值
     * @param tableSize 哈希表大小
     * @return 辅助哈希值
     */
    public static int secondaryHash(int key, int tableSize) {
        // 使用一个与表大小互质的数
        int prime = getLargestPrimeLessThan(tableSize);
        return prime - (Math.abs(key) % prime);
    }
    
    /**
     * 双重哈希函数
     * @param key 键值
     * @param tableSize 哈希表大小
     * @param attempt 尝试次数
     * @return 双重哈希值
     */
    public static int doubleHash(int key, int tableSize, int attempt) {
        int h1 = primaryHash(key, tableSize);
        int h2 = secondaryHash(key, tableSize);
        return (h1 + attempt * h2) % tableSize;
    }
    
    /**
     * 获取小于n的最大质数
     * @param n 上限
     * @return 最大质数
     */
    private static int getLargestPrimeLessThan(int n) {
        if (n <= 2) return 1;
        
        for (int i = n - 1; i >= 2; i--) {
            if (isPrime(i)) {
                return i;
            }
        }
        return 1;
    }
    
    /**
     * 判断是否为质数
     * @param num 数字
     * @return 如果是质数返回true
     */
    private static boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num <= 3) return true;
        if (num % 2 == 0 || num % 3 == 0) return false;
        
        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * 解决冲突的完整过程
     * @param key 键值
     * @param tableSize 哈希表大小
     * @param maxAttempts 最大尝试次数
     * @return 最终位置，如果无法解决返回-1
     */
    public static int resolveCollision(int key, int tableSize, int maxAttempts) {
        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            int position = doubleHash(key, tableSize, attempt);
            // 这里假设position位置为空（实际应用中需要检查）
            if (true) { // 简化：总是返回第一个计算的位置
                return position;
            }
        }
        return -1; // 冲突无法解决
    }
}
