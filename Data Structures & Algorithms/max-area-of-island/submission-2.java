class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int result = 0;
        for(int i = 0;i<grid.length;i++){
            for(int j = 0; j<grid[0].length;j++){
                if(grid[i][j]==1){
                    result=Math.max(result,dfs(grid, j , i ));
                }
            }
        }
        return result;
    }

    public int dfs(int [][] grid, int col, int row){
        int cols = grid[0].length;
        int rows = grid.length;

        if(col>= cols || col< 0 || row >= rows || row < 0) return 0;

        if(grid[row][col] == 0) {
            return 0;
        }else{
            grid[row][col] = 0;

            return dfs(grid,col+1,row)+dfs(grid,col,row+1)+dfs(grid,col-1,row)+ dfs(grid,col,row-1)+1;
            
    
           
            
        }

        
    }
}
