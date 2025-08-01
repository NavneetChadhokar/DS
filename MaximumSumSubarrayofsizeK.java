//package Slidingwindow;

public class MaximumSumSubarrayofsizeK {
    public static void main(String[] args) {
        int[] arr = {1, 4, 2, 10, 23, 3, 1, 0, 20};
        int k = 4;
        int maxSum = 0;
        int left = 0;
        int right = 0;
        while(right < arr.length){
            if(right < k){
                maxSum = maxSum + arr[right];
                right++;
            }else{
                int windowSum = maxSum - arr[left] + arr[right];
                left++;
                right++;
                maxSum = Math.max(maxSum, windowSum);
            }
        }
        System.out.println(maxSum);
    }
}
