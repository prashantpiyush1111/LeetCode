class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        for (int num : nums) total += num;
        long left = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long right = total - left;
            long avg1 = left / (i + 1);
            long avg2 = (i == n - 1) ? 0 : right / (n - i - 1);
            long diff = Math.abs(avg1 - avg2);
            if (diff < min) {
                min = diff;
                ans = i;
            }
        }
        return ans;
    }
}