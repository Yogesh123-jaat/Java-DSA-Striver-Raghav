package Arrays;

import java.util.Arrays;

public class TwoSumOptimalApproach 
{
	public static void main(String[] args) 
	{
		int[] arr = {12,1,5,7,-4,3,2,10};
		int target = 7;
		System.out.println(found(arr , target));
		
	}
	
	public static boolean found(int[] arr , int target)
	{
		Arrays.sort(arr);
		int i = 0;
		int j = arr.length - 1;
		
		while(i != j)
		{
			if((arr[i] + arr[j]) == target) return true;
			else if((arr[i] + arr[j]) > target) j--;
			else i++;
		}
		
		return false;
	}
}
