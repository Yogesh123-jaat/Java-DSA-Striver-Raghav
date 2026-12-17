package Arrays;

import java.util.Scanner;

public class PrintMaxInArray 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the array size : ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		for(int i = 0; i < arr.length; i++)
		{
			System.out.println("Enter arr["+ i +"] : ");
			arr[i] = sc.nextInt();
		}
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		for(int i = 0; i < arr.length; i++)
		{
			if(max < arr[i])
			{
				max = arr[i];
			}
			if(min > arr[i])
			{
				min = arr[i];
			}
		}
		
		System.out.println("Max : " + max);
		System.out.println("Min : " + min);
		
	}
}
