class Solution {
    public void solve(char[][] board) {
        boolean [][] result = new boolean[board.length][board[0].length];

        for(int i=0;i<board.length;i++){
            for(int j = 0;j<board[0].length;j++){
                if(i==0||j==0||i==board.length-1||j==board[0].length-1){
                    dfs(board,i,j,result);
                }
            }
        }

        for(int i=0;i<board.length;i++){
            for(int j = 0;j<board[0].length;j++){
                board[i][j] = result[i][j] ? 'O' : 'X';
            }
        }
    }

    public void dfs(char[][]board,int row,int col, boolean[][]visited){

        if (board[row][col] != 'O' || visited[row][col]) return;
        
        board[row][col] = 'X';

        visited[row][col] = true;

        if(row>0 && board[row-1][col]=='O') dfs(board,row-1,col,visited);
        if(col>0 && board[row][col-1]=='O') dfs(board,row,col-1,visited);
        if(row<board.length-1 && board[row+1][col]=='O') dfs(board,row+1,col,visited);
        if(col<board[0].length-1 && board[row][col+1]=='O') dfs(board,row,col+1,visited);


    }
}
