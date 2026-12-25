class Solution {

    public int[] intersect(int[] nums1, int[] nums2) {

        ArrayList<Integer> arr = new ArrayList<>();
        HashMap<Integer , Integer> h1 = new HashMap<>();
        HashMap<Integer , Integer> h2 = new HashMap<>();
        for(int i=0;i<nums1.length;i++) {
            int num = nums1[i];
            if(h1.containsKey(num)) {
                h1.put(num , h1.get(num)+1);
            }
            else {
                h1.put(num , 1);
            }
        }
        for(int i=0;i<nums2.length;i++) {
            int num = nums2[i];
            if(h2.containsKey(num)) {
                h2.put(num , h2.get(num)+1);
            }
            else {
                h2.put(num , 1);
            }
        }
        for(int key : h1.keySet()) {
            for(int key1 : h2.keySet()){
                if(key==key1) {
                    int a = h1.get(key);
                    int b = h2.get(key1);
                    if(a==b) {
                        for(int i=1;i<=a;i++) {
                            arr.add(key);
                        }
                    }
                    if(a<b) {
                        for(int i=1;i<=a;i++) {
                            arr.add(key);
                        }    
                    }
                    if(a>b) {
                        for(int i=1;i<=b;i++) {
                            arr.add(key1);
                        }
                    }
                }
            }
        }
        int ans[] = new int[arr.size()];
        for(int i=0;i<ans.length;i++) {
            ans[i] = arr.get(i);
        }
        return ans;

    }
}