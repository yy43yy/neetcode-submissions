class Solution {
    public int orangesRotting(int[][] grid) {
        
        Deque<int[]> queue = new ArrayDeque<>();
        int freshCount =0;
        for(int i =0; i<grid.length;i++){
            for(int j = 0; j<grid[0].length;j++){
                if(grid[i][j]==2) queue.offer(new int[]{i,j});else if(grid[i][j]==1){
                freshCount++;
            }
            }
        }
        if (freshCount == 0) return 0;
        int result = -1;
        while(!queue.isEmpty()){
            int size = queue.size();

            for(int k =0; k<size;k++){
                int[] cord = queue.pop();
                int x = cord[0];
                int y = cord[1];

                if(x-1>=0 && grid[x-1][y]==1){
                    grid[x-1][y] =2;
                    freshCount--;
                    queue.offer(new int[]{x-1,y});
                }
                if(y-1>=0 && grid[x][y-1]==1){
                    grid[x][y-1] =2;
                    freshCount--;
                    queue.offer(new int[]{x,y-1});
                }
                if(x+1<grid.length && grid[x+1][y]==1){
                    grid[x+1][y] =2;
                    freshCount--;
                    queue.offer(new int[]{x+1,y});
                }
                if(y+1< grid[0].length && grid[x][y+1]==1){
                    grid[x][y+1] =2;
                    freshCount--;
                    queue.offer(new int[]{x,y+1});
                }
                
            }

            result++;
        }
        

        if(freshCount != 0) return -1;
        return result;
    }
}
