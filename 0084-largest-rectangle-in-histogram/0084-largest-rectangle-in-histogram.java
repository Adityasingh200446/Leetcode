class Solution {
    public int[] NextSmallerElement(int[] arr){
        Stack<Integer> st=new Stack<>();
        int n=arr.length;
        int[] nse=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            nse[i] =st.isEmpty() ? n:st.peek();
            st.push(i);
        }
        return nse;
    }
    public int[] PreviousSmallerElement(int[] arr){
        Stack<Integer> st=new Stack<>();
        int n=arr.length;
        int[] pse=new int[n];
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            pse[i] =st.isEmpty() ? -1:st.peek();
            st.push(i);
        }
        return pse;
    }
    public int largestRectangleArea(int[] heights) {
        int area=0;
        int n=heights.length;
        int[] nse=NextSmallerElement(heights);
        int[] pse=PreviousSmallerElement(heights);

        for(int i=0;i<n;i++){
            int width=nse[i]-pse[i]-1;
            int CurrentArea=heights[i]*width;
            area=Math.max(area,CurrentArea);
        }
        return area;
    }
}