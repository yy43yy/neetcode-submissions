class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> dict = new HashMap<>();

        dict.put('}','{');
        dict.put(')','(');
        dict.put(']','[');

        Deque<Character> stack = new ArrayDeque<>();

        for(char c: s.toCharArray()){
            if(dict.containsKey(c)){
                if(!stack.isEmpty() && dict.get(c).equals(stack.pop())){
                    continue;
                }else{
                    return false;
                }
            }else{
                stack.push(c);
            }
        }


        if(stack.isEmpty()) return true;

        return false;


    }
}
