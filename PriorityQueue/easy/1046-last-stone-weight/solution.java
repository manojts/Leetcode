class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> queue = new PriorityQueue<Integer>(Collections.reverseOrder());
        for(int i:stones){
            queue.add(i);
        }
        while(queue.size()>1){
            int x = queue.poll();
            int y = queue.poll();
            if(x-y!=0){
                int diff = Math.abs(x-y);
                queue.add(diff);
            }
        }
        return queue.peek() == null ? 0: queue.peek();

    }
}