class Solution {
    public String removeStars(String s) {
        Stack<Character> stack = new Stack<>();
        StringBuilder ans=new StringBuilder();
        char[] ch = s.toCharArray();
       for(int i =0 ; i<ch.length;i++){
        if(ch[i]=='*'){
            stack.pop();
        }else{
            stack.push(ch[i]);
        }
       }
      while(!stack.isEmpty()) {
            ans.append(stack.pop());
        }
    
        return ans.reverse().toString();
    }
}