package dsa.searchbinary;


//TUFF Floor And Ceil number https://takeuforward.org/practice/dsa/floor-and-ceil-in-sorted-array

import java.util.Scanner;

/**
 *
 * @author Siddharth Valecha
 */
public class FloorAndCeiling {
    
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
        int[] ans=getFloorAndCeil(arr,target);
        for(int i=0;i<2;i++){
            System.out.println(ans[i]);
        }
        
    }
    static public int[] getFloorAndCeil(int[] nums, int x) {
      int n=nums.length;
        int low=0;
        int high=n-1;
        int ceil=-1;
        int floor=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==x)
                return new int[]{x,x};
            else if(nums[mid]<x){
                floor=nums[mid];
                low=mid+1;
            }
            else{
                ceil=nums[mid];
                high=mid-1;
            }
        }
        return new int[]{floor,ceil};
    }
}
