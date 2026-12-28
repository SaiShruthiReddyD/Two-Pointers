import java.util.Arrays;
class SortColors{
    public static void main(String[] args){
    int[] arr={0,1,2,0,0,1,0};
    int k=0;
    int i=0;
    int j=arr.length-1;
    while(k<j){
        if(arr[k]==1){
            k++;
        }
        if(arr[k]==0){
            int temp=arr[i];
            arr[i]=arr[k];
            arr[k]=temp;
            i++;
            k++;
        }
        if(arr[k]==2){
            int temp=arr[j];
            arr[j]=arr[k];
            arr[k]=temp;
            j--;
        }
    }
     System.out.println(Arrays.toString(arr));
    }
}