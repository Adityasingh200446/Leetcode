class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st=new Stack<>();
        int n=num.length();
        for(int i=0;i<n;i++){
            char ch=num.charAt(i);
            while(k>0 && !st.isEmpty() && st.peek()>ch){
                st.pop();
                k--;
            }
            st.push(ch);
        }
        while(k>0){
            st.pop();
            k--;
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<st.size();i++){
            ans.append(st.get(i));
        }
        int i=0;
        while(i<ans.length() && ans.charAt(i)=='0'){
            i++;
        }
        String result=ans.substring(i);
        return result.isEmpty() ? "0":result;
    }
}