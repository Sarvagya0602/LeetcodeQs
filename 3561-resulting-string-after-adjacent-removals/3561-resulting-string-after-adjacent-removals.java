class Solution {
    public String resultingString(String s) {
        char[] chrs=s.toCharArray();
        int n=chrs.length;
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            int v=(int)chrs[i]-97;
            if(!st.isEmpty()){
                int t=st.peek();
                if(v==((t+25)%26) || v==((t+1)%26)){
                    st.pop();
                }else{
                    st.push(v);
                }
            }else{
                st.push(v);
            }
        }
        char[] resultchrs=new char[st.size()];
        int k=0;
        while(!st.isEmpty()){
            resultchrs[k++]=(char)(st.pop()+97);
        }
        int m=resultchrs.length;
        for(int i=0;i<m/2;i++){
            char temp=resultchrs[i];
            resultchrs[i]=resultchrs[m-i-1];
            resultchrs[m-i-1]=temp;
        }
        return new String(resultchrs);
        
    }
}