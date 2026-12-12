class Solution {
    
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> queue = new ArrayDeque<>();

        for(int i = 0; i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                    queue.offer(new int[]{i,j});
                }
            }
        }
        int route = 1;
        while(!queue.isEmpty()){
            
            int size = queue.size();

            for(int k =0; k< size; k++ ){
                int rows = grid.length;
                int cols = grid[0].length;

                int[] cord = queue.poll();
                int row = cord[0];
                int col = cord[1]; 

                
                if(row-1>=0 && grid[row-1][col] ==2147483647) {
                    queue.offer(new int[]{row-1,col});
                    grid[row-1][col] = route;
                }
                if(col-1>=0 && grid[row][col-1] ==2147483647){
                    queue.offer(new int[]{row,col-1});
                    grid[row][col-1] = route;
                }
                if(row+1<rows&& grid[row+1][col] ==2147483647){
                    queue.offer(new int[]{row+1,col});
                    grid[row+1][col] = route;
                } 
                if(col+1<cols&& grid[row][col+1] ==2147483647) {
                    queue.offer(new int[]{row,col+1});
                    grid[row][col+1] = route;
                }
                
                

            }

            route ++;

        }

       


    }


}
