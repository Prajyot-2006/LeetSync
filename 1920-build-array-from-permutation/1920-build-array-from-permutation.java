class Solution {
    public int[] buildArray(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n];
        for(int i=0;i<n;i++) {
            if(i>=0 && i<n) {
                ans[i] = nums[nums[i]];
            }
        }
        return ans;
    }
}