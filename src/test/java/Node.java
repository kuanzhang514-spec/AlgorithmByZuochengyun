/**
 * 单链表的节点类
 */

public class Node {
    int val;  //值
    Node next;  //指针

    public Node(int val) {
        this.val = val;
    }

    public Node(int val, Node next) {
        this.val = val;
        this.next = next;
    }
}
