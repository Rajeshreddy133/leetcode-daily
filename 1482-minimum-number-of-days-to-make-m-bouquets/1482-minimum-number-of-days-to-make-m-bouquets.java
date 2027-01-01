class Solution {

    int max(int arr[]){
        int max=Integer.MIN_VALUE;
        for(int num:arr){
            if(max<num){
                max=num;
            }
        }
        return max;
    }

    int min(int arr[]){
        int min=Integer.MAX_VALUE;
        for(int num:arr){
            if(min>num){
                min=num;
            }
        }
        return min;
    }

    boolean possible(int arr[],int mid,int m,int k){
        int b=0;
        int cnt=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=mid){
                cnt++;
            }else{
                b+=(cnt/k);
                cnt=0;
            }
        }
        b += (cnt / k); 
        if(b>=m){
            return true;
        }
        return false;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        if((long)(m*k)>bloomDay.length){
            return -1;
        }
        int low=min(bloomDay);
        int high=max(bloomDay);
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
           if(possible(bloomDay,mid,m,k)){
            ans=mid;
            high=mid-1;
           }else{
            low=mid+1;
           }
        }
        return ans;
    }
}