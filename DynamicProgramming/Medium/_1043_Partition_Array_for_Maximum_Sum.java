/*
LeetCode Problem: https://leetcode.com/problems/partition-array-for-maximum-sum/

Question: 1043. Partition Array for Maximum Sum

Problem Statement: Given an integer array arr, partition the array into (contiguous) subarrays of length at most k. After partitioning, each subarray has their values changed to become the maximum value of that subarray.

Return the largest sum of the given array after partitioning. Test cases are generated so that the answer fits in a 32-bit integer.

Example 1:
Input: arr = [1,15,7,9,2,5,10], k = 3
Output: 84
Explanation: arr becomes [15,15,15,9,10,10,10]

Example 2:
Input: arr = [1,4,1,5,7,3,6,1,9,9,3], k = 4
Output: 83

Example 3:
Input: arr = [1], k = 1
Output: 1

Constraints:
1 <= arr.length <= 500
0 <= arr[i] <= 10^9
1 <= k <= arr.length
*/

/*
Approach: Bottom-up DP over Suffix Start Index
Goal:
- Partition arr into contiguous subarrays of length at
  most k. Each subarray's elements all become its
  maximum value. Maximize the total sum.
Core Idea:
- dp[i] = best sum obtainable from arr[i..n-1].
- For a start index i, try every first partition
  arr[i..j] with length <= k. Its contribution is
  max(arr[i..j]) * length, and the remainder is dp[j + 1].
- Track the running maximum while extending j, so each
  candidate costs O(1).
- Fill dp from right to left so dp[j + 1] is already
  known. dp[n] = 0 is the base case.
Algorithm Steps:
1. Allocate dp[n + 1], all zeros.
2. For i from n - 1 down to 0:
   a. currentMax = 0.
   b. For j from i to min(i + k, n) - 1:
      - currentMax = max(currentMax, arr[j]).
      - dp[i] = max(dp[i], dp[j + 1] + currentMax * (j - i + 1)).
3. Return dp[0].
Time Complexity:
- O(n * k)
n start indices, each trying up to k partition lengths.
Space Complexity:
- O(n)
dp array.
Result:
- Returns the largest achievable sum after partitioning.
*/

package DynamicProgramming.Medium;

// Solution Class
class Solution {
  // Method to find the largest sum of the given array after partitioning
  public int maxSumAfterPartitioning(int[] arr, int k) {
    // Initialize the size of the arr
    int size = arr.length;

    // Initialize the dp array
    int[] dp = new int[size + 1];

    // Iterate over the arr array
    for (int i = size - 1; i >= 0; i--) {
      // Initialize the currentMax
      int currentMax = 0;

      // Iterate over the window
      for (int j = i; j < Math.min(i + k, size); j++) {
        // Update the currentMax
        currentMax = Math.max(arr[j], currentMax);

        // Get the window size
        int windowSize = j - i + 1;

        // Update the dp array
        dp[i] = Math.max(dp[i], dp[j + 1] + currentMax * windowSize);
      }

    }

    // Return the dp[0]
    return dp[0];
  }
}

public class _1043_Partition_Array_for_Maximum_Sum {
  // Main method to test maxSumAfterPartitioning
  public static void main(String[] args) {
    int[] arr = new int[] { 1, 4, 1, 5, 7, 3, 6, 1, 9, 9, 3 };
    int k = 4;

    int result = new Solution().maxSumAfterPartitioning(arr, k);

    System.out.println("The largest sum of the given array after partitioning is : " + result);
  }
}