class Solution {
    public int maxArea(int[] heights) {
        int left=0,right=heights.length-1,currentArea=0,maxArea=0;
        while(left<right){
            currentArea=Math.min(heights[left],heights[right])*(right-left);//Math.min(heights[left],heights[right]) is length & right-left is width;
            maxArea=Math.max(maxArea,currentArea);
            if(heights[left]<heights[right]) left++;
            else right--;
        }
        return maxArea;
    }
}//TC O(N) SC O(1)
