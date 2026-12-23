class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        int n=nums.length;
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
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
        find(ind+1,nums,target-nums[ind],ans,cur,n);
        cur.remove(cur.size()-1);
        while(ind+1<n&&nums[ind]==nums[ind+1]){
            ind++;
        }
        find(ind+1,nums,target,ans,cur,n);
        
       
    }
}
