package hash;

/**
 * 哈希函数类
 * 见洛谷 P6871 [COCI 2013/2014 #6] HASH
 */
public class HashFunction {
    
    /**
     * 基本哈希函数
     * @param key 键值
     * @param tableSize 哈希表大小
     * @return 哈希值
     */
    public static int simpleHash(int key, int tableSize) {
        return Math.abs(key) % tableSize;
    }
    
    /**
     * 乘法哈希函数
     * @param key 键值
     * @param tableSize 哈希表大小
     * @return 哈希值
     */
    public static int multiplicativeHash(int key, int tableSize) {
        double A = (Math.sqrt(5) - 1) / 2;
        double product = key * A;
        double fractional = product - Math.floor(product);
        return (int) Math.floor(tableSize * fractional);
    }
    
    /**
     * FNV-1a哈希函数
     * @param key 字符串键值
     * @param tableSize 哈希表大小
     * @return 哈希值
     */
    public static int fnv1aHash(String key, int tableSize) {
        final int FNV_OFFSET_BASIS = 0x811C9DC5;
        final int FNV_PRIME = 0x01000193;
        
        int hash = FNV_OFFSET_BASIS;
        for (int i = 0; i < key.length(); i++) {
            hash ^= key.charAt(i);
            hash *= FNV_PRIME;
        }
        return Math.abs(hash) % tableSize;
    }
}
