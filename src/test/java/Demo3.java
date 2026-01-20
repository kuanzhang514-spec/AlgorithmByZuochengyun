import org.junit.jupiter.api.Test;

import java.util.PriorityQueue;

/**
 * 排序的代码
 * O（nlogn）
 */
public class Demo3 {

    public void process(int[] arr, int L, int R) {
        if (L == R) {
            return;
        }
        int mid = L + (R - L) >>> 1;
        process(arr, L, mid);
        process(arr, mid + 1, R);
        merge(arr, L, mid, R);
    }

    private void merge(int[] arr, int left, int mid, int right) {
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
        for (int i = 0; i < newArr.length; i++) {
            arr[left + i] = newArr[i];
        }
    }


    //---------------求小和
    public int smallSum(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        return process1(arr, 0, arr.length - 1);
    }

    public int process1(int[] arr, int L, int R) {
        if (L == R) {
            return 0;
        }
        int mid = L + (R - L) >>> 1;
        return process1(arr, L, mid) + process1(arr, mid + 1, R) + merge1(arr, L, mid, R);
    }

    private int merge1(int[] arr, int left, int mid, int right) {
        int[] newArr = new int[right - left + 1];
        int sum = 0;
        int indexA = left;
        int indexB = mid + 1;
        int index = 0;
        while (indexA <= mid && indexB <= right) {
            sum += arr[indexA] < arr[indexB] ? arr[indexA] * (right - indexB + 1) : 0;
            newArr[index++] = arr[indexA] < arr[indexB] ? arr[indexA++] : arr[indexB++];
        }
        while (indexA <= mid) {
            newArr[index++] = arr[indexA++];
        }
        while (indexB <= right) {
            newArr[index++] = arr[indexB++];
        }
        for (int i = 0; i < newArr.length; i++) {
            arr[left + i] = newArr[i];
        }
        return sum;
    }

    //---------------逆序对
    public int reverseSum(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        return process2(arr, 0, arr.length - 1);
    }

    public int process2(int[] arr, int L, int R) {
        if (L == R) {
            return 0;
        }
        int mid = L + (R - L) >>> 1;
        return process2(arr, L, mid) + process2(arr, mid + 1, R) + merge2(arr, L, mid, R);
    }

    public int merge2(int[] arr, int left, int mid, int right) {
        int[] newArr = new int[right - left + 1];
        int indexA = left;
        int indexB = mid + 1;
        int index = 0;
        int n = 0;
        while (indexA <= mid && indexB <= right) {
            n += arr[indexA] < arr[indexB] ? right - indexB + 1 : 0;  //逆序对
            newArr[index++] = arr[indexA] < arr[indexB] ? arr[indexA++] : arr[indexB++];
        }
        while (indexA <= mid) {
            newArr[index++] = arr[indexA++];
        }
        while (indexB <= right) {
            newArr[index++] = arr[indexB++];
        }
        for (int i = 0; i < newArr.length; i++) {
            arr[left + i] = newArr[i];
        }
        return n;
    }

    //----------快速排序
    private void swap(int[] arr, int a, int b) {
        arr[a] = arr[a] ^ arr[b];
        arr[b] = arr[a] ^ arr[b];
        arr[a] = arr[a] ^ arr[b];
    }

    public void quickSort(int[] arr, int L, int R) {
        if (L < R) {
            swap(arr, L + (int) (Math.random() * (R - L + 1)), R); //随机
            int[] p = paration(arr, L, R);
            quickSort(arr, L, p[0] - 1);
            quickSort(arr, p[1] + 1, R);
        }
    }

    public int[] paration(int[] arr, int L, int R) {
        int less = L - 1;
        int more = R;
        while (L < more) {
            if (arr[L] < arr[R]) {
                swap(arr, ++less, L++);
            } else if (arr[L] > arr[R]) {
                swap(arr, --more, L);
            } else {
                L++;
            }
        }
        swap(arr, more, R);
        return new int[]{less + 1, more};
    }

    //---------堆排序

    //节点上浮
    public void floatUp(int[] arr, int k) {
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

    //节点下潜
    public void adjust(int[] arr, int k, int size) {
        int e = arr[k];
        for (int i = 2 * k + 1; i < size; i = i * 2 + 1) {
            if (i < size - 1 && arr[i + 1] > arr[i]) {
                i++;
            }
            if (e >= arr[i]) {
                break;
            }
            arr[k] = arr[i];
            k = i;
        }
        arr[k] = e;
    }

    public void adjust(int[] arr, int k) {
        int e = arr[k];
        for (int i = 2 * k + 1; i < arr.length; i = i * 2 + 1) {
            if (i < arr.length - 1 && arr[i + 1] > arr[i]) {
                i++;
            }
            if (e >= arr[i]) {
                break;
            }
            arr[k] = arr[i];
            k = i;
        }
        arr[k] = e;
    }


    //往堆中插入节点
    public void heapInsert(int[] arr, int index) {
        floatUp(arr, index);  //节点的上浮
    }

    //弗洛伊德建堆方法
    public void heapify(int[] arr) {
        for (int i = (arr.length - 1) / 2; i >= 0; i--) {
            adjust(arr, i);
        }
    }


    //堆排序
    public void heapSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        //建堆操作1
        for (int i = 0; i < arr.length; i++) {
            heapInsert(arr, i);  //插入
        }
        //建堆操作2
//        heapify(arr);

        int size = arr.length;  //记录堆的容量
        //排序操作
        for (int index = size - 1; index > 0; index--) {
            swap(arr, index, 0);
            size--;
            adjust(arr, 0, size);  //节点的下潜
        }
        for (int e : arr) {
            System.out.print(e + " ");
        }
    }

    @Test
    public void testHeapSort() {
        heapSort(new int[]{5, 8, 9, 1, 0, 5, 7});
    }

    public void sortedAddDistanceLessK(int[] arr, int k) {
        if (arr == null || arr.length < 2) {
            return;
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>();  //小顶堆结构
        int index = 0;
        for (; index <= k; index++) {  //入堆k+1个元素
            heap.add(arr[index]);
        }
        int i = 0;
        for (; index < arr.length; i++, index++) {
            arr[i] = heap.poll();  //弹出放进数组中
            heap.add(arr[index]);  //入堆
        }
        while (!heap.isEmpty()) {
            arr[i++] = heap.poll();
        }
    }

}
