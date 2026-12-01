class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        int result[] = {0, 0};
        for(int i=0;i<nums.length;i++){
            if(map.get(target - nums[i]) != null){
                result[0] = i;
                result[1] = map.get(target - nums[i]);
                return result;
            }
            else{
                map.put(nums[i], i);
            }
        }
        return result;
        
    }
}