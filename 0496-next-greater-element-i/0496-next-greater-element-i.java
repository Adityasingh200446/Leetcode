class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st=new Stack<>();
        int j=0;
        int k=0;
        int[] nums3=new int[nums1.length];
        
        for(int i=0;i<nums1.length;i++){
             st.push(nums1[i]);
        }
        while(!st.isEmpty()){
            int x=st.pop();
            int ans=-1;
            for(int i=0;i<nums2.length;i++){
            if(nums2[i]==x){
                j=i;
                break;
            }
        }
        for(int i=j+1;i<nums2.length;i++){
            if(nums2[i]>x){
                ans=nums2[i];
                break;
            }
        }
        nums3[nums1.length-1-k]=ans;
        k++;
        }
        return nums3;
    }
}