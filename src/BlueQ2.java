import java.util.TreeSet;

public class BlueQ2 {
    /**
     * Returns which has a higher range: a given linked list or a given tree.
     * The range of a data structure is the difference between its highest
     * value and its lowest value.
     * 
     * Returns "list" if the list has a higher range and "tree" if the tree has
     * a higher range. You can assume there will not be a tie, and neither head
     * nor root will be null.
     * 
     * Example:
     *   List:
     *      7 -> 8 -> -2 -> 9 -> 21
     *   Tree:
     *            12
     *          /    \
     *         6      18
     *        / \    /  
     *       4   8  16  
     *   Expected Answer: "list"
     * 
     * Explanation:
     *   The largest number in the list is 21 and -2 is the smallest.
     *   Thus the range of the list is 21 - -2 = 23
     *   The largest number in the tree is 18, and 4 is the smallest.
     *   Thus the range of the tree is 18 - 4 = 14
     *   23 is bigger than 14, so the list has the bigger range.
     *    
     * 
     * @param head the head of the list
     * @param root the root of the tree
     * @return "list" if the list has a bigger range, "tree" otherwise
     */
    public static String biggerRange(ListNode head, TreeNode root) {
        int listMin = Integer.MAX_VALUE;
        int listMax = Integer.MIN_VALUE;
        
        while (head != null) {
            if (head.data < listMin) {
                listMin = head.data;
            }
            if (head.data > listMax) {
                listMax = head.data;
            }

            head = head.next;
        }

        int treeMax = getTreeMax(root);
        int treeMin = getTreeMin(root);

        int listRange = listMax - listMin;
        int treeRange = treeMax - treeMin;
        if (listRange > treeRange) return "list";
        return "tree";
    }

    public static int getTreeMax(TreeNode root) {
        if (root == null) return Integer.MIN_VALUE;
        Integer left_max = getTreeMax(root.left);
        Integer right_max = getTreeMax(root.right);
        return Math.max(left_max, Math.max(right_max, root.data));
    }

    public static int getTreeMin(TreeNode root) {
        if (root == null) return Integer.MAX_VALUE;
        Integer left_min = getTreeMin(root.left);
        Integer right_min = getTreeMin(root.right);
        return Math.min(left_min, Math.min(right_min, root.data));
    }

}
