class RecentCounter {

    public RecentCounter() {
        
    }
    
    public int ping(int t) {
        int a = t - 3000;
        q.add(t);
        while(q.size()>0 && q.peek()<a) {
            q.poll();
        }
        return q.size();

    }
    Queue<Integer> q = new LinkedList<>();
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */