/*
LeetCode Problem: https://leetcode.com/problems/largest-divisible-subset/

Question: 368. Largest Divisible Subset

Problem Statement: Given a set of distinct positive integers nums, return the largest subset answer such that every pair (answer[i], answer[j]) of elements in this subset satisfies:

answer[i] % answer[j] == 0, or
answer[j] % answer[i] == 0

If there are multiple solutions, return any of them.
Example 1:
Input: nums = [1,2,3]
Output: [1,2]
Explanation: [1,3] is also accepted.

Example 2:
Input: nums = [1,2,4,8]
Output: [1,2,4,8]

Constraints:
1 <= nums.length <= 1000
1 <= nums[i] <= 2 * 10^9
All the integers in nums are unique.
*/

/*
Approach: Sort + LIS-style DP with Predecessor Tracking
Goal:
- Find the largest subset in which every pair (a, b)
  satisfies a % b == 0 or b % a == 0.
Core Idea:
- Sort ascending. For a chain a1 < a2 < ... < ak, if
  each element divides the next, then every earlier
  element divides every later one, since divisibility
  is transitive.
- dp[i] = {longest chain ending at nums[i],
  predecessor index}.
- Transition: for each j < i with nums[i] % nums[j] == 0,
  take the best dp[j][0] + 1 and record j as the parent.
- Track the index where the longest chain ends, then
  rebuild the subset by following parent links.
Algorithm Steps:
1. Sort nums.
2. For each i: set dp[i] = {1, -1}; for each j < i, if
   nums[i] % nums[j] == 0 and dp[j][0] + 1 > dp[i][0],
   update dp[i].
3. Track the global max length and its end index.
4. Walk back from the end index via predecessors and
   collect the elements.
Time Complexity:
- O(n^2)
n elements, each scanning all earlier elements; sorting
adds O(n log n).
Space Complexity:
- O(n)
dp table and result list.
Result:
- Returns one largest divisible subset (any valid one).
*/

package DynamicProgramming.Medium;

import java.util.ArrayList;
import java.util.Arrays;

// Solution Class
class Solution {
  // Method to find the largest subset
  public ArrayList<Integer> largestDivisibleSubset(int[] nums) {
    // Sort the nums array
    Arrays.sort(nums);

    // Get the size of the nums length
    int n = nums.length;

    // Initialize the dp matrix where dp[i] = {maxLen, prevIdx}
    int[][] dp = new int[n][2];

    // Initialize the maxLength
    int maxLength = 1;

    // Initialize the startIndex
    int startIndex = 0;

    // Iterate over the nums array
    for (int i = 0; i < n; i++) {
      // Initialize the dp values
      dp[i][0] = 1;
      dp[i][1] = -1;

      // Iterate over the rest of the array
      for (int j = 0; j < i; j++) {
        if (nums[i] % nums[j] == 0 && dp[j][0] + 1 > dp[i][0]) {
          dp[i][0] = dp[j][0] + 1;
          dp[i][1] = j;
        }
      }

      // Update the maxLength if needed
      if (dp[i][0] > maxLength) {
        maxLength = dp[i][0];
        startIndex = i;
      }
    }

    // Initialize the subset array list
    ArrayList<Integer> subset = new ArrayList<>();

    // Fill the subset
    while (startIndex != -1) {
      subset.add(nums[startIndex]);
      startIndex = dp[startIndex][1];
    }

    // Return the subset
    return subset;
  }
}

public class _368_Largest_Divisible_Subset {
  // Main method to test largestDivisibleSubset
  public static void main(String[] args) {
    int[] nums = new int[] { 1, 4, 1, 5, 7, 3, 6, 1, 9, 9, 3 };

    ArrayList<Integer> result = new Solution().largestDivisibleSubset(nums);

    System.out.println("The largest subset is : " + result);
  }
}