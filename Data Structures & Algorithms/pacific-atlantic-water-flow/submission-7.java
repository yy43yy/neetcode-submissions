class Solution {
    
   
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean [][] pacific = new boolean[heights.length][heights[0].length];
        boolean [][] atlantic = new boolean[heights.length][heights[0].length];

        for(int i =0; i<heights.length;i++){
            for(int j = 0; j<heights[0].length;j++){
                if(i==0 || j == 0) dfs(heights,i,j,pacific);

                if(i==heights.length-1 || j==heights[0].length-1) dfs(heights,i,j,atlantic);
            }
        }

        List<List<Integer>> result = new ArrayList<>();

        for(int i = 0; i < heights.length; i++) {
            for(int j = 0; j < heights[0].length; j++) {

                if(pacific[i][j] && atlantic[i][j]){
                    result.add(new ArrayList<>(Arrays.asList(i,j)));
                }

            }
        }

        return result;

        
    }

    public void dfs(int [][] heights, int row, int col,boolean[][]visited){
        if(visited[row][col]) return;

        visited[row][col] = true;

        int curr = heights[row][col];

        if(row>0 && heights[row-1][col]>= curr) dfs(heights,row-1,col,visited);
        if(col>0 && heights[row][col-1]>= curr) dfs(heights,row,col-1,visited);
        if(row+1<heights.length && heights[row+1][col]>= curr) dfs(heights,row+1,col,visited);
        if(col+1<heights[0].length && heights[row][col+1]>= curr) dfs(heights,row,col+1,visited);



    }
}
