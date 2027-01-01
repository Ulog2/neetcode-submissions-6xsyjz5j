class Solution {
    public List<List<Integer>> result=new ArrayList<>();
    public List<List<Integer>> threeSum(int[] nums) {     
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<n-2;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
             int n1=-nums[i];
           twoSum(nums,n1,i+1,n-1);        
        }
         return result ;
    }
   private void twoSum(int[] nums,int target,int i,int j){
        while(i<j){
            if(nums[i]+nums[j] < target) i++;
            else if(nums[i]+nums[j]> target) j--;
           else { 
           result.add(Arrays.asList(-target,nums[i],nums[j]));
            while(i<j && nums[i]==nums[i+1]) i++;
            while(i<j && nums[j]==nums[j-1]) j--; i++;j--;}          
        }
    }
}