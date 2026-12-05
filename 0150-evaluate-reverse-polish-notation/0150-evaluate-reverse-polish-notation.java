class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        int n=tokens.length;
        int a,b;
        for(String s:tokens){
            if(s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")){
                a =st.pop();
                b=st.pop();
                if(s.equals("+")) st.push(b+a);
                else if(s.equals("-")) st.push(b-a);
                else if(s.equals("*")) st.push(b*a);
                else if(s.equals("/")) st.push(b/a);
            }else{
                st.push(Integer.parseInt(s));
            }

        }
        return st.pop();
    }
}