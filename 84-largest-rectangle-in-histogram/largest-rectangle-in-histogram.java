class Solution {
    public int largestRectangleArea(int[] arr) {
        
        int n = arr.length;

        // Stores indices of previous smaller elements
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[i]<=arr[st.peek()]) {
                st.pop();
            }

            if(st.isEmpty()){
                ans.add(-1);
            } 
            else{
                ans.add(st.peek());
            }

            st.push(i);
        }

        System.out.println(ans);

        Stack<Integer> st1 = new Stack<>();
        ArrayList<Integer> ans1 = new ArrayList<>();
        st1.push(n-1);
        ans1.add(n);
        for(int i=n-2;i>=0;i--) {
            if(arr[i]>arr[st1.peek()]){
                ans1.add(st1.peek());
                st1.push(i);
            }
            else {
                while(st1.size()>0 && arr[i]<=arr[st1.peek()]) {
                    st1.pop();
                }
                if(st1.size()==0) {
                    ans1.add(n);
                    st1.push(i);
                }
                else {
                    ans1.add(st1.peek());
                    st1.push(i);
                }
            }
        }
        Collections.reverse(ans1);
        System.out.println(ans1);
        int max = -10101010;

        for(int i=0;i<n;i++) {
            int width = ans1.get(i)-ans.get(i)-1;
            int area = arr[i] * width;
            if(area>max) {
                max = area;
            }
        }
        return max;
    }
}