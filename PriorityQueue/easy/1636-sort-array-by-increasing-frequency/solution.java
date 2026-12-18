class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        int index = 0;
        int[] result = new int[nums.length];
        Integer[] array = new Integer[nums.length];
        for(int i:nums){
            map.put(i, map.getOrDefault(i, 0)+1);
            array[index] = i;
            index++;
        }
        Arrays.sort(array, (a,b)->
        {
            if(map.get(a).equals(map.get(b))) return b - a;
            return map.get(a) - map.get(b);
        });
        index = 0;
        for(Integer i: array){
            result[index] = i;
            index++;
        }
        return result;

    }
}