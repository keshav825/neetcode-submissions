
class Solution {
    public static void solve(TreeNode root, int level, int[] ans) {
        if (root == null)
            return;
        ans[level] = root.val;
        solve(root.left, level + 1, ans);
        solve(root.right, level + 1, ans);
    }

    public static int height(TreeNode root) {
        if (root == null)
            return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }
    public List<Integer> rightSideView(TreeNode root) {
        int height = height(root);
        int[] ans = new int[height];
        solve(root, 0, ans);
        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < height; i++) {
            result.add(ans[i]);
        }
        return result;
    }
}
