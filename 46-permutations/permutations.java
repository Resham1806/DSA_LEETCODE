class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        boolean[] used =new boolean[nums.length];
        solve(nums,0,new ArrayList<>(),result,used);
        return result;


    }
    public void solve(int[] nums, int index, List<Integer> current, List<List<Integer>> result, boolean[] used){
        if(index==nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]==true){
                continue;
            }
            current.add(nums[i]);
            used[i]=true;
            solve(nums,index+1,current,result,used);
            current.remove(current.size()-1);
            used[i]=false;
        }
    }
}