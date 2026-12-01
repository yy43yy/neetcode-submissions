class KthLargest {
    private int size;
    private PriorityQueue<Integer>  pq = new PriorityQueue<>();
    public KthLargest(int k, int[] nums) {
        this.size = k;
        for(int num:nums){
            if(pq.size()>=k){
                if(pq.peek()<num){
                    pq.poll();
                    pq.add(num);
                }
            }else{
                pq.add(num);
            }
        }
        
    }
    
    public int add(int val) {
        int result=0;
        if(pq.size()>=size){
                if(pq.peek()<val){
                    pq.poll();
                    pq.add(val);
                    
                }
            }else{
                pq.add(val);
            }

        return pq.peek();
    }
}
