class Solution {
    public int[] nextGreaterElement(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<n1;i++) {
            int store = arr1[i];
            for(int j=0;j<n2;j++) {
                if(arr2[j]==store) {
                    int idx = j;
                    int temp = -1;
                    while(idx<n2) {
                        if(arr2[idx]>store) {
                            temp = arr2[idx];
                            arr.add(temp);
                            break;
                        }
                        idx++;
                    }
                    if(idx>=n2 && temp==-1) {
                        arr.add(temp);
                        idx = -1;
                    }
                }
            }
        }  
        int send[] = new int[arr.size()];
        for(int i=0;i<arr.size();i++) {
            send[i] = arr.get(i);
        }
        return send;
    }
}