class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long sum = 0;
        long maxArea = 0;
        int count = 0;
        int[] freq = new int[100001];

        for (int i = 0; i < k; i++) {
            sum += nums[i];
            freq[nums[i]]++;
            if (freq[nums[i]] == 1) count++;
        }

        if (count == k) maxArea = sum;

        for (int j = k; j < n; j++) {
            sum += nums[j];
            sum -= nums[j-k];

            freq[nums[j-k]]--;
            if (freq[nums[j-k]] == 0) count--;

            freq[nums[j]]++;
            if (freq[nums[j]] == 1) count++;

            if (count == k) {
                maxArea = Math.max(maxArea, sum);
            }
        }

        return maxArea;
    }
}
