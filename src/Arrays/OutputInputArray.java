package Arrays;

import java.util.Scanner;

public class OutputInputArray 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
//		int[] arr = {5,-8,2,67,45,25,12};
//		
//		for(int i = 0; i < arr.length; i++)
//		{
//			System.out.println(arr[i]);
//		}
		
		int[] arr = new int[7];
		
		for(int i = 0; i < arr.length; i++)
		{
			System.out.print(arr[i] + " ");
		}
		
		// Input
		
		for(int i = 0; i < arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		// Output
		System.out.println("Output : ");
		for(int i = 0; i < arr.length; i++)
		{
			System.out.println(arr[i] * 2);
		}
	}
}
