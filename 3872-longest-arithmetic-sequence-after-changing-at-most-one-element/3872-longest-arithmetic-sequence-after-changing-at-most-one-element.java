class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] L = new int[n];
        int[] R = new int[n];

        // L[i]: longest arithmetic subarray ending at i
        L[0] = 1;
        L[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                L[i] = L[i - 1] + 1;
            } else {
                L[i] = 2;
            }
        }

        // R[i]: longest arithmetic subarray starting at i
        R[n - 1] = 1;
        R[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                R[i] = R[i + 1] + 1;
            } else {
                R[i] = 2;
            }
        }

        int ans = 0;

        // Case 1 & 2: No change, or extend only left / only right by changing nums[i]
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, L[i]);
            if (i > 0) {
                ans = Math.max(ans, L[i - 1] + 1);
            }
            if (i < n - 1) {
                ans = Math.max(ans, R[i + 1] + 1);
            }
        }

        // Case 3: Replace nums[i] to bridge nums[i - 1] and nums[i + 1]
        for (int i = 1; i < n - 1; i++) {
            int diff = nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                int d = diff / 2;
                int leftLen = (i >= 2 && nums[i - 1] - nums[i - 2] == d) ? L[i - 1] : 1;
                int rightLen = (i <= n - 3 && nums[i + 2] - nums[i + 1] == d) ? R[i + 1] : 1;
                ans = Math.max(ans, leftLen + 1 + rightLen);
            }
        }

        return ans;
    }
}