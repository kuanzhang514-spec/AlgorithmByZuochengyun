/*
 * 这个文件放列链表的代码
 *
 * 1.判断回文链表
 */


import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;


public class Demo5 {

    public static void main(String[] args) {
//        new Demo5().demo1Test();
//        new Demo5().demo2Test();
//        new Demo5().demo3Test();
    }

    //返回俩链表的相交点O(n) O(1)
    private Node bothLoop(Node head1, Node head2) {
        if (head1 == null || head2 == null) {
            return null;
        }
        Node huan1Enter = isHuan(head1);
        Node huan2Enter = isHuan(head2);  //获取俩链表的环路入口
        if (huan1Enter == null && huan2Enter == null) {  //1.都无环
            return liaWuhuanlianbiaojiaodian(head1, head2, null);
        } else if (huan1Enter != null && huan2Enter != null) {  //2.都有环
            return liaYouhuanlianbiaojiaodian(head1, huan1Enter, head2, huan2Enter);
        }
        return null;  //3.其余情况都无交点
    }

    //俩有环链表的相交问题
    private Node liaYouhuanlianbiaojiaodian(Node head1, Node huan1Enter, Node head2, Node huan2Enter) {
        if (huan1Enter == huan2Enter) {  // (2 共用同一个环，且入口一样(退化为俩无环链表的相交问题)
            return liaWuhuanlianbiaojiaodian(head1, head2, huan1Enter);  //或者 huan2Enter
        }
        //huan1Enter != huan2Enter
        Node t = huan1Enter.next;
        while (t != huan1Enter) {
            if (t == huan2Enter) {  // (3 共用同一个环，且入口不一样
                return huan2Enter;  //或者 return huan1Enter
            }
            t = t.next;  //兜一圈
        }
        return null; // (1 俩不相交的带环链表
    }

    //俩无环链表的相交问题
    private Node liaWuhuanlianbiaojiaodian(Node head1, Node head2, Node end) {
        Node p1 = head1;
        Node p2 = head2;
        int gap = 0;  //差距
        while (p1.next != end) {
            gap++;
            p1 = p1.next;
        }
        while (p2.next != end) {
            gap--;
            p2 = p2.next;
        }
        if (p1 != p2) {
            return null;  //不相交
        }
        //一定相交了, 长的移动到距交叉点相对位置相同
        p1 = gap > 0 ? head1 : head2;  //长
        p2 = p1 == head1 ? head2 : head1;  //短
        for (int i = 1; i <= Math.abs(gap); i++) {
            p1 = p1.next;
        }
        while (p1 != p2) {
            p1 = p1.next;
            p2 = p2.next; }
        return p1;
    }

