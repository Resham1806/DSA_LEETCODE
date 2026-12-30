class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m=heights.length; int n=heights[0].length;

        boolean[][] pec=new boolean[m][n];
        boolean[][] atl=new boolean[m][n];

        for(int i=0;i<m;i++){
            dfs(heights,pec,i,0,0);
            dfs(heights,atl,i,n-1,0);
        }

        for(int j=0;j<n;j++){
            dfs(heights,pec,0,j,0);
            dfs(heights,atl,m-1,j,0);
        }

        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(pec[i][j] && atl[i][j]){
                    res.add(Arrays.asList(i,j));
                }
            }
        }
        return res;
 
    }

    public void dfs(int[][] heights, boolean[][] seen, int i,int j, int prev){
        if(i<0 || j<0 || i>=heights.length || j>=heights[0].length || seen[i][j] || heights[i][j]<prev){
            return;
        }

        seen[i][j]=true;

        dfs(heights,seen,i+1,j,heights[i][j]);
        dfs(heights,seen,i-1,j,heights[i][j]);
        dfs(heights,seen,i,j+1,heights[i][j]);
        dfs(heights,seen,i,j-1,heights[i][j]);


    }
}
