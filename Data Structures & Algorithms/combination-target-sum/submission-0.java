class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        int n=nums.length;
        List<List<Integer>> ans=new ArrayList<>();

        find(0,nums,target,ans,new ArrayList<>(),n);
        return ans;

    }
    private void find(int ind,int[]nums,int target,List<List<Integer>> ans,List<Integer>cur,int n){
        if(target==0){
            ans.add(new ArrayList<>(cur));
            return;
        }
        if(ind==n||target<0){
            return ;
        }
        cur.add(nums[ind]);
        find(ind,nums,target-nums[ind],ans,cur,n);
        cur.remove(cur.size()-1);
        find(ind+1,nums,target,ans,cur,n);
    }
}
