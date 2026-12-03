package ARRAY;//package ARRAY;
import java.util.Arrays;
import java.util.Scanner;
public class day3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]={3,5,1,5,7,99,7,5};

        int n=arr.length;

       for(int i=0;i<n;i++){
           for(int j=0;j<n-1;j++){

               if(arr[j]>arr[j+1]){
                   int temp=arr[j];
                   arr[j]=arr[j+1];
                   arr[j+1]=temp;

               }
           }
       }
       for( int val  : arr){
           System.out.println(val);
       }

    }
}