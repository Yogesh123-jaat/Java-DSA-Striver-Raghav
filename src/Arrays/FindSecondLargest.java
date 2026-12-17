package Arrays;

import java.util.ArrayList;

public class FindSecondLargest 
{
	public static void main(String[] args) 
	{
		int[] arr = {12,-8,45,114,-74,85,65,20,36,48,-41};
		
		ArrayList<Integer> list1 = secondLargest(arr);
		ArrayList<Integer> list2 = secondSmallest(arr);
		
		System.out.println(list1);
		System.out.println(list2);
	}
	
	public static ArrayList<Integer> secondSmallest(int[] arr)
	{
		int smallest = arr[0];
		int sSmallest = Integer.MAX_VALUE;
		
		for(int i = 1; i < arr.length; i++)
		{
			if(arr[i] < smallest)
			{
				sSmallest = smallest;
				smallest = arr[i];
			}
			else if(arr[i] != smallest && arr[i] < sSmallest)  // arr[i] > smallest
			{
				sSmallest = arr[i];
			}
		}
		
		ArrayList<Integer> list = new ArrayList<>();
		list.add(smallest);
		list.add(sSmallest);
		
		return list;
	}
	
	public static ArrayList<Integer> secondLargest(int[] arr)
	{
		int largest = arr[0];
		int sLargest = Integer.MIN_VALUE;
		
		for(int i = 1; i < arr.length; i++)
		{
			if(arr[i] > largest)
			{
				sLargest = largest;
				largest = arr[i];
			}
			else if(arr[i] < largest && arr[i] > sLargest)
			{
				sLargest = arr[i];
			}
		}
		
		ArrayList<Integer> list = new ArrayList<>();
		list.add(largest);
		list.add(sLargest);
		
		return list;
	}
}
