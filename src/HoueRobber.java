public class HoueRobber {
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }
    }

    public static int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[] {0, 0};
        }
        int[] left = dfs(root.left);
        int[] right = dfs(root.right);
        int[] curr = new int[2]; // curr[0] = max amount if we do not rob this node, curr[1] = max amount if we rob this node
        curr[0] = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        curr[1] = root.val + left[0] + right[0];
        return curr;
    }
}
