class Solution {
    public boolean validTree(int n, int[][] edges) {

        List<List<Integer>> graph = new ArrayList<>();

        for(int i =0 ; i<n; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] pair: edges){
            graph.get(pair[0]).add(pair[1]);
            graph.get(pair[1]).add(pair[0]);
        }

        boolean [] visited = new boolean [n];

       if(!dfs(0,-1,graph,visited)) return false;

       for(boolean checked: visited){
        if(!checked) return false;
       }

       return true;
    }

    public boolean dfs(int node, int parent , List<List<Integer>> graph, boolean [] visited){
        
        visited[node] = true;

        for(int neighbour: graph.get(node)){
            if(neighbour == parent) continue;
            if(visited[neighbour]) return false;
            if(!dfs(neighbour,node,graph,visited)) return false;
        }

        return true;
    }
}
