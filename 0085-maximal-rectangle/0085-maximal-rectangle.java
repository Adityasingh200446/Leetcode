class Solution {
     public int[] NextSmallElement(int[] arr){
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
    public int[] PreviousSmallElement(int[] arr){
        int n=arr.length;
        int[] pse=new int[n];
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            pse[i]=st.isEmpty() ? -1:st.peek();
            st.push(i);

        }
        return pse;
    }
    public int largestRectangleArea(int[] heights) {
        int area=0;
        int n=heights.length;

        int[] nse=NextSmallElement(heights);
        int[] pse=PreviousSmallElement(heights);
       for(int i=0;i<n;i++){
            int width=nse[i]-pse[i]-1;
            int CurrentArea=heights[i]*width;
            area=Math.max(area,CurrentArea);
       }
       return area;
    }
public int maximalRectangle(char[][] matrix) {
    if(matrix.length == 0 || matrix[0].length == 0)
        return 0;

    int[] height = new int[matrix[0].length];
    int MaxArea = 0;

    for(int i = 0; i < matrix.length; i++) {
        for(int j = 0; j < matrix[0].length; j++) {
            if(matrix[i][j] == '1')
                height[j]++;
            else
                height[j] = 0;
        }

        MaxArea = Math.max(MaxArea, largestRectangleArea(height));
    }

    return MaxArea;
}
}
