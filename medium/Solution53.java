// LeetCode Problem 53: Maximum Subarray
// Difficulty: Medium

public class Solution53 {
    // Method to find the maximum subarray sum using Kadane's Algorithm
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            // Either extend the current subarray or start a new one
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return maxSum;
    }

    // Main method for testing in VS Code
    public static void main(String[] args) {
        Solution53 sol = new Solution53();
        
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        
        int result = sol.maxSubArray(nums);
        
        System.out.println("Maximum Subarray Sum: " + result);
    }
}
