package Arrays;

import java.util.Arrays;

public class ShallowCopyDeepCopy 
{
	public static void main(String[] args) 
	{
		int[] arr = {10,20,30,40};
		int[] brr = new int[arr.length];
		
		for(int i = 0; i < brr.length; i++)
		{
			brr[i] = arr[i];
		}
		
		// brr is deep copy
		int[] x = arr;
		
//		x[0] = 100;
		int[] deep = Arrays.copyOf(arr , arr.length);
		deep[0] = 100;
		System.out.println(deep[0]);
		System.out.println(arr[0]);
	}
}
