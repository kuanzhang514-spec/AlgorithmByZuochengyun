import java.util.Arrays;

/**
 * 基数排序LSD
 */
public class Demo4 {
    public static void main(String[] args) {
        int[] ints = {103, 211, 11, 582, 622};
        new Demo4().radixSort(ints);
        System.out.println(Arrays.toString(ints));
    }

    public void radixSort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }
        for (int num : arr) {
            if (num < 0) {
                throw new RuntimeException("只能是非负数!");
            }
        }
        int n = maxbits(arr);
        radixSort(arr, n);
    }

    //基数排序的主逻辑
    private void radixSort(int[] arr, int n) {
        int[] help = new int[arr.length]; //辅助数组--->桶
        final int radix = 10; //10进制的基数
        int div = 1; //1 10 100 1000 ...
        for (int i = 1; i <= n; i++) {  //依次处理个位 十位 百位 千位 ...
            //先创建count数组，下标：数字  值：数字的次数
            int[] count = new int[radix];  //默认全0
            for (int index = 0; index < arr.length; index++) {
                count[arr[index] / div % radix]++;  //arr[index] / div % radix 获取这一位的数字
            }
            //处理count数组为前缀和数组
            for (int index = 1; index < count.length; index++) {
                count[index] = count[index] + count[index - 1];
            }
            //从后往前填充，因为先入桶的是后倒出来
            //倒出来 逻辑上是依据count将数字从arr数组中倒出到help数组中
            for (int index = arr.length - 1; index >= 0; index--) {
                help[count[arr[index] / div % 10] - 1] = arr[index];
                count[arr[index] / div % 10]--;
            }
            div *= 10;  //处理下一高位
            //执行到这里说明已经按照个(十百千)位排序过一遍了，现在将help拷贝回arr
            System.arraycopy(help, 0, arr, 0, help.length);
        }
    }

    //找这一批数中最大的数有几个十进制位
    private int maxbits(int[] arr) {
        int index = 0;  //最大数的索引
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[index]) {
                index = i;
            }
        }
        if (arr[index] == 0) {
            return 0;
        }
        int n = 1;
        int member = arr[index];
        while (member / 10 != 0) {
            n++;
            member /= 10;
        }
        return n;
    }



}
