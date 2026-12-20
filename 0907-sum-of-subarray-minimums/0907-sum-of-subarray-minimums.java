class Solution {
    public int[] NextSmallerElement(int[] arr){
        int n=arr.length;
        int[] nse=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            nse[i]=st.isEmpty() ? n:st.peek();
            st.push(i);
        }
        return nse;
    }
    public int[] PreviousSmallerElement(int[] arr){
        int n=arr.length;
        int[] pse=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            pse[i]=st.isEmpty() ? -1:st.peek();
            st.push(i);
        }
        return pse;
    }
    public int sumSubarrayMins(int[] arr) {
        int n=arr.length;
        long sum=0;
        long mod=1000000007;
        int[] nse=NextSmallerElement(arr);
        int[] pse=PreviousSmallerElement(arr);

        for(int i=0;i<n;i++){
            long left=i-pse[i];
            long right=nse[i]-i;

            long contri=(long)arr[i]*left*right;
            sum=(sum+contri)%mod;
        }
        return (int) sum;
    }
}