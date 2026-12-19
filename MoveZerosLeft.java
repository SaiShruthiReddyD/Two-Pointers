import java.util.*;
public class MoveZerosLeft {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }int[] arr1=new int[n];
        int count = n-1;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr1[count--] = arr[i];
            }
        }
        System.out.println(Arrays.toString(arr1));
    }
}
