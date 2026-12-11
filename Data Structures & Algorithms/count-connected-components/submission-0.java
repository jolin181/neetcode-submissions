class Solution {
    public int countComponents(int n, int[][] edges) {
        boolean[]vis=new boolean[n];

        List<List<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int []egde:edges){
            int u=egde[0];
            int v=egde[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int count=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                vis[i]=true;
                count++;
                Queue<Integer> q=new LinkedList<>();
                q.add(i);

                while(!q.isEmpty()){
                    int size=q.size();

                    for(int s=0;s<size;s++){
                        int cur=q.poll();

                        for(int nei:adj.get(cur)){
                            if(!vis[nei]){
                                vis[nei]=true;
                                q.add(nei);
                            }

                        }
                    }
                }
            }
        }
        return count++;
    }
}
