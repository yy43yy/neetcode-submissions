class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i<numCourses; i++){
            graph.add(new ArrayList<>());
        }

        for(int[] pair : prerequisites){
            graph.get(pair[1]).add(pair[0]);
        }

        for(int i = 0; i<numCourses;i++){
            int[] state = new int[numCourses];
            if(!dfs(i,graph,state)) return false;
        }

        return true;


    }

    public boolean dfs(int course, List<List<Integer>> graph, int[] state){
        if(state[course]==1)  return false;
        if(state[course] ==2) return true;
        state[course] = 1;

        for(int neighbour: graph.get(course)){
            if(!dfs(neighbour,graph,state)) return false;
        }

        state[course] =2; 
        return true;
    }
}
