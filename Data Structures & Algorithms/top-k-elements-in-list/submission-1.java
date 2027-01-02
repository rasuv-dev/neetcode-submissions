class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       
       //count the frequency of numbers
       Map<Integer,Integer> count = new HashMap<>();

       for(int num:nums){
        count.put(num,count.getOrDefault(num,0)+1);
       }

       //create a prority queue
       PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)->a[0]-b[0]);

       //add the frequency and number into heap
       for(Map.Entry<Integer,Integer> entry:count.entrySet()){
            heap.offer(
                new int[]{entry.getValue(),
                entry.getKey()}
            );

            if(heap.size() > k){
                heap.poll();
            }
       }

       int[] result = new int[k];

       for(int i=0;i<k;i++){
        result[i]=heap.poll()[1];
       }

        return result;

    }
}
