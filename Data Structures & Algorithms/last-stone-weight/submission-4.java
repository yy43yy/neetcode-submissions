class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone: stones){
            pq.add(stone);
        }

        while(pq.size()>=2){
            int s1 = pq.poll();
            int s2 = pq.poll();
            int remaining = s1-s2;
            if(remaining!=0){
                pq.add(remaining);
            }
        }

        if(pq.isEmpty()) return 0;
        return pq.poll();
    }
}
