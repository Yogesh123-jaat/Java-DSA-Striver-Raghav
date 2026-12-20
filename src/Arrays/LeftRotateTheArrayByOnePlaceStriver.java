package Arrays;

import java.util.Arrays;

public class LeftRotateTheArrayByOnePlaceStriver 
{
	public static void main(String[] args) 
	{
		int[] arr = {1,2,3,4,5};
		
		leftRotate(arr);    // SC : O(1) TC : O(n)
		
		System.out.println(Arrays.toString(arr));
	}
	
	public static void leftRotate(int[] arr)
	{
		int n = arr.length;
		int temp = arr[0];
		
		for(int i = 1; i < arr.length; i++)
		{
			arr[i-1] = arr[i];
		}
		
		arr[n - 1] = temp;
	}
}
