class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>>res=new ArrayList<>();
        List<Integer>list=new ArrayList<>();
        Arrays.sort(nums);
        bt(nums,0,list,res);
        return res;
    }
    void bt(int nums[],int idx,List<Integer>list,List<List<Integer>>res){
        if(idx==nums.length){
            if(!res.contains(list)){
                res.add(new ArrayList<>(list));
            }
            return;
        }
        list.add(nums[idx]);
        bt(nums,idx+1,list,res);
        list.remove(list.size()-1);
        bt(nums,idx+1,list,res);
    }
}