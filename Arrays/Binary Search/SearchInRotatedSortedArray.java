package dsa.searchbinary;

//33. Search in Rotated Sorted Array  https://leetcode.com/problems/search-in-rotated-sorted-array/description/

import java.util.Scanner;

/**
 *
 * @author Siddharth Valecha
 */
public class SearchInRotatedSortedArray {
    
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
        System.out.println("Enter Target");
        int target=sc.nextInt();
        System.out.println(search(arr,target));
        
    }
    public static int search(int[] nums, int target) {
            int n=nums.length;
            int low=0;
            int high=n-1;
            while(low<=high){
                int mid=low+(high-low)/2;
                if(target==nums[mid]) return mid;
                
                if(nums[low]<=nums[mid]){
                //left half is sorted 
                if(target>=nums[low] && target<=nums[mid]){
                    high=mid-1;
                }
                else{
                    low=mid+1;
                }
            }
            else{
                 //right is sorted 
                 if (target >= nums[mid] && target <= nums[high]){
                    low=mid+1;
                 }
                else {
                    high=mid-1;
                }
            }

        }
        return -1;
    }
}
