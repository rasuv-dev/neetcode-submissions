class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }

        int[] freqArray = new int[26];

        for(int i=0;i<s.length();i++){
            int sletter = s.charAt(i);
            int tletter = t.charAt(i);
            int sletterIndex = sletter - 'a';
            int tletterIndex = tletter - 'a';


            freqArray[sletterIndex]+=1;
            freqArray[tletterIndex]-=1;
        }

        for(int freq:freqArray){
            if(freq!=0)
                return false;
        }
        return true;
    }
}
