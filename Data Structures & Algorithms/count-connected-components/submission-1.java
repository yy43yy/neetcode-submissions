class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        for(int i = 0 ; i<n ; i++){
            graph.add(new ArrayList<>());
        }


        for(int[] pair : edges){
            graph.get(pair[0]).add(pair[1]);
            graph.get(pair[1]).add(pair[0]);
        }

        boolean [] visited = new boolean[n];
        int result = 0;
        for(int i = 0; i< n; i++){
            if(!visited[i]){
                dfs(i,graph,visited);
                result++;
            }
        }

        return result;


    }

    public void dfs(int node, List<List<Integer>>graph, boolean[] visited){
        if(visited[node]) return;

        visited[node] = true; 

        for(int neighbour: graph.get(node)){
            dfs(neighbour,graph, visited);
        }
        
        return;

    }
}

