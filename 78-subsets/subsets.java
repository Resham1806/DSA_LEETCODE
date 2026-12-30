class Solution {

    public List<List<Integer>> subsets(int[] num) {
        List<List<Integer>> result=new ArrayList<>();
        solve(num,0,new ArrayList<>(),result);
        return result;
    }
    public void solve(int num[], int index, List<Integer> current, List<List<Integer>> result){
        if(index==num.length){
            result.add(new ArrayList<>(current));
                return;
            }
            solve(num,index+1,current,result);
            current.add(num[index]);
            solve(num,index+1,current,result);
            current.remove(current.size()-1);
 
    }
}
