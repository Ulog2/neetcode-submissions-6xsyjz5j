class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=2*nums.length;
        int[] numsLarge=new int[n];
        for(int i=0;i<nums.length;i++) numsLarge[i]=numsLarge[nums.length+i]=nums[i];
        return numsLarge;
        //O(n) time and O(n) 
    }
}