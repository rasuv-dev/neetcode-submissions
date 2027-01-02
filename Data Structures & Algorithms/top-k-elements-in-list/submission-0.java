class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //to store the freq of every unique element
        Map<Integer,Integer> count = new HashMap<>();

        //count the frequency of every element
        for(int num:nums){
            count.put(num,count.getOrDefault(num,0)+1);
        }

        //store frequency with its corresponding element
        List<int[]> arr = new ArrayList<>();

        for(Map.Entry<Integer,Integer> entry:count.entrySet()){
                arr.add(new int[]{entry.getValue(),entry.getKey()});
        }

        //sort the frequencies
        arr.sort((a,b) -> a[0] - b[0]);

        //last k frequencies will be largest simply return them

        int[] result = new int[k];
        for(int i=0;i<k;i++){
            result[i] = arr.get(arr.size()-i-1)[1];
        }

        return result;

    }
}
