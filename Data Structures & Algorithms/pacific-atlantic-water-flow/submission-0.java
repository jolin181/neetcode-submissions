class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int r=heights.length;
        int c=heights[0].length;

        boolean[][]pac=new boolean[r][c];
        boolean[][]alt=new boolean[r][c];

        for(int i=0;i<r;i++){
            dfs(heights,pac,i,0,r,c);
            dfs(heights,alt,i,c-1,r,c);
        }

        for(int j=0;j<c;j++){
            dfs(heights,pac,0,j,r,c);
            dfs(heights,alt,r-1,j,r,c);
        }
        
        List<List<Integer>> ans=new ArrayList<>();

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(pac[i][j]&&alt[i][j]){
                   ans.add(Arrays.asList(i, j));            
                }
            }
        }
      return ans;
    }
    private void dfs(int[][]heights,boolean[][]vis,int i,int j,int r,int c){
        int[]dx={0,1,0,-1,0};
         
         vis[i][j]=true;

         for(int k=0;k<4;k++){
            int x=i+dx[k];
            int y=j+dx[k+1];

            if(x>=0&&x<r&&y>=0&&y<c&&!vis[x][y]&&heights[x][y]>=heights[i][j]){
                dfs(heights,vis,x,y,r,c);
            }
         }


    }
    }
