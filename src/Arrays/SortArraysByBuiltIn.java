package Arrays;

import java.util.Arrays;

public class SortArraysByBuiltIn 
{
	public static void main(String[] args) 
	{
		int[] arr = {45,12,65,78,11,2,5,4};
		
		print(arr);
		Arrays.sort(arr);
		print(arr);
	}
	
	public static void print(int[] arr)
	{
		for(int i = 0; i < arr.length; i++)
		{
			System.out.print(arr[i] + " ");
		}
		
		System.out.println();
	}
}
