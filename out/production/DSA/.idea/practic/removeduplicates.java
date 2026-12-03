package practic;

import java.util.*;
import practic.*;
public class removeduplicates {

    public static void main(String[] args) {

        int arr[] = {1, 3, 4, 3, 3, 3, 2, 4, 56, 77, 6, 5, 4, 1};

        Set<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        System.out.println(set);
    }
}