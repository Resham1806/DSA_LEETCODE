class Solution {
    public int maxProduct(int[] nums) {
        int maxpod=nums[0];
        int minpod=nums[0];
        int ans=nums[0];
        for(int i=1;i<nums.length;i++){
            int curr=nums[i];
            int temppod=maxpod;
            maxpod=Math.max(curr,Math.max(curr * maxpod,curr*minpod));

             minpod=Math.min(curr,Math.min(curr * temppod,curr*minpod));

             ans=Math.max(ans,maxpod);

        }
        return ans;
 
    }
}
