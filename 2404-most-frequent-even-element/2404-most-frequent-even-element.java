class Solution {
    public int mostFrequentEven(int[] nums) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int num:nums){
            if(num%2==0){
                hm.put(num,hm.getOrDefault(num,0)+1);
            }
        }
        int res=-1;
        int max=Integer.MIN_VALUE;
        for(Map.Entry<Integer,Integer>e:hm.entrySet()){
            int key=e.getKey();
            int val=e.getValue();
            if(max<val){
                max=val;
                res=key;
            }else if(max==val && res>key){
                res=key;
            }
        }
        return res;
    }
}