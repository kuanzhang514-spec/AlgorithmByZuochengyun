import org.junit.jupiter.api.Test;

import javax.swing.plaf.synth.Region;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Random;


/**
 * 存放链表的题目
 */

public class DemoTest1 {

    private void printNode(Node head) {
        Node p = head;
        while (p != null) {
            System.out.print(p.val + " ");
            p = p.next;
        }
        System.out.println();
    }

    private void printNodeRand(NodeRand head) {
        NodeRand p = head;
        while (p != null) {
            Integer nextVal = p.next != null ? p.next.val : null;
            Integer randVal = p.rand != null ? p.rand.val : null;
            System.out.println("val:" + p.val + ", nextVal:" + nextVal + ", randVal:" + randVal);
            p = p.next;
        }
        System.out.println("-----------------");
    }

    private Node buildLinkedList(int[] arr) {
        Node head = null;
        Node tail = null;
        //构造单链表
        for (int i = 0; i < arr.length; i++) {
            if (i == 0) {
                head = new Node(arr[i]);
                tail = head;
                continue;
            }
            Node node = new Node(arr[i]);
            tail.next = node;
            tail = node;
        }
        return head;
    }

    private static class NodeRand {
        int val;
        NodeRand next;
        NodeRand rand;

        public NodeRand(int val) {
            this.val = val;
        }

        public NodeRand(int val, NodeRand next, NodeRand rand) {
            this.val = val;
            this.next = next;
            this.rand = rand;
        }
    }


    /*
     *都基于不带头节点的链表*
     * 1. 翻转单链表
     * 2.打印两个链表的公共部分
     * 3.判断单链表是否是回文
     * 4. < = > 划分
     * 5. copy 有rand节点的链表
     * 6.找到俩链表的交点 （带不环、有无交点）
     */

    @Test
    public void Test() {
//        demo1();
//        demo2();
        demo3();
//        demo4();
//        demo5();
    }

    public void demo6() {
        //return bothLoop(链表1,链表2);
    }

    private Node bothLoop(Node head1, Node head2) {
        if (head1 == null || head2 == null) {
            return null;
        }
        Node head1HuanEnter = getHuanEnter(head1);
        Node head2HuanEnter = getHuanEnter(head2);  //获取环路入口

        //1.俩都无环
        if (head1HuanEnter == null && head2HuanEnter == null) {
            return getX(head1, head2, null);
        } else if (head1HuanEnter != null && head2HuanEnter != null) {  //2.俩都有环
            return getY(head1, head2, head1HuanEnter, head2HuanEnter);
        }
        return null;  //3.不存在交点
    }

    //两个有环链表求交点
    private Node getY(Node head1, Node head2, Node head1HuanEnter, Node head2HuanEnter) {
        if (head1HuanEnter == head2HuanEnter) {  //共用同一个环
            Node intersect = getX(head1, head2, head1HuanEnter); //退化
            //如果 getX 返回 null，但环入口相同，应返回环入口本身    ***代码健壮性***
            return intersect != null ? intersect : head1HuanEnter;
        }
        //俩不是共用一个环
        Node p1 = head1HuanEnter.next;
        while (p1 != head1HuanEnter) {  //转一圈
            if (p1 == head2HuanEnter) {
                return head1HuanEnter;   //遇到另一个链表的环入口了（返回任意一个入口即可）
            }
            p1 = p1.next;
        }
        //有交叉点
        return null;
    }

