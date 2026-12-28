class Solution {
    public int[] findRedundantConnection(int[][] edges) {

        int [] parent = new int [edges.length + 1];
        
        for(int i = 1; i<= edges.length; i++ ){
                parent[i] = i;
        }
        for(int pair[] : edges){
            
           int rootA = find(pair[0], parent);
            int rootB = find(pair[1], parent);

                if (rootA == rootB) {
        return pair;
    }

        parent[rootB] = rootA;
    }
    return new int[0];
    }
    public int find(int node, int[] parent){
        if(node == parent[node]) return node;
    
        else return find(parent[node],  parent);
        
    }
    }
