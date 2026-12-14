class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if(n==0){
            return true;
        }
        int m=flowerbed.length;
        for(int i=0;i<m;i++){
            if(flowerbed[i]==0){
                boolean l=(i==0) || (flowerbed[i-1]==0);
                boolean r=(i==m-1) || (flowerbed[i+1]==0);
                if(l && r){
                    n--;
                    flowerbed[i]=1;
                    if(n<=0){
                        return true;
                    }
                }
            }
        }
        return n<=0;
    }
}
