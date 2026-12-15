public class MaxSubArray {
    static int maxSubarray(int arr[], int winSize){
        int n=arr.length;
        int i=0;
        int j=0;
        int winSum=0,maxSum=Integer.MIN_VALUE;
        while(j<n){
            winSum+=arr[j];
            j++;
            if(j-i==winSize){
                maxSum=Math.max(maxSum,winSum);
                winSum-=arr[i];
                i++;
            }
        }return maxSum;
    }
    public static void main(String[] args) {
        int arr[]={12,12,1,11};
        int winSize=3;
        System.out.println(maxSubarray(arr,winSize));
    }
}
