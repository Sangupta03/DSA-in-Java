package BST;
class largestBST {

    int ans = 0;

    public int largestBstQ(BinaryTreeNode<Integer> root) {
        solve(root);
        return ans;
    }

    public int[] solve(BinaryTreeNode<Integer> root) {

        if(root == null){
            return new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }

        int[] left = solve(root.left);
        int[] right = solve(root.right);

        // min, max, size
        if(root.data > left[1] && root.data < right[0]) {

            int size = left[2] + right[2] + 1;

            ans = Math.max(ans, size);

            int min = Math.min(root.data, left[0]);
            int max = Math.max(root.data, right[1]);

            return new int[]{min, max, size};
        }

        // This subtree is not a BST
        return new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, 0};
    }
}