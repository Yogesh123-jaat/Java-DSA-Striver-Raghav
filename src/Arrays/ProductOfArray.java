package Arrays;

import java.util.Scanner;

public class ProductOfArray 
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
		int mul = 1;
		for(int i = 0; i < arr.length; i++)
		{
			mul *= arr[i];
		}
		
		System.out.println("Mul of the array : " + mul);
	}
}
