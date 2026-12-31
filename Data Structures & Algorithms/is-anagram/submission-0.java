class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        //convert both string to char array to perform sorting on them
        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();

        //sort both arrays to see is whether they are anagram.
        Arrays.sort(sChars);
        Arrays.sort(tChars);

        //compare both arrays
        for(int i=0;i<s.length();i++){
            if(sChars[i]!=tChars[i])
            return false;
        }

        return true;
    }
}
