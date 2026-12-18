class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st=new Stack<>();
        Queue<Integer> q= new LinkedList<>();
        int[] nums3=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            q.add(nums1[i]);
        }
        for(int i=nums2.length-1;i>=0;i--){
                int ans=-1;
            while(!st.isEmpty() &&st.peek()<=nums2[i]){
                st.pop();
            }
                if(!st.isEmpty()){
                    ans=st.peek();
                }
                st.push(nums2[i]);
                if(q.contains(nums2[i])){
                    int index=0;
                    for(int j=0;j<nums1.length;j++){
                        if(nums1[j]==nums2[i]){
                            index=j;
                            break;
                        }
                    }
                    nums3[index]=ans;
                }

            }
            return nums3;
        }
    }
