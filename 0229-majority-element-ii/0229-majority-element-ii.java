class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer>hm=new HashMap<>();
        List<Integer>list=new ArrayList<>();
        for(int num:nums){
            hm.put(num,hm.getOrDefault(num,0)+1);
        }
        for(Map.Entry<Integer,Integer>e:hm.entrySet()){
            if(e.getValue()>(n/3)){
                list.add(e.getKey());
            }
        }
        return list;
    }
}