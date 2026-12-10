package dsa.searchbinary;

//153. Find Minimum in Rotated Sorted Array https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/

import java.util.Scanner;

/**
 *
 * @author Siddharth Valecha
 */
public class FindMinimumInRotatedArray {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of Array");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter Array elements");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        
        System.out.println(findMinBrute(arr));
                
    }
    public static int findMinBrute(int[] nums){
         
        int minimum = nums[0];
 
        for (int i = 1; i < nums.length; i++) {
            
            if (nums[i] < minimum) {
                minimum = nums[i];
            }
     
    }
               return minimum;
}
}
