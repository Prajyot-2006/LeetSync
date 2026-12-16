class Solution {
    public int[] nextGreaterElements(int[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--) {
            st.push(arr[i]);
        }
        ArrayList<Integer> send = new ArrayList<>();
        for(int i=n-1;i>=0;i--){
            int store = arr[i];
            if(arr[i]<st.peek()){
                send.add(st.peek());
                st.push(store);
            }
            else {
                while(st.size()>0 && store>=st.peek()){
                    st.pop();
                }
                if(st.isEmpty()==false) {
                    send.add(st.peek());
                    st.push(store);
                }
                else {
                    st.push(store);
                    send.add(-1);
                }
            }
        }    
        Collections.reverse(send);
        int ans[] = new int[send.size()];
        for(int i=0;i<ans.length;i++) {
            ans[i] = send.get(i);
        }
        return ans;
    }
}