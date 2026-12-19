class Solution {
    public int[] canSeePersonsCount(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();
        st.push(arr[n-1]);
        ans.add(0);
        for(int i=n-2;i>=0;i--) {
            int count = 0;
            if(arr[i]>st.peek()){
                while(st.size()>0 && arr[i]>=st.peek()) {
                    count++;
                    st.pop();
                }
                if(st.size()>0 && arr[i]<st.peek()) {
                    count++;
                }
                st.push(arr[i]);
            }
            else {
                count++;
                st.push(arr[i]);
            }
            ans.add(count);
        }
        Collections.reverse(ans);
        int send[] = new int[ans.size()];
        for(int i=0;i<n;i++) {
            send[i] = ans.get(i);
        }
        return send;
    }
}