class Solution26 {

    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int i = 0; // slow pointer

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }

        return i + 1; // number of unique elements
    }

    // ✅ MAIN METHOD (required to run in VS Code)
    public static void main(String[] args) {
        Solution26 sol = new Solution26();

        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};

        int k = sol.removeDuplicates(nums);

        System.out.println("Number of unique elements: " + k);

        System.out.print("Modified array: ");
        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
