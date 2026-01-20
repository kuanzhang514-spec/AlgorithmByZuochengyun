import org.junit.jupiter.api.Test;

import java.util.*;

/**
 * 二叉树算法的代码
 */

public class Demo7 {

    private TreeNode buildTree(int[] arr) {
//        TreeNode treeRoot = new TreeNode(arr[0]);
//        for (int index = 1; index < arr.length; index++) {   //构造二叉树
////            insertNode(null, treeRoot, arr[index]);  //挨个节点进行插入，每次从顶处向下去判断
//            insertNode(treeRoot, arr[index]);  //挨个节点进行插入，每次从顶处向下去判断
//        }
        TreeNode treeRoot = null;
        for (int index = 0; index < arr.length; index++) {
            treeRoot = insertNode(treeRoot, arr[index]);  //挨个节点进行插入，每次从顶处向下去判断
        }
        return treeRoot;
    }

    //insertNode(null, treeRoot, arr[index]);
//    private void insertNode(TreeNode parent, TreeNode p, int val) {
//        if (p == null) {
//            if (val < parent.val) {
//                parent.leftChild = new TreeNode(val);  //左孩子
//            } else if (val > parent.val) {
//                parent.rightChild = new TreeNode(val);  //右孩子
//            }
//            //val相等不插入
//            return;
//        }
//        if (val < p.val) {
//            insertNode(p, p.leftChild, val);   //左插
//        } else if (val > p.val) {
//            insertNode(p, p.rightChild, val);  //右插
//        }
//    }

    //insertNode(treeRoot, arr[index]);
//    private void insertNode(TreeNode p, int val) {
//        if (val < p.val) {
//            if (p.leftChild == null) {
//                p.leftChild = new TreeNode(val);
//            } else {
//                insertNode(p.leftChild, val);
//            }
//        } else if (val > p.val) {
//            if (p.rightChild == null) {
//                p.rightChild = new TreeNode(val);
//            } else {
//                insertNode(p.rightChild, val);
//            }
//        }
//    }

    //最优节点插入代码   TreeNode treeRoot = insertNode(null, for ---> arr[index])
    private TreeNode insertNode(TreeNode p, int val) {
        if (p == null) {
            return new TreeNode(val);  // 基础情况：创建新节点
        }
        if (val < p.val) {
            p.leftChild = insertNode(p.leftChild, val);
        } else if (val > p.val) {
            p.rightChild = insertNode(p.rightChild, val);
        }
        return p;
    }


    @Test
    public void test() {
        int[] arr = {3, 1, 2, 5, 7, 4, 0};
        TreeNode treeRoot = buildTree(arr);  //建树
//        System.out.print("前序：");
//        preOrder(treeRoot);
//        System.out.print("\n中序：");
//        inOrder(treeRoot);
//        System.out.print("\n后序：");
//        PostOrder(treeRoot);

        int maxSize = levelOrder(treeRoot);
        System.out.println();
        System.out.println(maxSize);
    }


    //非递归前序
//    public void preOrder(TreeNode treeRoot) {
//        if (treeRoot == null) {
//            return;   //空树
//        }
//        Stack<TreeNode> stack = new Stack<>(); //栈
//        TreeNode p = treeRoot;
//        while (p != null || !stack.isEmpty()) {
//            if (p != null) {
//                stack.push(p);
//                System.out.print(p.val + " ");
//                p = p.leftChild;
//            } else {
//                TreeNode pop = stack.pop();
//                p = pop.rightChild;
//            }
//        }
//    }

