class Solution {
    public int getMaximumGenerated(int n) {
        // make array 
        int nums[] = new int[n+1];
        if(n==0 || n==1) return n; 
        nums[0] = 0;
        nums[1] = 1;
        for(int i=2;i<=n;i++) {
            if(i%2==0) {
                nums[i] = nums[i/2];
            }
            else {  // odd
                nums[i] = nums[i/2] + nums[i/2+1];
            }
        }
        int max = -1010202;
        for(int ele : nums) {
            if(ele>max) max = ele;
        }
        return max;

    }
}