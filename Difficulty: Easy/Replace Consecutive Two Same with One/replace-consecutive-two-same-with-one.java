class Solution {
    public String removeDuplicates(String s) {
        // code here
        Stack<Character> stk=new Stack<>();
        int n=s.length()-1;
        stk.push(s.charAt(n));
        
        for(int i=n-1;i>=0;i--){
            char ele=s.charAt(i);
            if(ele!=stk.peek()){
                stk.push(ele);
            }
        }
      
        StringBuilder result=new StringBuilder();
        while(!stk.isEmpty()){
            result.append(stk.pop());
        }
        return result.toString();
    }
}