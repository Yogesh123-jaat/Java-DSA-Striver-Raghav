package Arrays;

import java.util.HashMap;
import java.util.Map;

public class FindElementThatAppearsOnesOtherTwiceStriver 
{
	public static void main(String[] args) 
	{
		int[] arr = {1,2,2,3,3,4,4};
		
		System.out.println(brute(arr));
		System.out.println(better(arr));
		System.out.println(better2(arr));
		System.out.println(optimal(arr));
	}
	
	public static int better2(int[] arr)
	{
		HashMap<Integer , Integer> map = new HashMap<>();
		
		for(int i = 0; i < arr.length; i++)
		{
			map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
		}
		
		for(Map.Entry<Integer , Integer> entry : map.entrySet())
		{
			if(entry.getValue() == 1) return entry.getKey();
		}
		
		return -1;
	}
	
	public static int optimal(int[] arr)
	{
		int xor = 0;
		for(int i = 0; i < arr.length; i++)
		{
			xor = xor ^ arr[i];
		}
		
		return xor;
	}
	
	public static int better(int[] arr)
	{
		int max = Integer.MIN_VALUE;
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] > max) max = arr[i];
		}
		
		int[] hash = new int[max+1];
		
		for(int i = 0; i < arr.length; i++)
		{
			hash[arr[i]]++;
		}
		
		for(int i = 0; i < arr.length; i++)
		{
			if(hash[arr[i]] == 1) return arr[i];
		}
		
		return -1;
	}
	public static int brute(int[] arr)
	{
		for(int i = 0; i < arr.length; i++)
		{
			int cnt = 0;
			for(int j = 0; j < arr.length; j++)
			{
				if(arr[i] == arr[j])
				{
					cnt++;
				}
			}
			
			if(cnt == 1) return arr[i];
		}
		
		return -1;
	}
}
