//package Slidingwindow;
import java.util.*;
public class FirstNegativeNumberineveryWindowofSizeK {
    public static void main(String[] args) {
        int[] arr = {-8, -2, 3, -6, 10};
        int k = 2;
        int totalSum = 0;
        int left = 0;
        int right = 0;
        while(right < arr.length){
            if(right < k){
                int cws = totalSum + arr[right];
                if(totalSum > cws){
                    System.out.print(arr[right] + " ");
                    totalSum = cws;
                } 
                right++;
            }else{
                int cws = totalSum + arr[right] - arr[left];
                if(totalSum - arr[left] > cws){
                    System.out.println(arr[right] + " ");
                    totalSum = cws;
                }
                right++;
                left++;
            }
        }
    }
}
