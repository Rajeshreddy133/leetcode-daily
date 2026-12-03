class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int left=0,right=n-1;
        int ans=-1;
        while(left<right){
            int diff=right-left;
            int ht=Math.min(height[left],height[right]);
            int water=diff*ht;
            if(water>ans){
                ans=water;
            }
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return ans;
    }
}