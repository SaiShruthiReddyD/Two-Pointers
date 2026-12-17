class MinimumSizeSubArraySum{
    static int minSize(int[] arr,int target){
        int n=arr.length;
        int j=0;
        int i=0;
        int sum=0;
        int k=0;
        int minSize=Integer.MAX_VALUE;
        while(j<n){
            sum+=arr[j];
            k++;
            j++;
            if(sum>=target){
                if(minSize>k){
                  minSize=k;
                  k=0;
                  sum=0;
                  j=i+1;
                  i++;
                }
            }
        } if(arr[n-1]>=target){
            minSize=1;
        }
        return minSize;
    }
    public static void main(String[] args){
        int arr[]={1,8,7,2,1,9};
        int target=9;
        System.out.println(minSize(arr,target));
    }
}