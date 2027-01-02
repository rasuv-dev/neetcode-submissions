class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        //length of strs
        int n = strs.length;

        //map to group the anagrams
        Map<String,List> map = new HashMap<>();

        for(String str:strs){

            String key = findkey(str);

            if(map.containsKey(key)){
                map.get(key).add(str);
            }else{
                List<String> group = new ArrayList<>();
                group.add(str);
                map.put(key,group);
            }
        }
        
        List<List<String>> result = new ArrayList<>();
        for(List<String> group:map.values()){
            result.add(group);
        }
        return result;
    }

    public static String findkey(String str){
        int[] freq = new int[26];

        for(int i=0;i<freq.length;i++){
            freq[i]=0;
        }

        for(Character c : str.toCharArray()){
            freq[c-'a']++;
        }

        return Arrays.toString(freq);
    }

    
}
