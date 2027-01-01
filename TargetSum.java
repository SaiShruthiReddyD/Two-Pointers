import java.util.*;
public class TargetSum{
    static int[] ts(int arr[],int target){
        Arrays.sort(arr);
        int i=0;
        int n=arr.length;
        int j=n-1;
        while(i<j){
            int sum=arr[i]+arr[j];
            if(sum==target){
                return new int[]{arr[i],arr[j]};
            }
            else if(sum>target){
                j--;
            }else if(sum<target){
                i++;
            }
        }return new int[]{-1,-1};
    }
    public static void main(String args[]){
        int p[]={1,20,7,6,5};
        int t=12;
        System.out.println(Arrays.toString(ts(p,t)));
    }
}