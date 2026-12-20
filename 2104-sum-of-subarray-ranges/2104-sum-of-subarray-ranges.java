class Solution {
        public int[] nextSmallerElements(int[] arr) {
        // Your code goes here
        int n=arr.length;
        int[] nse=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            nse[i]=st.isEmpty() ? n:st.peek();
            st.push(i);
        }
        return nse;
    }
    public int[] PrevSmallerElement(int[] arr) {
        // Your code goes here
        int n=arr.length;
        int[] pse=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            pse[i]=st.isEmpty() ? -1:st.peek();
            st.push(i);
        }
        return pse;
    }
    public int[] nextLargerElement(int[] arr) {
        Stack<Integer> st=new Stack<>();
        int[] nge=new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty()&&arr[st.peek()]<=arr[i]){
                st.pop();
            }
            nge[i]=st.isEmpty() ? arr.length:st.peek();
            st.push(i);
        }
        return nge;
    }
    public int[] previousLargerElement(int[] arr) {
        Stack<Integer> st=new Stack<>();
        int[] pge=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty()&&arr[st.peek()]<arr[i]){
                st.pop();
            }
            pge[i]=st.isEmpty() ? -1:st.peek();
            st.push(i);
        }
        return pge;
    }
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long summin=0;
        long summax=0;

    int[] nse = nextSmallerElements(nums);
    int[] pse = PrevSmallerElement(nums);
    int[] nge = nextLargerElement(nums);
    int[] pge = previousLargerElement(nums);

    for(int i=0;i<n;i++){
        //left=(i-pge[i])
        //right=(nge[i]-i)
        // left * right = How many subarrays contain nums[i] as maximum
        // Multiply by nums[i] to get its total contribution.
        long maxcontri=(long)nums[i]*(i-pge[i])*(nge[i]-i);
        // left * right = How many subarrays contain nums[i] as minimum
        // Multiply by nums[i] to get its total contribution.
        long mincontri=(long)nums[i]*(i-pse[i])*(nse[i]-i);
        summin+=mincontri;
        summax+=maxcontri;
    }
    return summax-summin;
    
    }
}