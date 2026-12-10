package D10_12_2026;


import java.util.*;

public class LeetCode94 {

    // Khai báo Node của cây nhị phân
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
            this.left = null;
            this.right = null;
        }
    }

    // Thuật toán Inorder
    static void inorder(TreeNode root, List<Integer> result) {

        // Điều kiện dừng
        if (root == null) {
            return;
        }

        // Duyệt bên trái
        inorder(root.left, result);

        // Duyệt Node hiện tại
        result.add(root.val);

        // Duyệt bên phải
        inorder(root.right, result);
    }

    public static void main(String[] args) {

        /*
                1
               / \
              2   3
        */

        // Khởi tạo cây
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        // Danh sách lưu kết quả
        List<Integer> result = new ArrayList<>();

        // Gọi thuật toán
        inorder(root, result);

        // In kết quả
        System.out.println("Inorder Traversal: " + result);
    }
}
