class Solution {
    public int[] MaxiLeft(int[] arr){
        int n = arr.length;
        int[] premaxi=new int[n];
        premaxi[0]=arr[0];
        for(int j=1;j<n;j++){
            premaxi[j]=Math.max(premaxi[j-1],arr[j]);
        }
        return premaxi;
    }
    public int[] MaxiRight(int[] arr){
        int n = arr.length;
        int[] sufmaxi=new int[n];
        sufmaxi[n-1]=arr[n-1];
        for(int j=n-2;j>=0;j--){
            sufmaxi[j]=Math.max(sufmaxi[j+1],arr[j]);
        }
        return sufmaxi;
    }
    public int trap(int[] arr) {
        int n=arr.length;
        int total=0;
            int[] PreMax=MaxiLeft(arr);
            int[] SufMax=MaxiRight(arr);
            
        for(int i=0;i<n;i++){
            int leftMax=PreMax[i];
            int rightMax=SufMax[i];
            if(arr[i]<leftMax && arr[i]<rightMax){
                total+=Math.min(leftMax,rightMax)-arr[i];
            }
        }
        return total;

    }
}