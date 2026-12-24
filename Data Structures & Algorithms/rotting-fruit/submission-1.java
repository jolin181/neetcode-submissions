class Solution {
    public int orangesRotting(int[][] grid) {
        int ans=0;
        int count=0;

        int[]dx={0,1,0,-1,0};

        Queue<int[]> q=new LinkedList<>();

        int r=grid.length;
        int c=grid[0].length;
        boolean[][]vis=new boolean[r][c];

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                    vis[i][j]=true;
                }
                if(grid[i][j]==1){
                    count++;
                }
            }
        }
        if(count==0){
            return 0;
        }

        while(!q.isEmpty()){
            int size=q.size();
            ans++;
            for(int s=0;s<size;s++){
                int cur[]=q.poll();
                for(int k=0;k<4;k++){
                    int x=cur[0]+dx[k];
                    int y=cur[1]+dx[k+1];

                    if(x>=0&&x<r&&y>=0&&y<c&&grid[x][y]==1&&!vis[x][y]){
                        count--;
                        vis[x][y]=true;
                        q.add(new int[]{x,y});
                    }
                }
            }
        }
        return count==0?ans-1:-1;
    }
}
