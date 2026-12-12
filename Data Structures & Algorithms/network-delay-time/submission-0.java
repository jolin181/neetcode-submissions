class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj=new ArrayList<>();

        for(int i=0;i<=n;i++){
            adj.add(new ArrayList<>());
        }

        for(int []edge:times){
            int u=edge[0];
            int v=edge[1];
            int t=edge[2];
            adj.get(u).add(new int[]{t,v});
        }

        int[]dis=new int[n+1];
        Arrays.fill(dis,Integer.MAX_VALUE);
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->(a[0]-b[0]));

        pq.add(new int[]{0,k});
        dis[k]=0;

        while(!pq.isEmpty()){
            int size=pq.size();

            for(int s=0;s<size;s++){
                int []cur=pq.poll();
                int node=cur[1];
                int time=cur[0];

                for(int []nei:adj.get(node)){
                     int rtime=nei[0];
                     int dest=nei[1];
                     if(time+rtime<dis[dest]){
                        dis[dest]=time+rtime;
                        pq.add(new int[]{time+rtime,dest});
                     }

                }
            }
        }
        int max=0;
        for(int i=1;i<=n;i++){
            max=Math.max(max,dis[i]);
        }
      return max==Integer.MAX_VALUE?-1:max;
    }
}
