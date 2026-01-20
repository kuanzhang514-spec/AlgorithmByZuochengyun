import org.junit.jupiter.api.Test;

import javax.swing.event.ListDataListener;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/**
 * HeiMa递归练习
 */


public class Demo6 {

    @Test
    public void testMain() {
//        System.out.println("1.：" + fun1(5));
//        System.out.print("2.：");
//        fun2("beijing huan ying nin !", 0);
//        System.out.println(binarySearch(new int[]{1, 2, 4, 5, 6, 7, 9, 11}, 0, 7, 10));
//        int[] arr = new int[]{5, 4, 2, 1, 9, 8, 6, 7, 5, 10};
//        bubbleSort(arr, arr.length - 1);
//        insertSort(arr, 1);
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println(fib(6));
//        HanMain();


//        int[] arr = {1, 2, 3, 4};
//        Node list = new Node(-1);
//        for (int e : arr) {
//            list.next = new Node(e, list.next);
//        }
//        System.out.print("翻转前: ");
//        Node p = list.next;
//        while (p != null) {
//            System.out.print(p.val + " ");
//            p = p.next;
//        }
//        System.out.println();
//        list = reverseLinkedList(list.next);  //翻转代码
//        System.out.print("翻转后: ");
//        p = list;
//        while (p != null) {
//            System.out.print(p.val + " ");
//            p = p.next;
//        }

//        int[] arr = {1, 2, 3, 4, 5};
//        Node head = new Node(-1);
//        for (int e : arr) {
//            head.next = new Node(e, head.next);
//        }
//        System.out.print("前: ");
//        Node p = head.next;
//        while (p != null) {
//            System.out.print(p.val + " ");
//            p = p.next;
//        }
//        System.out.println();
//        head = deleteByDn(head.next, 5);  //核心逻辑
//        System.out.print("后: ");
//        p = head;
//        while (p != null) {
//            System.out.print(p.val + " ");
//            p = p.next;
//        }

//        int[] arr = {1, 2, 2, 3, 3, 3, 4, 5, 5};
//        Node head = new Node(-1);
//        for (int e : arr) {
//            head.next = new Node(e, head.next);
//        }
//        System.out.print("前: ");
//        Node p = head.next;
//        while (p != null) {
//            System.out.print(p.val + " ");
//            p = p.next;
//        }
//        System.out.println();
//        head = deleteRepectNode(head.next);
//        System.out.print("后: ");
//        p = head;
//        while (p != null) {
//            System.out.print(p.val + " ");
//            p = p.next;
//        }
//
//        int[] arr = {1, 1, 2, 2, 3, 3, 3, 4, 5};
//        Node head = new Node(-1);
//        for (int e : arr) {
//            head.next = new Node(e, head.next);
//        }
//        System.out.print("前: ");
//        Node p = head.next;
//        while (p != null) {
//            System.out.print(p.val + " ");
//            p = p.next;
//        }
//        System.out.println();
//        head = deleteRepectNode1(head.next);
//        System.out.print("后: ");
//        p = head;
//        while (p != null) {
//            System.out.print(p.val + " ");
//            p = p.next;
//        }

    }

    /**
     * 1.阶乘
     */
    public int fun1(int x) {
        if (x == 1) {
            return 1;
        }
        return x * fun1(x - 1);
    }

    /**
     * 2.反向打印字符串
     */
    public void fun2(String str, int n) {  //fun2(str, 0)
        if (n >= str.length()) {
            return;
        }
        fun2(str, n + 1);
        System.out.print(str.charAt(n));
    }

    /**
     * 3.递归二分查找
     */
    public int binarySearch(int[] arr, int low, int high, int x) {
        if (high - low < 0) {
            return -1;
        }
        int mid = (low + high) >>> 1;
        if (arr[mid] == x) {
            return mid;  //找到了
        } else if (arr[mid] > x) {
            return binarySearch(arr, low, mid - 1, x);
        } else {
            return binarySearch(arr, mid + 1, high, x);
        }
    }

    /**
     * 4.递归冒泡排序
     */
    public void bubbleSort(int[] arr, int end) {
        if (end <= 0) {
            return;
        }
        int flag = -1;
        for (int i = 0; i < end; i++) {
            if (arr[i] > arr[i + 1]) {
                int t = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = t;
                flag = 1;
            }
        }
        if (flag == -1) {
            return;  //早停机制
        }
        bubbleSort(arr, end - 1);
    }

    /**
     * 5.插入排序 递归
     */
    public void insertSort(int[] arr, int index) {  //arr,1
        if (index >= arr.length) {
            return;
        }
        int i = index - 1;
        int e = arr[index];
        while (i >= 0 && arr[i] > e) {
            arr[i + 1] = arr[i];
            i--;
        }
        arr[i + 1] = e;
        insertSort(arr, index + 1);
    }

