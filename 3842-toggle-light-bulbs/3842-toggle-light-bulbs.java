class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i=0;i<bulbs.size();i++) {
            int bulb = bulbs.get(i);
            if(map.containsKey(bulb)) {
                map.put(bulb , map.get(bulb)+1);
            }
            else {
                map.put(bulb , 1);
            }
        }
        ArrayList<Integer> arr = new ArrayList<>();
        for(int key : map.keySet()) {
            if(map.get(key)%2!=0) {
                arr.add(key);
            }
        }
        Collections.sort(arr);
        return arr;
    }
}
