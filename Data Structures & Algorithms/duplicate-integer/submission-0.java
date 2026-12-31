class Solution {
    public boolean hasDuplicate(int[] nums) {
        //map to store seen element
        HashSet<Integer> seen = new HashSet<>();

        for(int num:nums){
            if(seen.contains(num)){
                return true;
            }

            seen.add(num);
        }

        return false;
    }
}