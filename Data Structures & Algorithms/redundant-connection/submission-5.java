class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();

        int n = edges.length;

for (int i = 0; i <= n; i++) {
    graph.add(new ArrayList<>());
}
        
        for( int [] pair : edges){
            boolean [] visited = new boolean [edges.length+1];
            if(dfs(pair[0],pair[1],graph,visited)){
                return pair;
            }else{
                graph.get(pair[0]).add(pair[1]);
                graph.get(pair[1]).add(pair[0]);
            }
        }

        return new int[0];
    }

    public boolean dfs(
        int current,
        int target,
        List<List<Integer>> graph,
        boolean[] visited
    ) {
        if (current == target) return true;

        visited[current] = true;

        for (int neighbour : graph.get(current)) {
            if (!visited[neighbour] &&
                dfs(neighbour, target, graph, visited)) {
                return true;
            }
        }

        return false;
    }
}


