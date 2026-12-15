class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        for(int i=0;i<n;i++){
            boolean l=(i==0) || (nums[i-1]!=nums[i]);
            boolean r=(i==n-1) || (nums[i+1]!=nums[i]);
            if(l&&r){
                return nums[i];
            }
        }
        return -1;
    }
}