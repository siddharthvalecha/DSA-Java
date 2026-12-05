package dsa.searchbinary;

//34. Find First and Last Position of Element in Sorted Array  https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/description/

import java.util.Scanner;

/**
 *
 * @author Siddharth Valecha
 */
public class FindFirstAndLastPosition {
    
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
        int[] ans=searchRange(arr,target);
        int[] ans1=searchRangeOptimal(arr,target);
        for(int i=0;i<2;i++){
            System.out.println(ans[i]);
            System.out.println(ans1[i]);
        }
        
    }
    public static int[] searchRange(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        int firstOccurrence = -1;
        int lastOccurrence = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                firstOccurrence = mid;
                lastOccurrence = mid;

                
                int leftSearch = binarySearch(nums, low, mid - 1, target, true);
                if (leftSearch != -1) {
                    firstOccurrence = leftSearch;
                }

                // Search right subarray for a later occurrence
                int rightSearch = binarySearch(nums, mid + 1, high, target, false);
                if (rightSearch != -1) {
                    lastOccurrence = rightSearch;
                }
                break;
            } else if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return new int[]{firstOccurrence, lastOccurrence};
    }

    public static int binarySearch(int[] nums, int left, int right, int target, boolean isFirst) {
        int boundIndex = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                boundIndex = mid;
                if (isFirst) {
                    right = mid - 1; // Narrow search to the left
                } else {
                    left = mid + 1;  // Narrow search to the right
                }
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return boundIndex;
    }
    public static int[] searchRangeOptimal(int[] nums, int target) {
        int first = findOccurrence(nums, target, true);
        int last = findOccurrence(nums, target, false);

        return new int[]{first, last};
    }
    public static int findOccurrence(int[] nums, int target, boolean findFirst) {

        int low = 0;
        int high = nums.length - 1;
        int ans = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {

                ans = mid;

                if (findFirst) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }

            } else if (nums[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }
}
