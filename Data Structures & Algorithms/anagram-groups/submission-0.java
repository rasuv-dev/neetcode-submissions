class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n = strs.length;
        List<List<String>> groups = new ArrayList<>();
        boolean[] added = new boolean[n];
        //pick first string
        for(int i=0;i<strs.length;i++){
            if(added[i])
            continue;
            List<String> group = new ArrayList<>();
            //take the sorted version of
            char[] sorted1 = strs[i].toCharArray();
            group.add(strs[i]);
            Arrays.sort(sorted1);

            for(int j=i+1;j<strs.length;j++){
                
                char[] sorted2 = strs[j].toCharArray();
                Arrays.sort(sorted2);

                if(Arrays.equals(sorted1,sorted2)){
                    added[j]=true;
                    group.add(strs[j]);
                }
            }

            groups.add(group);
        }

        return groups;
    }
}
