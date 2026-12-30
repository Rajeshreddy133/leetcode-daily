class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer>hm=new LinkedHashMap<>();
        for(String ch:arr){
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        int cnt=0;
        String res="";
        for(Map.Entry<String,Integer>e:hm.entrySet()){
            String key=e.getKey();
            int val=e.getValue();
            if(val==1){
                cnt++;
            }
            if(cnt==k){
                res=key;
                break;
            }
        }
        return res;
    }
}