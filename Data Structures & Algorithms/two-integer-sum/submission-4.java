class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            int matchingPair = target - nums[i];
            
            if (map.get(matchingPair) != null) {
                int firstIndex = map.get(matchingPair);
               return new int[]{firstIndex, i}; 
            }

            map.put(nums[i], i);
        }

        return null;
    }
}
