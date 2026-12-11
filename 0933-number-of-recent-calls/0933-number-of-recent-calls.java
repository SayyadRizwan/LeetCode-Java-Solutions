class RecentCounter {
           List<Integer> list;
    public RecentCounter() {
     list   = new ArrayList<>();

    }
    
    public int ping(int t) {
        int count=0;
        list.add(t);
      for(int i=0;i<list.size();i++){
        int start = list.get(i);
   if(start>=t-3000 && t>=start)count++;

      }

      return count;
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */