class Solution {
    private boolean result = false;
    public boolean exist(char[][] board, String word) {
        List<Character>path = new ArrayList<>();
        HashMap<Pair<Integer,Integer>,Integer> visited = new HashMap<>();

        for(int y = 0; y < board.length; y++){
            for(int x = 0; x < board[0].length; x++){
            backtrack(0, new Pair<>(x,y), word, path, visited, board);
            if(result) return true;
    }
}
        return result;
    }

    public void backtrack(int index, Pair<Integer,Integer> cord, String word, List<Character>path, HashMap<Pair<Integer,Integer>,Integer> visited,char[][] board){

        int x = cord.getKey();
        int y = cord.getValue();
        if(word.length()==path.size()) result = true;
        if(x<0 || x>=board[0].length) return;
        if(y<0 || y>=board.length) return;
        
        if(index>=word.length()) return;

        if(visited.containsKey(cord)) return;
        

        if(board[y][x] == word.charAt(index)){
            path.add(word.charAt(index));
            visited.put(cord,1);
            backtrack(index+1,new Pair<>(x+1,y),word,path,visited,board);
            backtrack(index+1,new Pair<>(x-1,y),word,path,visited,board);
            backtrack(index+1,new Pair<>(x,y-1),word,path,visited,board);
            backtrack(index+1,new Pair<>(x,y+1),word,path,visited,board);
            
            visited.remove(cord);
            path.remove(path.size()-1);

        }


    }
}
