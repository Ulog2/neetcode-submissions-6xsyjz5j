class Solution {
    public int[] twoSum(int[] numbers, int target) {
        //using bSearch as elemts are in increasingorder
        int i=0,end=numbers.length-1;
        
        while(i<end){
            if(numbers[i]+numbers[end]==target) return new int[] {i+1,end+1};
            else if(numbers[i]+numbers[end]<target){
                i++;
                }
            else if(numbers[i]+numbers[end]>target){               
                end--;
                }
        }
        // with O(n) time and O(1) space
        return new int[0];
    }
}
