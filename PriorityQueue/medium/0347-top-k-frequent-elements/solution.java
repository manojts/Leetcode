class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for(int i:nums){
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        PriorityQueue<Integer> queue = new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));
        for(int i:map.keySet()){
            queue.add(i);
            if(queue.size() > k){
                queue.poll();
            }
        }
        int[] result = new int[k];
        k--;
        while(queue.size()>0){
            result[k] = queue.poll();
            k--;
        }
        return result;
    }
}