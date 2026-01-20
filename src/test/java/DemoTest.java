import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.PriorityQueue;


/**
 *
 */

public class DemoTest {

    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 2, 9, 1, 2};

//        new DemoTest().bubbleSore(arr);
//        System.out.println(Arrays.toString(arr));

//        new DemoTest().selectSort(arr);
//        System.out.println(Arrays.toString(arr));
//
//        new DemoTest().insertSort(arr);
//        System.out.println(Arrays.toString(arr));
//
//        new DemoTest().precessMain(arr);
//        System.out.println(Arrays.toString(arr));
//
//        new DemoTest().quickSortMain(arr);
//        System.out.println(Arrays.toString(arr));
//
//        new DemoTest().heapSort(arr);
//        System.out.println(Arrays.toString(arr));

        new DemoTest().radixSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    private void swap(int[] arr, int a, int b) {
        int t = arr[a];
        arr[a] = arr[b];
        arr[b] = t;
    }

    public void bubbleSore(int[] arr) {
        for (int i = arr.length - 1; i > 0; i--) {
            boolean flag = true;
            for (int j = 0; j < i; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                    flag = false;
                }
            }
            if (flag) {
                break;
            }
        }
    }

    public void selectSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int k = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[k]) {
                    k = j;
                }
            }
            if (i != k) {
                swap(arr, k, i);
            }
        }
    }

    public void insertSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            for (int j = i - 1; j >= 0; j--) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
    }

    public int binarySearch(int[] arr, int x) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (arr[mid] == x) {
                return mid;
            } else if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    //归并排序
    public void precessMain(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        precess(arr, 0, arr.length - 1);
    }


    public void precess(int[] arr, int left, int right) {
        if (left == right) {
            return;
        }
        int mid = (left + right) >>> 1;
        precess(arr, left, mid);
        precess(arr, mid + 1, right);
        merge(arr, left, mid, right);  //归并
    }

    public void merge(int[] arr, int left, int mid, int right) {
        int[] newArr = new int[right - left + 1];
        int indexA = left;
        int indexB = mid + 1;
        int index = 0;
        while (indexA <= mid && indexB <= right) {
            newArr[index++] = arr[indexA] <= arr[indexB] ? arr[indexA++] : arr[indexB++];
        }
        while (indexA <= mid) {
            newArr[index++] = arr[indexA++];
        }
        while (indexB <= right) {
            newArr[index++] = arr[indexB++];
        }
        System.arraycopy(newArr, 0, arr, left, newArr.length);
    }

    //快速排序
    public void quickSortMain(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    public void quickSort(int[] arr, int left, int right) {
        if (left < right) {
            swap(arr, left + (int) (Math.random() * (right - left + 1)), right); //随机一个
            int[] pos = paration(arr, left, right);
            quickSort(arr, left, pos[0] - 1);
            quickSort(arr, pos[1] + 1, right);
        }
    }
    public int[] paration(int[] arr, int left, int right) {
        int less = left - 1;  //<
        int more = right;  //>
        int index = left; //遍历指针
        while (index < more) {
            if (arr[index] < arr[right]) {
                swap(arr, ++less, index++);
            } else if (arr[index] > arr[right]) {
                swap(arr, --more, index);
            } else {
                index++;
            }
        }
        //此时index == more
        swap(arr, more, right);
        return new int[]{less + 1, more};
    }

    //堆
    public void heapSort(int[] arr) {
        buildHeap(arr);
        for (int i = arr.length - 1; i >= 0; i--) {
            swap(arr, 0, i);
            adjustHeap(arr, 0, i);
        }
    }

    public void buildHeap(int[] arr) {  //创建堆
        for (int i = (arr.length - 1) / 2; i >= 0; i--) {
            adjustHeap(arr, i);
        }
    }

    public void floatUp(int[] arr, int k) { //节点的上浮
        int e = arr[k];
        for (int parent = (k - 1) / 2; k > 0; parent = (k - 1) / 2) {
            if (arr[parent] >= e) {
                break;
            }
            arr[k] = arr[parent];
            k = parent;
        }
        arr[k] = e;
    }

    public void adjustHeap(int[] arr, int k) {  //节点的下潜
        int e = arr[k];
        for (int i = 2 * k + 1; i < arr.length; i = i * 2 + 1) {
            if (i < arr.length - 1 && arr[i + 1] > arr[i]) {
                i++;
            }
            if (arr[i] < e) {
                break;
            }
            arr[k] = arr[i];
            k = i;
        }
        arr[k] = e;
    }

    public void adjustHeap(int[] arr, int k, int size) {  //节点的下潜
        int e = arr[k];
        for (int i = 2 * k + 1; i < size; i = i * 2 + 1) {
            if (i < size - 1 && arr[i + 1] > arr[i]) {
                i++;
            }
            if (arr[i] < e) {
                break;
            }
            arr[k] = arr[i];
            k = i;
        }
        arr[k] = e;
    }

    public void sort1(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int index = 0;
        for (; index < k; index++) {
            minHeap.add(arr[index]);
        }
        int i = 0;
        for (; index < arr.length; index++) {
            minHeap.add(arr[index]);
            arr[i++] = minHeap.poll();
        }
        while(!minHeap.isEmpty()){
            arr[i++] = minHeap.poll();
        }
    }

    //基数排序
    public void radixSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        int n = getMaxRadix(arr);
        radixSort(arr, n);
    }

    private void radixSort(int[] arr, int n) {  //基数排序主逻辑
        int[] help = new int[arr.length];  //桶
        final int radix = 10; //基数
        int a = 1;
        for (int i = 1; i <= n; i++) {  //从低位--->高位
            //创建count数组统计词频
            int[] count = new int[radix];
            for (int index = 0; index < arr.length; index++) {
                count[arr[index] / a % radix]++;
            }

            //改造count数组为前缀和数组
            for (int index = 1; index < count.length; index++) {
                count[index] = count[index] + count[index - 1];
            }

            //倒桶
            for (int index = arr.length - 1; index >= 0; index--) {
                help[count[arr[index] / a % radix]-- - 1] = arr[index];
            }
            System.arraycopy(help, 0, arr, 0, help.length);
            a *= radix;
        }
    }

    private int getMaxRadix(int[] arr) {  //获取最多的位数
        int indexMax = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[indexMax] < arr[i]) {
                indexMax = i;
            }
        }
        int n = 1;
        int x = arr[indexMax];
        while (x / 10 != 0) {
            n++;
            x /= 10;
        }
        return n;
    }


}