    /**
     * 6.递归Fib
     */
    public int fib(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1 || n == 2) {
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }

    /**
     * 7.汉诺塔问题
     */
    private final LinkedList<Integer> list1 = new LinkedList<>();
    private final LinkedList<Integer> list2 = new LinkedList<>();
    private final LinkedList<Integer> list3 = new LinkedList<>();

    public void HanMain() {
        int n = 5;
        for (int i = 5; i >= 1; i--) {
            list1.add(i);
        }
        System.out.println(list1);
        System.out.println(list2);
        System.out.println(list3);
        System.out.println("--------");
        Han(n, list1, list2, list3);  //主逻辑
        System.out.println(list1);
        System.out.println(list2);
        System.out.println(list3);
    }

    //调用 Han(n, list1, list2, list3)
    private void Han(int n, LinkedList<Integer> a, LinkedList<Integer> b, LinkedList<Integer> c) {
        if (n == 0) {
            return;
        }
        //先将n-1个柱子从a--->借助c--->b            1.前序准备工作
        Han(n - 1, a, c, b);
        //将自己从a--->c                           2.核心工作
        c.add(a.removeLast());
        //再将刚才的n-1个柱子从b--->借助a-->c       3.收尾工作
        Han(n - 1, b, a, c);
    }

    /**
     * 8.翻转链表  不带头节点
     */
    public Node reverseLinkedList(Node head) {
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return head;
        }
        Node newHead = new Node(-1);  //暂时带头节点
        Node p = head;
        while (p != null) {
            Node t = p;  //要摘下的节点
            p = p.next;
            t.next = newHead.next;
            newHead.next = t;
        }
        return newHead.next;
    }


    /**
     * 9.删除链表中倒数第n个节点
     */
    public Node deleteByDn(Node head, int n) {  //不带头节点的
        if (head == null) {
            return null;
        }
        if (n <= 0) {
            throw new RuntimeException("n <=0 了");
        }
        Node newHead = new Node(-1, head);  //装上一个头节点
        Node p1 = newHead;  //慢指针
        Node p2 = newHead;  //快指针
        for (int i = 1; i <= n; i++) {
            p2 = p2.next;
            if (p2 == null) {
                throw new RuntimeException("n 不合法");
            }
        }
        while (p2.next != null) {
            p1 = p1.next;
            p2 = p2.next;
        }
        p1.next = p1.next.next;  ///此时p1的下一个节点就是待删节点
        return newHead.next;  //依旧返回不带头节点的
    }

    /**
     * 10.删除有序链表中的重复节点（仅保留一个）
     *
     * @param head
     * @return
     */
    public Node deleteRepectNode(Node head) {  //不带头节点的
        if (head == null || head.next == null) {
            return head;  //空 or  仅有一个节点
        }
        Node p = head;
        Node newHead = new Node(-1, null);  //假装带头节点
        Node newTail = newHead; //尾插
        while (p != null) {
            if (newTail == newHead || p.val != newTail.val) {  // 第一个节点 || 不同val的节点
                Node t = p;
                p = p.next;
                t.next = null;
                newTail.next = t;
                newTail = t;  //尾插
                continue;
            }
            p = p.next;
        }
        return newHead.next;
    }

    /**
     * 11.删除有序链表中的重复节点（一个不保留）
     * 用：一个遍历指针p遍历老链表的节点 一个变量lastVal记录上一个遍历到节点的val 一个isRespect变量标记p节点重复了没
     * 如果 p==lastVal 说明重复了，置isRespect=true  并往下继续遍历while
     * 此时 p!=lastVal
     * ---如果 isRespect == true 直接跳过这个节点
     * ---否则 安装节点
     */
    public Node deleteRepectNode1(Node head) {  //不带头结点
        if (head == null || head.next == null) {
            return head;  //至少有一个节点
        }
        Node newHead = new Node(-1, null);
        Node newTail = newHead;  //尾插
        Node p = head;  //遍历指针
        int lastVal = p.val; //记录上一个遍历到节点的值
        boolean isRespect = false;  //重复了吗？
        while (p.next != null) {
            p = p.next;  //向下遍历
            if (p.val == lastVal) {
                isRespect = true;
                continue;
            }
            //p1.val != lastVal 此时判断重复了吗
            if (!isRespect) {
                Node s = new Node(lastVal);
                newTail.next = s;
                newTail = s;
                lastVal = p.val;
            } else {
                lastVal = p.val;
                isRespect = false;
            }
        }
        if (!isRespect) {  //处理最后一个节点
            newTail.next = new Node(lastVal);
        }
        return newHead.next;
    }

    /**
     * 12.合并k个有序链表
     */
    public Node precess(Node[] list, int low, int high) {
        if (high == low) {
            return list[low];
        }
        int mid = (low + high) >>> 1;
        Node left = precess(list, low, mid);
        Node right = precess(list, mid + 1, high);
        return merge(left, right);
    }

    private Node merge(Node a, Node b) {
        if (a == null) {
            return b;
        } else if (b == null) {
            return a;
        }
        Node newHead = new Node(-1);
        Node newTail = newHead; //尾插法
        while (a != null && b != null) {
            Node p = a.val <= b.val ? a : b;
            Node s = new Node(p.val);
            newTail.next = s;
            newTail = s;
            if (p == a) {
                a = a.next;
            }
            if (p == b) {
                b = b.next;
            }
        }
        while (a != null) {
            Node s = new Node(a.val);
            newTail.next = s;
            newTail = s;
            a = a.next;
        }
        while (b != null) {
            Node s = new Node(b.val);
            newTail.next = s;
            newTail = s;
            b = b.next;
        }
        return newHead.next;
    }

    /**
     * 13.快慢指针  找中点
     */
    @Test
    public void demoTest1() {
        int[] arr = new int[]{1, 2, 3, 4};
        Node head = new Node(-1);
        Node tail = head;
        for (int i = 0; i < arr.length; i++) {
            Node s = new Node(arr[i]);
            tail.next = s;
            tail = s;
        }
        System.out.println(getMidNode(head.next).val);
    }

    public Node getMidNode(Node head) {  //不带头的单链表
        if (head == null || head.next == null) {
            return head;
        }
        Node p1 = head;
        Node p2 = head;
        while (p2.next != null && p2.next.next != null) {
            p1 = p1.next;
            p2 = p2.next.next;
        }
        return p1;
    }


    /**
     * 14.判断回文链表
     */
    @Test
    public void demoTest2() {
        int[] arr = new int[]{1, 2, 3, 4};
        Node head = new Node(-1);
        Node tail = head;
        for (int i = 0; i < arr.length; i++) {  //构造
            Node s = new Node(arr[i]);
            tail.next = s;
            tail = s;
        }

        System.out.print("前：");
        Node p = head.next;
        while (p != null) {
            System.out.print(p.val + " ");
            p = p.next;
        }
        System.out.println();
        System.out.println("结果：" + isHuiWen(head.next));
        System.out.print("后：");
        p = head.next;
        while (p != null) {
            System.out.print(p.val + " ");
            p = p.next;
        }
    }

    public boolean isHuiWen(Node head) {  //不带头节点的单链表
        if (head == null || head.next == null) {
            return true;  //假设 空 || 仅有一个节点 是回文
        }
        Node p1 = head;  //慢
        Node p2 = head;  //快
        while (p2.next != null && p2.next.next != null) {
            p1 = p1.next;
            p2 = p2.next.next;
        }
        Node mid = p1; //标记中点
        p2 = mid.next;
        mid.next = null;  //中点的next指针滞空
        while (p2 != null) {
            Node t = p2;
            p2 = p2.next;
            t.next = p1;
            p1 = t;
        }
        Node tail = p1;  //标记尾节点
        p2 = head;
        while (p2 != null && p1.next != null) {
            if (p2.val != p1.val) {
                //恢复链表
                HuiFu(mid, tail);
                return false;
            }
            p2 = p2.next;
            p1 = p1.next;
        }
        //恢复链表
        HuiFu(mid, tail);
        return true;
    }

    public void HuiFu(Node mid, Node tail) {
        Node tail_ = tail;
        Node tail_front = tail.next;
        while (tail_front != mid) {
            Node t = tail_front;
            tail_front = tail_front.next;
            t.next = tail;
            tail = t;
        }
        mid.next = tail;
        tail_.next = null;
    }


    /**
     * 15.判断环路存在？ 找入口
     */
    public Node huanEnterPort(Node head) {  //不带头节点
        if (head == null) {
            return null;  //空
        }
        Node p1 = head;
        Node p2 = head;
        while (p2 != null && p2.next != null) {
            p1 = p1.next;
            p2 = p2.next.next;
            if (p1 == p2) {
                break;  //有环
            }
        }
        if (p2 == null || p2.next == null) {
            return null; //无环
        }
        p1 = head;  //退回
        if (p1 == p2) {
            return p1;
        }
        while (p1 != p2) {
            p1 = p1.next;
            p2 = p2.next;
        }
        return p1;
    }
}

