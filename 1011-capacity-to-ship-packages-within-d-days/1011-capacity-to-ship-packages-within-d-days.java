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

    int sum(int nums[]){
        int s=0;
        for(int num:nums){
            s+=num;
        }
        return s;
    }

    int isPossible(int nums[],int mid){
        int sum=0,day=1;
        for(int num:nums){
            if(sum+num>mid){
                day+=1;
                sum=num;
            }else{
                sum+=num;
            }
        }
        return day;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low=max(weights);
        int high=sum(weights);
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(isPossible(weights,mid)<=days){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
}