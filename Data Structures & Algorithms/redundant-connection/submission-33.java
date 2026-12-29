class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int parent [] = new int [edges.length+1];
        for(int i = 1; i< edges.length+1 ; i++){
            parent[i] = i;
        }

        for(int [] pair : edges){
            int parent1 = find(pair[0], parent);
            int parent2 = find(pair[1], parent);

            if(parent1 == parent2) return pair;

            parent[parent1] = parent2;


        }
        

        return new int[0];

    }

    public int find(int node, int[] parent){
        if(node == parent[node]) return node;

        return find(parent[node],parent);
    }


}
