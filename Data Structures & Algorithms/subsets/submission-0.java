class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        int n=nums.length;

        find(0,ans,new ArrayList<>(),n,nums);
        return ans;
    }
    private void find(int ind,List<List<Integer>> ans,List<Integer> cur,int n,int[] nums){
        if(ind==n){
            ans.add(new ArrayList<>(cur));
            return;
        }
        cur.add(nums[ind]);
        find(ind+1,ans,cur,n,nums);
        cur.remove(cur.size()-1);
        find(ind+1,ans,cur,n,nums);
    }
}
