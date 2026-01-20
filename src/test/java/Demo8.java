import org.junit.jupiter.api.Test;

import java.util.*;

/**
 * Demo7附件
 */
public class Demo8 {

    @Test
    public void test1() {
        TreeNode treeRoot = buildTree(new int[]{5, 3, 7, 4, 1, 8, 6});
        preOrder(treeRoot);
        inOrder(treeRoot);
        postOrder(treeRoot);
        postOrderByTwoStack(treeRoot);
        System.out.println("最大宽度：" + getMaxKuan(treeRoot));
    }

    public TreeNode buildTree(int[] arr) {
        TreeNode treeRoot = null;
        for (int i = 0; i < arr.length; i++) {
            treeRoot = insertNode(treeRoot, arr[i]);
        }
        return treeRoot;
    }

    /**
     * 最优二叉排序树节点插入代码
     */
    public TreeNode insertNode(TreeNode node, int val) {
        if (node == null) {
            return new TreeNode(val);
        }
        if (val < node.val) {
            node.leftChild = insertNode(node.leftChild, val);
        }
        if (val > node.val) {
            node.rightChild = insertNode(node.rightChild, val);
        }
        return node;
    }

    /**
     * 非递归前/中/后序遍历
     */
    public void preOrder(TreeNode treeRoot) {
        if (treeRoot == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.push(treeRoot);
        while (!stack.isEmpty()) {
            TreeNode pop = stack.pop();
            System.out.print(pop.val + " ");
            if (pop.rightChild != null) {
                stack.push(pop.rightChild);  //右
            }
            if (pop.leftChild != null) {
                stack.push(pop.leftChild);  //左
            }
        }
        System.out.println();
    }

    public void inOrder(TreeNode treeRoot) {
        if (treeRoot == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        TreeNode node = treeRoot;
        while (node != null || !stack.isEmpty()) {
            if (node != null) {
                stack.push(node);
                node = node.leftChild;
            } else {
                TreeNode pop = stack.pop();
                System.out.print(pop.val + " ");
                node = pop.rightChild;
            }
        }
        System.out.println();
    }

    public void postOrder(TreeNode treeRoot) {
        if (treeRoot == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        TreeNode node = treeRoot;
        TreeNode pop = null;
        while (node != null || !stack.isEmpty()) {
            if (node != null) {
                stack.push(node);
                node = node.leftChild;
            } else {
                TreeNode peek = stack.peek(); //弹栈前先判断右子树被访问过没
                if (peek.rightChild == null || peek.rightChild == pop) {
                    pop = stack.pop();
                    System.out.print(pop.val + " ");
                } else {
                    node = peek.rightChild;
                }
            }
        }
        System.out.println();
    }

    public void postOrderByTwoStack(TreeNode treeRoot) {
        if (treeRoot == null) {
            return;
        }
        Stack<TreeNode> stack1 = new Stack<>();
        stack1.push(treeRoot);
        Stack<TreeNode> stack2 = new Stack<>();
        while (!stack1.isEmpty()) {
            TreeNode pop = stack1.pop();
            stack2.push(pop);
            if (pop.leftChild != null) {
                stack1.push(pop.leftChild);
            }
            if (pop.rightChild != null) {
                stack1.push(pop.rightChild);
            }
        }
        while (!stack2.isEmpty()) {
            System.out.print(stack2.pop().val + " ");
        }
        System.out.println();
    }

    /**
     * 求二叉树的最大宽度
     */
    public int getMaxKuan(TreeNode treeRoot) {
        if (treeRoot == null) {
            return 0;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(treeRoot);
        int result = -1;
        while (!queue.isEmpty()) {
            int c = queue.size();
            if (c > result) {
                result = c; //更新最大宽度
            }
            for (int i = 0; i < c; i++) {
                TreeNode poll = queue.poll();
                if (poll.leftChild != null) {
                    queue.offer(poll.leftChild);
                }
                if (poll.rightChild != null) {
                    queue.offer(poll.rightChild);
                }
            }
        }
        return result;
    }

    /**
     * 二叉树性质判断
     * （1）是不是搜索二叉树？
     * （2）是不是完全二叉树？
     * （3）是不是满二叉树？
     * （4）二叉树平衡吗？
     */
    public boolean isBstTree(TreeNode treeRoot) {
        if (treeRoot == null) {
            return true;
        }
        Stack<TreeNode> stack = new Stack<>();
        TreeNode node = treeRoot;
        long lastNodeVal = Long.MIN_VALUE;  //上一个访问的节点val值
        while (node != null || !stack.isEmpty()) {
            if (node != null) {
                stack.push(node);
                node = node.leftChild;
            } else {
                TreeNode pop = stack.pop();
                if (pop.val < lastNodeVal) {
                    return false;
                }
                lastNodeVal = pop.val;  //更新上一个节点
                node = pop.rightChild;
            }
        }
        return true;
    }

    public boolean isWanQuanTree(TreeNode treeRoot) {
        if (treeRoot == null) {
            return true;
        }
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(treeRoot);
        boolean flag = false; //标记访问到过 叶子、仅有左孩子的节点 ？
        while (!queue.isEmpty()) {
            TreeNode poll = queue.poll();
            if (poll.rightChild != null && poll.leftChild == null) {
                return false;
            }
            if (flag && (poll.leftChild != null || poll.rightChild != null)) {
                return false;
            }
            if (poll.leftChild == null || poll.rightChild == null) {
                flag = true;  //标记
            }
            if (poll.leftChild != null) {
                queue.offer(poll.leftChild);
            }
            if (poll.rightChild != null) {
                queue.offer(poll.rightChild);
            }
        }
        return true;
    }

    public boolean isManTree(TreeNode treeRoot) {
        if (treeRoot == null) {
            return true;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(treeRoot);
        int h = 0;
        while (!queue.isEmpty()) {
            int c = queue.size();  //本层节点个数
            int shouldNodeNum = (int) Math.pow(2, ++h - 1);  //本层应该节点个数
            if (c != shouldNodeNum) {
                return false;
            }
            for (int i = 0; i < c; i++) {
                TreeNode poll = queue.poll();
                if (poll.leftChild != null) {
                    queue.offer(poll.leftChild);
                }
                if (poll.rightChild != null) {
                    queue.offer(poll.rightChild);
                }
            }
        }
        return true;
    }

    public ReturnInfo isBalanceTree(TreeNode node) {
        if (node == null) {
            return new ReturnInfo(0, true);
        }
        ReturnInfo left = isBalanceTree(node.leftChild);
        ReturnInfo right = isBalanceTree(node.rightChild);
        int high = Math.max(left.high, right.high) + 1;
        boolean isBalance = (left.isBalance && right.isBalance) && Math.abs(left.high - right.high) < 2;
        return new ReturnInfo(high, isBalance);
    }

    private static class ReturnInfo {
        int high;  //该节点的高度
        boolean isBalance;  //以这个节点为根的最小子树平衡吗？

        public ReturnInfo(int high, boolean isBalance) {
            this.high = high;
            this.isBalance = isBalance;
        }
    }

    /**
     * 求给定在二叉树中两个节点的最近公共祖先
     * 用一个HashMap存放各个节点与自己父节点的关系
     * 用一个HashSet存放node1到根节点的路径
     * 让node2节点在HashMap里往上撺，直到某个节点在node1的HashSet里
     */
    public TreeNode getLCA(TreeNode treeRoot, TreeNode node1, TreeNode node2) {
        if (treeRoot == null) {
            return null;
        }
        //1.用一个HashMap存放各个节点与自己父节点的关系
        HashMap<TreeNode, TreeNode> map = new HashMap<>();  //自己  父节点
        map.put(treeRoot, null);  //手动放根节点关系  treeRoot-null
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(treeRoot);
        while (!queue.isEmpty()) {  //层序遍历
            TreeNode poll = queue.poll();
            if (poll.leftChild != null) {
                queue.offer(poll.leftChild);
                map.put(poll.leftChild, poll);
            }
            if (poll.rightChild != null) {
                queue.offer(poll.rightChild);
                map.put(poll.rightChild, poll);
            }
        }
        //2.用一个HashSet存放node1到根节点的路径
        HashSet<TreeNode> pathSet = new HashSet<>();  //存放node1到根节点的路径
        TreeNode cur = node1;
        while (cur != null) {
            pathSet.add(cur);  //加入路径Set里
            cur = map.get(cur);
        }
        //3.让node2节点在HashMap里往上撺，直到某个节点在node1的HashSet里
        cur = node2;
        while (cur != null) {
            if (pathSet.contains(cur)) {
                return cur;
            }
            cur = map.get(cur);
        }
        return null;  //没有
    }

    /**
     * 求给定在二叉排序树中两个节点的最近公共祖先
     */
    public TreeNode getBSTTreeLca(TreeNode treeRoot, TreeNode node1, TreeNode node2) {
        if (treeRoot == null) {
            return null;
        }
        TreeNode cur = treeRoot;
        while (node1.val < cur.val && node2.val < cur.val || node1.val > cur.val && node2.val > cur.val) {
            if (node2.val < cur.val) {
                cur = cur.leftChild;
            } else {
                cur = cur.rightChild;
            }
        }
        return cur;
    }

    /**
     * 找一个含父节点指针组成节点的二叉树的后继节点
     * node.r !=null 右子树最左节点
     * node.r ==null  迭代向上找到一个parent在node的右边
     */
    private static class SpecialNode {
        int val;
        SpecialNode leftChild;
        SpecialNode rightChild;
        SpecialNode parent;

        public SpecialNode(int val) {
            this.val = val;
        }
    }

    public SpecialNode getPostNode(SpecialNode treeRoot, SpecialNode node) {
        if (treeRoot == null) {
            return null;
        }
        if (node.rightChild != null) {
            node = node.rightChild;
            while (node.leftChild != null) {
                node = node.leftChild;
            }
            return node;
        }
        //node.r ==null
        SpecialNode cur = node;
        SpecialNode parent = node.parent;
        while (parent != treeRoot) {
            if (parent.leftChild == cur) {
                return parent;
            }
            cur = parent;
            parent = parent.parent; //迭代向上
        }
        return null;
    }


    /**
     * 二叉树的<序列化>与<反序列化>
     */
    public String serializeTreeToString(TreeNode node) {  //序列化
        if (node == null) {
            return "#_";
        }
        String res = node.val + "_";
        res += serializeTreeToString(node.leftChild);
        res += serializeTreeToString(node.rightChild);
        return res;
    }

    public TreeNode reverseSerializeToTreeMain(String serialize) {  //反序列化
        if (serialize == null || serialize.equals("#_")) {
            return null; //空的
        }
        String[] nodes = serialize.split("_");
        Queue<String> queue = new LinkedList<>();
        for (int index = 0; index < nodes.length; index++) {
            queue.offer(nodes[index]);
        }
        return reverseSerializeToTree(queue);
    }

    private TreeNode reverseSerializeToTree(Queue<String> queue) {
        if (queue.isEmpty()) {
            return null;
        }
        String poll = queue.poll();
        if (poll.equals("#")) {
            return null;
        }
        TreeNode tree = new TreeNode(Integer.parseInt(poll));
        tree.leftChild = reverseSerializeToTree(queue);
        tree.rightChild = reverseSerializeToTree(queue);
        return tree;
    }

    /**
     * 折纸条
     */
    @Test
    public void test12() {
        fold();
    }

    public void fold() {
        int N = 3;
        foldFun(1, N, true);
    }

    private void foldFun(int i, int N, boolean down) {
        if (i > N) {
            return;
        }
        foldFun(i + 1, N, true);
        System.out.print(down ? "凹" : "凸");
        foldFun(i + 1, N, false);
    }

}
