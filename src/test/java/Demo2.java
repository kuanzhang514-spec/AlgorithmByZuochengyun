/**
 * 查找的代码
 * O（nlogn）
 */
public class Demo2 {

    public int binarySort(int[] arr, int e) {
        int low = 0;
        int high = arr.length - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (arr[mid] < e) {
                low = mid + 1;
            } else if (arr[mid] > e) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

}