    //判断是否有环: null , 入口 （不带头节点的单链表）
    private Node isHuan(Node head) {
        if (head == null) {
            return null;
        }
        Node slow = head;
        Node fast = head;
        // 第一阶段：检测是否有环
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                break; // 有环
            }
        }
        if (fast == null || fast.next == null) { // 无环
            return null;
        }
        // 第二阶段：找环入口
        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow; // 环入口
    }

    /**
     * 3.复制带有节点随机指针的链表,使用hashMap
     */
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

    public void demo3Test() {
        int[] arr = {10, 5, 5, 3, 2, 1, 5};
        ArrayList<NodeRand> nodeList = new ArrayList<>(); //存放节点的容器
        for (int j : arr) {
            nodeList.add(new NodeRand(j)); //val  null  null
        }
        NodeRand head = null;  //不带头节点的单链表
        NodeRand tail = null;  //尾插法
        for (int i = 0; i < arr.length; i++) {
            if (i == 0) { //插入第一个节点
                head = nodeList.get(0);
                tail = head;
                head.rand = nodeList.get((int) (new Random().nextDouble() * nodeList.size()));  //随机一个节点
                continue;
            }
            tail.next = nodeList.get(i);
            tail = tail.next;
            tail.rand = nodeList.get((int) (new Random().nextDouble() * nodeList.size()));  //随机一个节点
        }
        //测试一下生成的链表的结构
        NodeRand headP = head;
        while (headP != null) {
            System.out.print(" val : " + headP.val + " ");
            Integer valNext = headP.next != null ? headP.next.val : null;
            Integer valRand = headP.rand != null ? headP.rand.val : null;
            System.out.print(" nextVal : " + valNext + " ");
            System.out.print(" randVal : " + valRand + " ");
            headP = headP.next;
            System.out.println();
        }
        System.out.println("========================测试完成  End !");

//        NodeRand newHead = copyFun1(head);  //主逻辑
        NodeRand newHead = copyFun2(head);  //主逻辑
        while (newHead != null) {
            System.out.print(" val : " + newHead.val + " ");
            Integer valNext = newHead.next != null ? newHead.next.val : null;
            Integer valRand = newHead.rand != null ? newHead.rand.val : null;
            System.out.print(" nextVal : " + valNext + " ");
            System.out.print(" randVal : " + valRand + " ");
            newHead = newHead.next;
            System.out.println();
        }
    }

    private NodeRand copyFun2(NodeRand head) {
        if (head == null) {
            return null;
        }
        NodeRand p = head;  //遍历指针
        while (p != null) {
            NodeRand copyNode = new NodeRand(p.val);  //克隆
            copyNode.next = p.next;
            p.next = copyNode;  //插入缝隙
            p = copyNode.next;  //遍历下一个老节点
        }
        p = head;
        while (p != null) {
            NodeRand q = p.next;
            q.rand = p.rand.next;  //指向新节点的rand域
            p = q.next;
        }
        //分离节点
        NodeRand newHead = new NodeRand(-1);  //头节点
        NodeRand newTail = newHead; //尾插法
        p = head;   //老
        while (p != null) {
            NodeRand q = p.next;  //新
            p.next = q.next; //恢复链表
            //提取新节点
            newTail.next = q;
            newTail = q;
            q.next = null;

            p = p.next;
        }
        return newHead.next;
    }

    private NodeRand copyFun1(NodeRand head) {
        HashMap<NodeRand, NodeRand> map = new HashMap<>(); //《老，新》
        NodeRand p = head; //遍历指针
        while (p != null) {
            map.put(p, new NodeRand(p.val));  //拷贝一个新堆空间Node作为新节点, 只拷贝val
            p = p.next;
        }
        p = head; //遍历指针
        while (p != null) {
            map.get(p).next = map.get(p.next);
            map.get(p).rand = map.get(p.rand); //操作新节点的next rand
            p = p.next;  //向下遍历
        }
        return map.get(head); //返回新的链表
    }


    /**
     * 2.链表 paration 且保持稳定
     */
    public void demo2Test() {
        int[] arr = {10, 5, 5, 3, 2, 1, 5};
        Node head = buildLinkedList(arr);
        int x = 10;
        head = parationFun(head, x);
        printNode(head);
    }

    private Node parationFun(Node head, int key) {
        if (head == null) {
            return null;
        }
        Node sh = null;
        Node st = null; // <
        Node eh = null;
        Node et = null; // =
        Node bh = null;
        Node bt = null; // >    6个辅助变量
        Node p = head;  //遍历指针
        while (p != null) {
            if (p.val < key) {  // 1.<
                if (sh == null && st == null) {  //第一次
                    sh = p;
                    st = p;
                } else {  //非第一次，扩张
                    st.next = p;
                    st = p;
                }
            } else if (p.val > key) {  // 2.>
                if (bh == null && bt == null) {
                    bh = p;
                    bt = p;
                } else {
                    bt.next = p;
                    bt = p;
                }
            } else {  // 3.=
                if (eh == null && et == null) {
                    eh = p;
                    et = p;
                } else {
                    et.next = p;
                    et = p;
                }
            }
            p = p.next;  //链表向后遍历
        }//while
        if (st != null) {
            st.next = null;
        }
        if (et != null) {
            et.next = null;
        }
        if (bt != null) {
            bt.next = null;
        }
        // < ---> = ---> > 三个区域给串起来
        //讨论有没有这三部分区域 1. sh st   2. eh et   3. bh bt
        if (st != null) {  //1.假设< 区域存在
            st.next = eh != null ? eh : bh;
            if (et != null) {
                et.next = bh;
            }
            return sh;
        }
        if (et != null) {  //2. < 区域不存在了
            et.next = bh;
            return eh;
        }
        return bh; //3.小于等于区域都不存在了
    }


    /**
     * 1.判断回文链表
     * 快慢指针，慢指针指向中间，再往下移动改变节点指针指向前，
     * 从两头往中间遍历，有一个为null就停止， 《判断》
     * 恢复链表结构
     */
    public void demo1Test() {
        int[] arr = {1, 2, 3, 4, 5};
        Node head = buildLinkedList(arr);
        System.out.println(isH(head));
        printNode(head);
    }

    //根据数组创建不带头节点的单链表
    private Node buildLinkedList(int[] arr) {
        Node head = null;  //不带头节点的单链表
        Node tail = null; //尾插法
        for (int i = 0; i < arr.length; i++) {
            if (i == 0) {
                head = new Node(arr[i], null);
                tail = head;
                continue;
            }
            tail.next = new Node(arr[i], null);
            tail = tail.next;
        }
        return head;
    }

    private boolean isH(Node head) {
        if (head == null || head.next == null) {
            return true;
        }
        //1.快慢指针，找到中间节点(奇) / 中间节点偏左节点(偶)
        Node p = head;
        Node q = head;
        while (q.next != null && q.next.next != null) {
            p = p.next;
            q = q.next.next;
        }
        Node mid = p; //记录中间节点

        //2.修改后半部分节点指针指向
        q = mid.next;
        while (q != null) {
            Node t = q;
            q = q.next;
            t.next = p;
            p = t;
        }
        Node tail = p; //记录尾巴节点
        mid.next = null;

        //3.两头往中间走
        while (head != null && p != null) {
            if (head.val != p.val) {
                reverseNode(mid, tail);  //恢复节点
                return false;
            }
            head = head.next;
            p = p.next;
        }

        //4.恢复后半部分节点指向
        reverseNode(mid, tail);

        return true;
    }

    //恢复链表节点指向的方法
    private void reverseNode(Node mid, Node tail) {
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

    //打印链表
    private void printNode(Node head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
    }

}
