class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int sum = 0;
        int presum = 0;
        
        for (int i : nums) {
            sum += i;
        }

        for (int i = 0; i < n; i++) {
            sum -= nums[i];

            if (sum == presum) {
                return i;
            }

            presum += nums[i];
        }

        return -1;
    }
}