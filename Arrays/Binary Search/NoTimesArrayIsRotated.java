package dsa.searchbinary;

//https://takeuforward.org/practice/dsa/find-out-how-many-times-the-array-is-rotated?sidebar=0

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Siddharth Valecha
 */
public class NoTimesArrayIsRotated {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      ArrayList<Integer> list=new ArrayList();
        System.out.println("Enter number of Elements");
        int n=sc.nextInt();
        System.out.println("Enter elements");
        for(int i=0;i<n;i++){
            list.add(sc.nextInt());
        }
        System.out.println(findKRotationBrute(list));
        
    }
    public static int findKRotationBrute(ArrayList<Integer> nums) {
        int n=nums.size();
        for(int i=0;i<n-1;i++){
            if(nums.get(i)>nums.get(i+1)){
                return i+1;
            }
        }
        return 0;
    }
}
