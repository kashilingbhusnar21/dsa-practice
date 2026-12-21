package ARRAY;
import java.util.HashMap;
import java.util.Arrays;

public class TwoSum {

    public static int[] twoSum(int[] arr, int target) {
        //HashMap<Integer, Integer> map = new HashMap<>();

        HashMap<Integer,Integer> map= new HashMap<>();

        for(int i=0;i<arr.length;i++){



        }
        return new int []{-1,-1};


    }

    public static void main(String[] args) {
     int []arr ={12,4,5,7,88,9};
     int target=97;

     int [] result =twoSum(arr,target);
        System.out.println(Arrays.toString(result));
    }
}
