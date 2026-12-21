class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int arr[] = new int[n+1];
        arr[0] = 0;
        int t = 0;
        for(int i=1;i<arr.length;i++) {
            arr[i] = arr[i-1] + gain[t];
            t++;
        }
        int max = -12020;
        for(int ele : arr) {
            if(ele>max) max = ele;
        }
        return max;
    }
}