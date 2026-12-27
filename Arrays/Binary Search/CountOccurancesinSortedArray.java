package dsa.searchbinary;

//TUF 839 Count Occourances in Sorted Array https://takeuforward.org/practice/dsa/count-occurrences-in-a-sorted-array
import java.util.Scanner;

/**
 *
 * @author Siddharth Valecha
 */
public class CountOccurancesinSortedArray {
    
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
        System.out.println(countOccurrences(arr, target));
    }
    public static int  countOccurrences(int[] arr, int target) {
       int first=findFirst(arr,target);
       if(first==-1) return 0;
       int last=findLast(arr,target);
       return last-first+1;
    }
    public static int findFirst(int[] nums,int target){
        int low=0;
        int high=nums.length-1;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                ans=mid;
                high=mid-1;
            }
            else if(nums[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    } 
    public static int findLast(int[] nums,int target){
        int low=0;
        int high=nums.length-1;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                ans=mid;
                low=mid+1;
            }
            else if(nums[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    } 
}
