class Solution {
    public int largestRectangleArea(int[] h) {
        int n = h.length;
        int max = -1111;
        for(int i=0;i<n;i++) {
            int count = 0;
            for(int a=i+1;a<n;a++) {
                if(h[a]<h[i]) {
                    break;
                }
                else {
                    count++;
                }
            }
            for(int b=i-1;b>=0;b--) {
                if(h[b]<h[i]) {
                    break;
                }
                else {
                    count++;
                }
            }
            int check = h[i] * (count+1);
            if(check>max) max = check;
        }
        return max;

    }

    public int maximalRectangle(char[][] mat) {
        if(mat.length == 0 || mat[0].length == 0) {
            return 0;
        }
        int rows = mat.length;
        int cols = mat[0].length;

        int arr[][] = new int[rows][cols]; 
        for(int i=0;i<rows;i++) {
            for(int j=0;j<cols;j++) {
                char ch = mat[i][j];
                arr[i][j] = ch - '0';
            }
        }
        for(int i=0;i<cols;i++) {
            for(int j=1;j<rows;j++) {
                if(arr[j][i] == 0) {
                    arr[j][i] = 0;
                }
                else {
                    arr[j][i] = arr[j-1][i] + arr[j][i];
                }               
            }
            System.out.println();
        }

        int ans = -100300303;
        int send[] = new int[cols];
        for(int i=0;i<rows;i++) {
            for(int j=0;j<cols;j++) {
                send[j] = arr[i][j];
            }
            int check = largestRectangleArea(send);
            if(check>ans) {
                ans = check;
            }
            System.out.println();
        }
        return ans;

    }
}