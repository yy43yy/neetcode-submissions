class Solution {
    private List<Integer> result = new ArrayList<>(); 
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i<numCourses;i++){
            graph.add(new ArrayList<>());
        }

        for(int[] pair: prerequisites){
            graph.get(pair[0]).add(pair[1]);
        }
        
        
        int[] state = new int[numCourses];


        for(int i = 0; i<numCourses ; i++){
            if(!dfs(i,graph,state)){
                return new int[0];
            };
        }

        int [] answer = new int[result.size()];

        for(int i=0; i<result.size();i++){
            answer[i] = result.get(i);
        } 

        return answer;
    }

    public boolean dfs(int course, List<List<Integer>> graph, int[] state){
        if(state[course] ==2){
            
            return true;
        } 
        if(state[course]==1){
            return false;
        }

        state[course] = 1;

        for(int neighbour:  graph.get(course)){
            if(!dfs(neighbour,graph,state)) return false;
        }

        state[course] =2;
        result.add(course);

        return true;
        
    }
}
