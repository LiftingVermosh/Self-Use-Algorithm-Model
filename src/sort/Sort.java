package sort;
/* 见[洛谷题单](https://www.luogu.com.cn/training/107#problems) */
public class Sort {
    
    /**
     * 冒泡排序
     * 时间复杂度：O(n²)
     * 空间复杂度：O(1)
     * @param arr 待排序数组
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // 交换相邻元素
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            // 如果没有发生交换，说明数组已经有序
            if (!swapped) break;
        }
    }
    
    /**
     * 选择排序
     * 时间复杂度：O(n²)
     * 空间复杂度：O(1)
     * @param arr 待排序数组
     */
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // 最小元素放到已排序部分的末尾
            swap(arr, i, minIndex);
        }
    }
    
    /**
     * 插入排序
     * 时间复杂度：O(n²)
     * 空间复杂度：O(1)
     * @param arr 待排序数组
     */
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            // 大于key的元素向后移动
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    
    /**
     * 归并排序，本质分冶
     * 时间复杂度：O(n log n)
     * 空间复杂度：O(n)
     * @param arr 待排序数组
     */
    public static void mergeSort(int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }
    
    /**
     * 归并排序递归辅助方法
     * @param arr 待排序数组
     * @param left 左边界
     * @param right 右边界
     */
    private static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            // 递归排序左右两部分
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            // 合并已排序的两部分
            merge(arr, left, mid, right);
        }
    }
    
    /**
     * 归并操作
     * @param arr 待合并数组
     * @param left 左边界
     * @param mid 中间位置
     * @param right 右边界
     */
    private static void merge(int[] arr, int left, int mid, int right) {
        // 创建临时数组
        int[] temp = new int[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        
        // 合并两个有序数组
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        
        // 复制剩余元素
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        
        // 将临时数组复制回原数组
        System.arraycopy(temp, 0, arr, left, temp.length);
    }
    
    /**
     * 快排
     * 初中一生之敌
     * 时间复杂度：平均O(n log n)，最坏O(n²)
     * 空间复杂度：O(log n)
     * @param arr 待排序数组
     */
    public static void quickSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }
    
    /**
     * 辅助方法
     * @param arr 待排序数组
     * @param low 起始索引
     * @param high 结束索引
     */
    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // 分区操作，返回基准元素的正确位置
            int pivotIndex = partition(arr, low, high);
            // 递归排序基准元素左右两部分
            quickSort(arr, low, pivotIndex - 1);
            quickSort(arr, pivotIndex + 1, high);
        }
    }
    
    /**
     * 分区操作
     * @param arr 待分区数组
     * @param low 起始索引
     * @param high 结束索引
     * @return 基准元素的最终位置
     */
    private static int partition(int[] arr, int low, int high) {
        // 选择最后一个元素作为基准
        int pivot = arr[high];
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        
        // 将基准元素放到正确位置
        swap(arr, i + 1, high);
        return i + 1;
    }
    
    /**
     * 希尔排序
     * 时间复杂度：取决于间隔序列，平均O(n log² n)
     * 空间复杂度：O(1)
     * @param arr 待排序数组
     */
    public static void shellSort(int[] arr) {
        int n = arr.length;
        
        // 使用Knuth序列计算间隔
        int gap = 1;
        while (gap < n / 3) {
            gap = gap * 3 + 1;
        }
        
        while (gap > 0) {
            // 对每个间隔进行插入排序
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
            // 减小间隔
            gap = (gap - 1) / 3;
        }
    }
    
    /**
     * 交换数组中两个元素的位置
     * @param arr 数组
     * @param i 第一个元素的索引
     * @param j 第二个元素的索引
     */
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    /**
     * 打印数组
     * @param arr 要打印的数组
     * @param message 提示信息
     */
    public static void printArray(int[] arr, String message) {
        System.out.print(message + ": ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
    /**
     * 复制数组
     * @param source 源数组
     * @return 复制后的新数组
     */
    public static int[] copyArray(int[] source) {
        int[] copy = new int[source.length];
        System.arraycopy(source, 0, copy, 0, source.length);
        return copy;
    }

    public static void main(String[] args) {
        // 测试数组
        int[] testArray = {64, 34, 25, 12, 22, 11, 90, 88, 76, 50, 42, 33, 27, 19, 8};
        
        System.out.println("原始数组:");
        printArray(testArray, "原始数组");
        System.out.println();
        
        // 冒泡排序
        int[] bubbleArray = copyArray(testArray);
        bubbleSort(bubbleArray);
        printArray(bubbleArray, "冒泡排序结果");
        
        // 选择排序
        int[] selectionArray = copyArray(testArray);
        selectionSort(selectionArray);
        printArray(selectionArray, "选择排序结果");
        
        // 插入排序
        int[] insertionArray = copyArray(testArray);
        insertionSort(insertionArray);
        printArray(insertionArray, "插入排序结果");
        
        // 归并排序
        int[] mergeArray = copyArray(testArray);
        mergeSort(mergeArray);
        printArray(mergeArray, "归并排序结果");
        
        // 快速排序
        int[] quickArray = copyArray(testArray);
        quickSort(quickArray);
        printArray(quickArray, "快速排序结果");
        
        // 希尔排序
        int[] shellArray = copyArray(testArray);
        shellSort(shellArray);
        printArray(shellArray, "希尔排序结果");
    }
}

