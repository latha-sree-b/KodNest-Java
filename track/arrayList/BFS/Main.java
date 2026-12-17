package BFS;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int value) {
        data = value;
        left = null;
        right = null;
    }
}

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        TreeNode[] nodes = new TreeNode[n];
        int[] leftIds = new int[n];
        int[] rightIds = new int[n];

        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            leftIds[i] = scanner.nextInt();
            rightIds[i] = scanner.nextInt();
            nodes[i] = new TreeNode(value);
        }

        for (int i = 0; i < n; i++) {
            if (leftIds[i] != -1) {
                nodes[i].left = nodes[leftIds[i]];
            }
            if (rightIds[i] != -1) {
                nodes[i].right = nodes[rightIds[i]];
            }
        }

        TreeNode root = null;
        if (n > 0) {
            root = nodes[0];
        }

        if (root == null) {
            System.out.println("Levels: EMPTY");
        } else {
            Queue<TreeNode> queue = new ArrayDeque<>();
            queue.add(root);
            int level = 1;

            while (!queue.isEmpty()) {
                int levelSize = queue.size();
                System.out.print("Level " + level + ":");

                for (int i = 0; i < levelSize; i++) {
                    TreeNode current = queue.poll();
                    System.out.print(" " + current.data);

                    if (current.left != null) {
                        queue.add(current.left);
                    }
                    if (current.right != null) {
                        queue.add(current.right);
                    }
                }

                System.out.println();
                level++;
            }
        }

        scanner.close();
    }
}
