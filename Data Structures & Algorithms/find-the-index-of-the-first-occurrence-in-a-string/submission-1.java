class Solution {
    public int strStr(String haystack, String needle) {
        if(needle.isEmpty()) return 0;
        for(int i=0;i+needle.length()<=haystack.length();i++){
            if(haystack.startsWith(needle,i)) return i;
        }
        return -1;
    }//TC O(N*M) SC O(1) 
}