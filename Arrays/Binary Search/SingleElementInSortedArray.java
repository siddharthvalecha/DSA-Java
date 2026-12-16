package dsa.searchbinary;

// 540. Single Element in a Sorted Array https://leetcode.com/problems/single-element-in-a-sorted-array/description/
import java.util.Scanner;

/**
 *
 * @author Siddharth Valecha
 */
public class SingleElementInSortedArray {
    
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
        
        System.out.println(singleNonDuplicateBrute(arr));
        System.out.println(singleNonDuplicate(arr));
        System.out.println(sinlgeNonDupicateClean(arr));
    }
    public static int singleNonDuplicateBrute(int[] nums){
         
        int n = nums.length;
        for (int i = 0; i < n - 1; i += 2) {
            if (nums[i] != nums[i + 1]) {
                return nums[i];
            }
        }
        
        // If no mismatch was found, the single element is at the very last index
        return nums[n - 1];
     }
     public static int  singleNonDuplicate(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        if(nums[0]!=nums[1]) return nums[0];
        if(nums[n-1]!=nums[n-2]) return nums[n-1];
        int low=1;
        int high=n-2;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]!=nums[mid-1] && nums[mid]!=nums[mid+1])
                return nums[mid];
            else{
                if(mid%2==0){
                    //mid at even index
                    if(nums[mid]==nums[mid+1]){
                        //we are in left half go to right
                        low=mid+1;
                    }
                    else if(nums[mid]==nums[mid-1]){
                        //we are in right half go to left
                        high=mid-1;
                    }
                }
                else{
                    //mid at odd index
                    if(nums[mid]==nums[mid-1]){
                        //we are in left half go to right
                        low=mid+1;
                    }
                    else if(nums[mid]==nums[mid+1]){
                        //we are in right half go to left
                        high=mid-1;
                    }
                }
            }
        }
        return -1;
    }
     public static int sinlgeNonDupicateClean(int[] nums){
         int n = nums.length;

        if (n == 1) {
            return nums[0];
        }

        if (nums[0] != nums[1]) {
            return nums[0];
        }

        if (nums[n - 1] != nums[n - 2]) {
            return nums[n - 1];
        }

        int low = 1;
        int high = n - 2;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Check if mid is the single element
            if (nums[mid] != nums[mid - 1] &&
                nums[mid] != nums[mid + 1]) {
                return nums[mid];
            }

            // Determine which half contains the single element
            if ((mid % 2 == 0 && nums[mid] == nums[mid + 1]) ||
                (mid % 2 == 1 && nums[mid] == nums[mid - 1])) {
                //even,odd i.e left half
                low = mid + 1;
            } else {
                //odd, even i.e right half
                high = mid - 1;
            }
        }

        return -1;

     }
}
