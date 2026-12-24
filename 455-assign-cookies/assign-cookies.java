class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int m = s.length;
        int n = g.length;

        Arrays.sort(g);
        Arrays.sort(s);
        int count = 0;
        int c = 0;
        for(int i=0;i<n;i++) {
            for(int j=c;j<m;j++) {
                if(s[j]>=g[i]) {
                    count++;
                    c++;
                    break;
                }
                else {
                    c++;
                }
            }
        }
        return count;
    }
}