    //两个无环链表求交点
    private Node getX(Node head1, Node head2, Node end) {
        Node p1 = head1;
        Node p2 = head2;
        int gap = 0;   // *** 链表长度差
        while (p1.next != end) {
            p1 = p1.next;
            gap++;
        }
        while (p2.next != end) {
            p2 = p2.next;
            gap--;
        }
        if (p1 != p2) {
            return null; //无交点
        }
        p1 = gap > 0 ? head1 : head2;
        p2 = p1 == head1 ? head2 : head1;
        gap = gap > 0 ? gap : -gap;
        while (gap != 0) {
            p1 = p1.next;
            gap--;
        }
        while (p1 != end && p2 != end) {
            if (p1 == p2) {
                return p1;  //交叉点
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        return null;  //不存在
    }

    private Node getHuanEnter(Node head) {
        if (head == null) {
            return null;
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
        p1 = head;
        while (p1 != p2) {
            p1 = p1.next;
            p2 = p2.next;
        }
        return p1;
    }


    public void demo5() {
        int[] arr = {10, 5, 1, 2, 3, 7, 8, 9, 5, 5};
        NodeRand head = new NodeRand(-1);
        NodeRand tail = head;  //假装带头节点的链表，尾插法
        ArrayList<NodeRand> list = new ArrayList<>();
        for (int e : arr) {
            list.add(new NodeRand(e));
        }
        for (int i = 0; i < list.size(); i++) {
            tail.next = list.get(i);
            tail = tail.next;
            tail.rand = list.get((int) (new Random().nextDouble() * (list.size())));
        }
        head = head.next; //不带头节点的
        printNodeRand(head);
        NodeRand newHead = copyNodeRand(head);  //新的
        printNodeRand(newHead);
    }

    private NodeRand copyNodeRand(NodeRand head) {
        if (head == null) {
            return null;
        }
        NodeRand p = head;
        //插入间隙next
        while (p != null) {
            NodeRand nodeRand = new NodeRand(p.val);  //克隆
            nodeRand.next = p.next;
            p.next = nodeRand;
            p = nodeRand.next;
        }
        //修改rand域
        p = head;
        while (p != null) {
            NodeRand old = p;
            NodeRand newNode = p.next;
            newNode.rand = old.rand != null ? old.rand.next : null; //修改
            p = newNode.next;
        }
        //分离老、新节点   同时保持恢复老链表节点关系
        p = head;
        NodeRand newList = new NodeRand(-1);  //暂时带头节点，方便尾插法
        NodeRand newListTail = newList;
        while (p != null) {
            NodeRand s = p.next;  //新节点
            newListTail.next = s;
            newListTail = s;
            p.next = s.next;
            p = p.next;
            s.next = null;
        }
        return newList.next; //返回新的链表
    }


    public void demo4() {
        int[] arr = {10, 5, 1, 2, 3, 7, 8, 9, 5, 5};
        Node head = buildLinkedList(arr);  //构造
        printNode(head); //打印
        int key = 4;
        head = parationNode(head, key);
        printNode(head); //打印
    }

    private Node parationNode(Node head, int key) {
        if (head == null || head.next == null) {
            return head;
        }
        Node sh = null;
        Node st = null;
        Node eh = null;
        Node et = null;
        Node bh = null;
        Node bt = null;
        Node p = head;
        while (p != null) {
            if (p.val < key) {
                if (sh == null && st == null) {
                    sh = p;
                    st = p;
                } else {
                    st.next = p;
                    st = p;
                }
            } else if (p.val > key) {
                if (bh == null && bt == null) {
                    bh = p;
                    bt = p;
                } else {
                    bt.next = p;
                    bt = p;
                }
            } else {
                if (eh == null && et == null) {
                    eh = p;
                    et = p;
                } else {
                    et.next = p;
                    et = p;
                }
            }
            p = p.next;
        }
        if (st != null) {
            st.next = null;
        }
        if (et != null) {
            et.next = null;
        }
        if (bt != null) {
            bt.next = null;
        }
        //链接
        if (st != null) {
            st.next = eh != null ? eh : bh;
            if (et != null) {
                et.next = bh;
            }
            return sh;
        }
        if (et != null) {
            et.next = bh;
            return eh;
        }
        return bh;
    }


    public void demo3() {
        int[] arr = {1, 2, 3, 3, 2, 1, 1, 1};
//        int[] arr = {1, 2, 3, 2};
        Node head = buildLinkedList(arr);  //构造
        printNode(head);
        System.out.println(isH(head));
        printNode(head);
    }

    private boolean isH(Node head) {
        if (head == null || head.next == null) {
            return true;
        }
        Node p = head;
        Node q = head;
        while (q.next != null && q.next.next != null) {
            p = p.next;
            q = q.next.next;
        }
        Node mid = p;  //标记中点
        //改变后半部分节点指向
        q = mid.next;
        while (q != null) {
            Node t = q;
            q = q.next;
            t.next = p;
            p = t;
        }
        mid.next = null;
        Node tail = p;
        //两头往中间遍历
        while (head != null && p != null) {
            if (head.val != p.val) {
                //修改指向
                reverseBinaryNode(mid, tail);
                return false;
            }
            head = head.next;
            p = p.next;
        }
        //修改节点指向
        reverseBinaryNode(mid, tail);
        return true;
    }

    private void reverseBinaryNode(Node mid, Node tail) {
        Node tail_ = tail;
        Node tail_front = tail.next;
        while (tail_front != mid) {
            Node t = tail_front;
            tail_front = tail_front.next;
            t.next = tail;
            tail = t;
        }
        tail_.next = null;
        mid.next = tail;
    }

    public void demo2() {
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 8, 9};
        int[] arr2 = {1, 5, 6, 7, 8, 8, 9};
        Node head1 = buildLinkedList(arr1);  //构造
        Node head2 = buildLinkedList(arr2);  //构造
        printCommonPart(head1, head2);
    }

    private void printCommonPart(Node head1, Node head2) {
        if (head1 == null || head2 == null) {
            return;
        }
        while (head1 != null && head2 != null) {
            if (head1.val < head2.val) {
                head1 = head1.next;
            } else if (head1.val > head2.val) {
                head2 = head2.next;
            } else {
                System.out.print(head1.val + " ");
                head1 = head1.next;
                head2 = head2.next;
            }
        }
    }

    public void demo1() {
        int[] arr = {10, 5, 1, 2, 3, 7, 8, 9, 5, 5};
        Node head = buildLinkedList(arr);  //构造
        printNode(head); //打印
        head = reverseLinkedListNode(head);  // 1.
        printNode(head); //打印
    }

    private Node reverseLinkedListNode(Node head) {
        if (head == null) {
            return null;
        }
        Node newHead = new Node(-1); //暂时改造为带头节点的
        Node p = head;
        while (p != null) {
            Node t = p;
            p = p.next;
            t.next = newHead.next;
            newHead.next = t;
        }
        return newHead.next;
    }

}