    public void preOrder(TreeNode treeRoot) {
        if (treeRoot == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.push(treeRoot);  //先入栈一个节点
        while (!stack.isEmpty()) {
            TreeNode pop = stack.pop();   //出栈
            System.out.print(pop.val + " ");  //访问
            TreeNode rightChild = pop.rightChild;
            if (pop.rightChild != null) {
                stack.push(rightChild);   //先入栈右孩子
            }
            TreeNode leftChild = pop.leftChild;
            if (pop.leftChild != null) {
                stack.push(leftChild);  //先入栈右孩子
            }
        }
    }

    //非递归中序
    public void inOrder(TreeNode treeRoot) {
        if (treeRoot == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        TreeNode p = treeRoot;
        while (p != null || !stack.isEmpty()) {
            if (p != null) {
                stack.push(p);    //不停的把左边界进栈
                p = p.leftChild;   //继续往左撺
            } else {
                TreeNode pop = stack.pop();
                System.out.print(pop.val + " ");  //弹出就打印
                p = pop.rightChild;  //右子树也这么干
            }
        }
    }

    //非递归后序
    public void PostOrder(TreeNode treeRoot) {
        if (treeRoot == null) {
            return;
        }
        TreeNode p = treeRoot;
        TreeNode pop = null;
        Stack<TreeNode> stack = new Stack<>();
        while (p != null || !stack.isEmpty()) {
            if (p != null) {
                stack.push(p);
                p = p.leftChild;
            } else {
                TreeNode peek = stack.peek();
                if (peek.rightChild == null || peek.rightChild == pop) {
                    pop = stack.pop();
                    System.out.print(pop.val + " ");
                } else {
                    p = peek.rightChild;
                }
            }
        }
    }

//    public void PostOrder(TreeNode treeRoot) {  //两栈法的后序非递归
//        if (treeRoot == null) {
//            return;
//        }
//        Stack<TreeNode> stack1 = new Stack<>();  //栈1
//        Stack<TreeNode> stack2 = new Stack<>();  //栈2
//        stack1.push(treeRoot);  //栈1中先入栈根节点
//        while (!stack1.isEmpty()) {
//            TreeNode pop = stack1.pop();  //栈1弹出
//            stack2.push(pop);  //压入到栈2中
//
//            TreeNode leftChild = pop.leftChild;
//            TreeNode rightChild = pop.rightChild;
//            if (leftChild != null) {
//                stack1.push(leftChild);   //先入栈左孩子
//            }
//            if (rightChild != null) {
//                stack1.push(rightChild);   //再入栈右孩子
//            }
//        }
//        while (!stack2.isEmpty()) {
//            System.out.print(stack2.pop().val + " ");   //此时依次弹出栈2中的节点就是后序的
//        }
//    }

    //返回二叉树的最大宽度
    public int levelOrder(TreeNode treeRoot) {
        if (treeRoot == null) {
            return 0;
        }
        Queue<TreeNode> queue = new LinkedList<>(); //辅助队列
        queue.offer(treeRoot);
        int maxSize = 0;
        while (!queue.isEmpty()) {
            int c = queue.size();   //这一层节点的个数
            if (c > maxSize) {
                maxSize = c;
            }
            for (int i = 0; i < c; i++) {  //遍历这一层的节点
                TreeNode poll = queue.poll();
                if (poll.leftChild != null) {
                    queue.offer(poll.leftChild);
                }
                if (poll.rightChild != null) {
                    queue.offer(poll.rightChild);
                }
            }
        }
        return maxSize;
    }


    @Test
    public void test2() {
//        int[] arr = {3, 1, 2, 5, 7, 4};
//        int[] arr = {7, 5, 3, 9, 8};
        int[] arr = {5, 3, 4, 7, 1, 6, 8};
        TreeNode treeRoot = buildTree(arr);  //建树
//        System.out.println("是二叉排序树？" + isSearchTree(treeRoot));
//        System.out.println("是完全二叉树？" + isWanQuanTree(treeRoot));
//        System.out.println("是满二叉树？" + isManTree(treeRoot));
        System.out.println("是平衡二叉树？" + isAvlTree(treeRoot).isBalanceNode);
    }

    /**
     * 判断二叉树是不是<搜索二叉树>
     */
    public boolean isSearchTree(TreeNode treeRoot) {
        if (treeRoot == null) {
            return false;  //空树
        }
        Stack<TreeNode> stack = new Stack<>(); //栈
        TreeNode p = treeRoot;
        long lastVal = Long.MIN_VALUE; //初始化为Long型最小值
        while (p != null || !stack.isEmpty()) {
            if (p != null) {
                stack.push(p);
                p = p.leftChild;
            } else {
                TreeNode pop = stack.pop();
                int popVal = pop.val;
                if (popVal < lastVal) {  //检查一下
                    return false;
                }
                lastVal = popVal;  //指向上一个访问的节点值
                p = pop.rightChild;
            }
        }
        return true;
    }

    /**
     * 判断二叉树是不是<完全二叉树>
     * 完全二叉树：最后一层可以不满，但是节点一定是靠左的
     * 层序遍历：如果遍历到第一个左右孩子不双全的节点，那么在这之后遍历到的节点就必须要是叶子节点
     */
    public boolean isWanQuanTree(TreeNode treeRoot) {
        if (treeRoot == null) {
            return true;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(treeRoot);
        boolean flag = false; //标记是否访问到过--> 叶子、仅有左孩子的节点（既孩子不全的节点）
        while (!queue.isEmpty()) {
            TreeNode poll = queue.poll();
            boolean haveLeft = poll.leftChild != null;
            boolean haveRight = poll.rightChild != null;
            if (haveRight && !haveLeft) {  //仅有右节点
                return false;
            }
            if (flag && (haveLeft || haveRight)) { //必须只能是叶子节点
                return false;
            }
            if (!haveLeft || !haveRight) {  //孩子不双全
                flag = true;
            }
            if (haveLeft) {
                queue.offer(poll.leftChild);
            }
            if (haveRight) {
                queue.offer(poll.rightChild);
            }
        }
        return true;
    }

    /**
     * 判断二叉树是不是<满二叉树>
     * 分层层序遍历：每一层的节点个数必须是2^(h-1)
     */
    public boolean isManTree(TreeNode treeRoot) {
        if (treeRoot == null) {
            return true;
        }
        int h = 0;  //标记是第几层了
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(treeRoot);
        while (!queue.isEmpty()) {
            int c = queue.size();  //这一层的节点个数
            int shouldNodeNum = (int) Math.pow(2, ++h - 1); //本层应该有几个节点
            if (c != shouldNodeNum) {
                return false;
            }
            for (int i = 0; i < c; i++) {  //遍历这一层节点
                TreeNode poll = queue.poll();
                //收集下一层的节点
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

    /**
     * 判断一棵二叉树是不是平衡二叉树
     */
    static class ReturnType {  //封装函数调用的返回值 的静态内部类
        int high;  //该节点的高度
        boolean isBalanceNode;  //以该节点为根的子树平衡吗？

        public ReturnType(int high, boolean isBalanceNode) {
            this.high = high;
            this.isBalanceNode = isBalanceNode;
        }
    }

    public ReturnType isAvlTree(TreeNode node) {  //调用isAvlTree(root).isBalanceNode
        if (node == null) {
            return new ReturnType(0, true);  //叶子
        }
        ReturnType leftChildReturn = isAvlTree(node.leftChild);  //左子树给我返回一个信息
        ReturnType rightChildReturn = isAvlTree(node.rightChild);  //右子树给我返回一个信息
        //构造自己的信息，并返回
        int height = Math.max(leftChildReturn.high, rightChildReturn.high) + 1;  //本节点高度
        boolean isBalanceNode = leftChildReturn.isBalanceNode && rightChildReturn.isBalanceNode
                && Math.abs(leftChildReturn.high - rightChildReturn.high) < 2;  //是否平衡
        return new ReturnType(height, isBalanceNode);
    }

    /**
     * 求给定二叉排序树两个节点的最近公共祖先
     */
    public TreeNode getCommonParent(TreeNode treeRoot, TreeNode node1, TreeNode node2) {
        TreeNode node = treeRoot;
        while (node1.val < node.val && node2.val < node.val
                || node1.val > node.val && node2.val > node.val) {
            if (node2.val < node.val) {
                node = node.leftChild;
            } else {
                node = node.rightChild;
            }
        }
        return node;
    }


    /**
     * 求给定二叉树两个节点的最近公共祖先
     */
    public TreeNode getLCA(TreeNode treeRoot, TreeNode node1, TreeNode node2) {
        if (treeRoot == null) {
            return null; //空树
        }
        // ①添加各个节点与其父节点关系到Map
        HashMap<TreeNode, TreeNode> parentMap = new HashMap<>(); //节点，节点的父节点 Map
        parentMap.put(treeRoot, null); //手动把根节点填进去 treeRoot - null
        precess(treeRoot, parentMap);  //存放各个节点的父子关系的逻辑
        // node1 ②根据 子 - 父关系 Map获取node1到根节点的链路Set
        HashSet<TreeNode> pathSet = new HashSet<>();  //存放node1节点的父节点链路 Set
        TreeNode cur = node1;  //遍历指针
        while (cur != null) {
            pathSet.add(cur);  //把自己加进去
            cur = parentMap.get(cur); //获取父节点
        }
        //node2 ③依次弹出这个Map判断是不是在node1节点的父节点链路中
        cur = node2;
        for (int i = 0; i < parentMap.size(); i++) {
            if (pathSet.contains(cur)) {
                return cur;
            }
            cur = parentMap.get(cur); //往上走
        }
        return null;
    }

    private void precess(TreeNode node, HashMap<TreeNode, TreeNode> parentMap) {
        if (node == null) {
            return;
        }
        if (node.leftChild != null) {
            parentMap.put(node.leftChild, node); //自己
            precess(node.leftChild, parentMap); //递归往下
        }
        if (node.rightChild != null) {
            parentMap.put(node.rightChild, node); //自己
            precess(node.rightChild, parentMap); //递归往下
        }
    }


    @Test
    public void test3() {
        //零散节点
        TreeNodeHaveParent node1 = new TreeNodeHaveParent(1);
        TreeNodeHaveParent node2 = new TreeNodeHaveParent(2);
        TreeNodeHaveParent node3 = new TreeNodeHaveParent(3);
        TreeNodeHaveParent node4 = new TreeNodeHaveParent(4);
        TreeNodeHaveParent node5 = new TreeNodeHaveParent(5);
        TreeNodeHaveParent node6 = new TreeNodeHaveParent(6);
        //构建树
        build1(node1, node2, true);
        build1(node1, node3, false);
        build1(node2, node4, true);
        build1(node2, node5, false);
        build1(node5, node6, false);
        //调用方法获取后继，打印
        print1(node1, node1);
        print1(node1, node2);
        print1(node1, node3);
        print1(node1, node4);
        print1(node1, node5);
        print1(node1, node6);
    }

    @Test
    public void testInorderSuccessorComprehensive() {
        // 构建一棵更复杂的树：
        //          10
        //        /    \
        //       5      20
        //      / \    /  \
        //     3   7  15   25
        //    /   / \     /
        //   1   6   8   22
        //            \
        //             9

        TreeNodeHaveParent n10 = new TreeNodeHaveParent(10);
        TreeNodeHaveParent n5 = new TreeNodeHaveParent(5);
        TreeNodeHaveParent n20 = new TreeNodeHaveParent(20);
        TreeNodeHaveParent n3 = new TreeNodeHaveParent(3);
        TreeNodeHaveParent n7 = new TreeNodeHaveParent(7);
        TreeNodeHaveParent n15 = new TreeNodeHaveParent(15);
        TreeNodeHaveParent n25 = new TreeNodeHaveParent(25);
        TreeNodeHaveParent n1 = new TreeNodeHaveParent(1);
        TreeNodeHaveParent n6 = new TreeNodeHaveParent(6);
        TreeNodeHaveParent n8 = new TreeNodeHaveParent(8);
        TreeNodeHaveParent n22 = new TreeNodeHaveParent(22);
        TreeNodeHaveParent n9 = new TreeNodeHaveParent(9);

        // 构建连接
        build1(n10, n5, true);    // 10.left = 5
        build1(n10, n20, false);  // 10.right = 20

        build1(n5, n3, true);     // 5.left = 3
        build1(n5, n7, false);    // 5.right = 7

        build1(n20, n15, true);   // 20.left = 15
        build1(n20, n25, false);  // 20.right = 25

        build1(n3, n1, true);     // 3.left = 1

        build1(n7, n6, true);     // 7.left = 6
        build1(n7, n8, false);    // 7.right = 8

        build1(n25, n22, true);   // 25.left = 22

        build1(n8, n9, false);    // 8.right = 9

        // 中序遍历顺序应为：
        // 1 → 3 → 5 → 6 → 7 → 8 → 9 → 10 → 15 → 20 → 22 → 25

        System.out.println("=== 测试：复杂二叉树的中序后继 ===");
        print1(n10, n1);   // 1 → 3
        print1(n10, n3);   // 3 → 5
        print1(n10, n5);   // 5 → 6
        print1(n10, n6);   // 6 → 7
        print1(n10, n7);   // 7 → 8
        print1(n10, n8);   // 8 → 9
        print1(n10, n9);   // 9 → 10
        print1(n10, n10);  // 10 → 15
        print1(n10, n15);  // 15 → 20
        print1(n10, n20);  // 20 → 22
        print1(n10, n22);  // 22 → 25
        print1(n10, n25);  // 25 → null
    }

    @Test
    public void testRightSkewedTree() {
        // 右斜树：1 → 2 → 3 → 4（全部右孩子）
        // 中序：1, 2, 3, 4
        TreeNodeHaveParent a = new TreeNodeHaveParent(1);
        TreeNodeHaveParent b = new TreeNodeHaveParent(2);
        TreeNodeHaveParent c = new TreeNodeHaveParent(3);
        TreeNodeHaveParent d = new TreeNodeHaveParent(4);

        build1(a, b, false);
        build1(b, c, false);
        build1(c, d, false);

        System.out.println("=== 测试：右斜树 ===");
        print1(a, a); // 1 → 2
        print1(a, b); // 2 → 3
        print1(a, c); // 3 → 4
        print1(a, d); // 4 → null
    }

    @Test
    public void testLeftSkewedTree() {
        // 左斜树：4 ← 3 ← 2 ← 1（全部左孩子）
        // 中序：4, 3, 2, 1
        TreeNodeHaveParent a = new TreeNodeHaveParent(1);
        TreeNodeHaveParent b = new TreeNodeHaveParent(2);
        TreeNodeHaveParent c = new TreeNodeHaveParent(3);
        TreeNodeHaveParent d = new TreeNodeHaveParent(4);

        build1(a, b, true);
        build1(b, c, true);
        build1(c, d, true);

        System.out.println("=== 测试：左斜树 ===");
        print1(a, d); // 4 → 3
        print1(a, c); // 3 → 2
        print1(a, b); // 2 → 1
        print1(a, a); // 1 → null
    }

    @Test
    public void testSingleNode() {
        TreeNodeHaveParent root = new TreeNodeHaveParent(42);
        System.out.println("=== 测试：单节点树 ===");
        print1(root, root); // 42 → null
    }

    private void build1(TreeNodeHaveParent parent, TreeNodeHaveParent child, boolean isLeft) {
        if (isLeft) {  //左边
            parent.leftChild = child;
        } else {
            parent.rightChild = child;
        }
        child.parent = parent;
    }

    private void print1(TreeNodeHaveParent treeRoot, TreeNodeHaveParent node) {
        System.out.print("节点: " + node.val + " 的后继是:");
        TreeNodeHaveParent postNode = getPostNode(treeRoot, node);
        if (postNode != null) {
            System.out.println(postNode.val);
        } else {
            System.out.println("null");
        }
    }

    /**
     * (含父节点指针)节点
     */
    public static class TreeNodeHaveParent {
        int val;
        TreeNodeHaveParent leftChild;
        TreeNodeHaveParent rightChild;
        TreeNodeHaveParent parent;  //父节点指针

        public TreeNodeHaveParent(int val) {
            this.val = val;
        }
    }

    /**
     * 找node节点的后继节点,node节点是给定的一定在二叉树中存在的节点
     * (1)如果node节点有右子树，那么就是右子树的最左边节点
     * (2)如果node节点没有右子树，依据node的parent指针迭代往上走，直到确定node在parent节点的左边
     */
    public TreeNodeHaveParent getPostNode(TreeNodeHaveParent treeRoot, TreeNodeHaveParent node) {
        if (treeRoot == null) {
            return null;
        }
        if (node.rightChild != null) {  //有右子树
            TreeNodeHaveParent cur = node.rightChild;
            while (cur.leftChild != null) {
                cur = cur.leftChild;  //不断往左走
            }
            return cur;
        }
        //无右子树
        TreeNodeHaveParent cur = node; //遍历指针
        TreeNodeHaveParent parent = node.parent;  //父节点
        while (parent != null) {
            if (parent.leftChild == cur) {
                return parent;
            }
            cur = parent;
            parent = parent.parent;  //迭代
        }
        return null;  //无后继
    }


    @Test
    public void test4() {
        int[] arr = {5, 3, 4, 7, 1, 6, 8};
        TreeNode treeRoot = buildTree(arr);  //建树
        String SerializeString = buildTreeToSerializeString(treeRoot);
        System.out.println("序列化的字符串：" + SerializeString);
        //反序列化
        TreeNode newTreeRoot = buildSerializeStringToTreeMain(SerializeString);
        System.out.print("反序列化构建树：");
        preOrder(newTreeRoot);
        System.out.println();
    }

    /**
     * 1.树序列化成字符串（前序遍历）
     */
    public String buildTreeToSerializeString(TreeNode node) {
        if (node == null) {
            return "#_";
        }
        String res = node.val + "_";
        res += buildTreeToSerializeString(node.leftChild);
        res += buildTreeToSerializeString(node.rightChild);
        return res;
    }

    /**
     * 2.由（前序遍历）序列化的字符串还原树
     */
    public TreeNode buildSerializeStringToTreeMain(String serialize) {
        if (serialize == null || serialize.equals("#_")) {
            return null;  //空树
        }
        String[] nodes = serialize.split("_", 0);
        Queue<String> queue = new LinkedList<>();
        for (String node : nodes) {
            queue.offer(node);
        }
        return buildSerializeStringToTree(queue);
    }

    private TreeNode buildSerializeStringToTree(Queue<String> queue) {
        if (queue.isEmpty()) {
            return null;
        }
        String poll = queue.poll();
        if (poll.equals("#")) {
            return null;
        }
        TreeNode head = new TreeNode(Integer.parseInt(poll));  //构建的子树头
        head.leftChild = buildSerializeStringToTree(queue);
        head.rightChild = buildSerializeStringToTree(queue);
        return head;
    }


    /**
     * 构建对折树 凸false 凹true
     */
    @Test
    public void test111() {
        int N = 3;  //对折几次
        precess(1, N, true);  //逻辑上模拟一下这棵二叉树
    }

    public void precess(int i, int N, boolean down) {
        if (i > N) {
            return;
        }
        precess(i + 1, N, true);
        System.out.print(down ? "凹" : "凸");
        precess(i + 1, N, false);
    }

}
