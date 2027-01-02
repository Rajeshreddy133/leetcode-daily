class Solution {
    int max(int nums[]){
        int max=Integer.MIN_VALUE;
        for(int num:nums){
            if(max<num){
                max=num;
            }
        }
        return max;
    }

    int sum(int nums[],int val){
        int s=0;
        for(int num:nums){
            s+=(num+val-1)/val;
        }
        return s;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low=1;
        int high=max(nums);
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(sum(nums,mid)<=threshold){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
}