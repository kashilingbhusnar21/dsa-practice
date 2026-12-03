package practic;

import com.sun.tools.javac.Main;

import java.util.Arrays;

public class arrayrev {
    public static void main(String[] args) {




        int arr[]={1,3,4,5,6,7,4,44,22,4,55,61,8,6,7,8};
        int n=arr.length;
       int largest= Integer.MIN_VALUE;
       int secondlargest=Integer.MIN_VALUE;


       for(int i=0;i<n;i++){
           if(arr[i]>largest){
               largest=arr[i];
           }
           else if(arr[i]> largest && arr[i]>secondlargest){
               secondlargest=arr[i];
           }
       }
       if(secondlargest== Integer.MIN_VALUE){
           System.out.println(" not present ");
       }else{
           System.out.println(" sec"+secondlargest);
       }
          }

}
