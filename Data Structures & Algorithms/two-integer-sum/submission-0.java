class Solution {
    public int[] twoSum(int[] nums, int target) {
        //length
        int n = nums.length;

        //map to store visited elements
        HashMap<Integer,Integer> visited = new HashMap<>();

        for(int i=0;i<n;i++){
            int requiredNum = target - nums[i];
            if(visited.containsKey(requiredNum)){
                return new int[]{visited.get(requiredNum),i};
            }
            visited.put(nums[i],i);
        }

        return new int[]{-1,-1};
    }
}
