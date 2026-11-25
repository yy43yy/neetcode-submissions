class Solution {
    private List<List<String>> result = new ArrayList<>();
    public List<List<String>> partition(String s) {
        List<String> path = new ArrayList<>();
        backtrack(0,path,s);
        return result;

    }

    public void backtrack(int start, List<String> path, String s){
        
        if(start == s.length()){
            result.add(new ArrayList<>(path));
            return;
        }

        for(int i = start; i<s.length();i++){
            String sub = s.substring(start,i+1);
            if(checkPalin(sub)){
                path.add(sub);
                backtrack(i+1,path,s);
                path.remove(path.size()-1);
            }

        }

    }

    public boolean checkPalin(String s){
        int l = 0;
        int r = s.length()-1;

        while(l<r){
            if(s.charAt(l)==s.charAt(r)){
                l++;
                r--;
            }else{
                return false;
            }
        }
        return true;
    }
}
