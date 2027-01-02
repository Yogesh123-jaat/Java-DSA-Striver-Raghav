package Arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum 
{
	public static void main(String[] args) 
	{
		int[] arr = {2,6,5,8,11};
		int target = 14;
		
		System.out.println(Arrays.toString(brute(arr , target)));
		System.out.println(Arrays.toString(better(arr , target)));  // TC : O(N*logN)  SC : O(N)
		System.out.println(Arrays.toString(optimal(arr , target)));  // TC : O(N) + O(NlogN) SC : O(1)
	}
	
	public static int[] optimal(int[] arr , int target)
	{
		Arrays.sort(arr);
		
		int left = 0;
		int right = arr.length - 1;
		
		while(left < right)
		{
			int sum = arr[left] + arr[right];
			
			if(sum == target) {
				return new int[] {left , right};
			}
			else if(sum < target) left++;
			else right--;
		}
		
		return new int[] {-1,-1};
	}
	
	public static int[] better(int[] arr , int target)
	{
		int n = arr.length;
		
		if(n < 2) return new int[0];
		
		Map<Integer , Integer> map = new HashMap<>();
		for(int i = 0; i < n; i++)
		{
			int a = arr[i];
			int more = target - a;
			
			if(map.containsKey(more))
			{
				return new int[] {
						map.get(more) , i
				};
			}
			
			map.put(arr[i] , i);
		}
		
		return new int[] {-1,-1};
		
		
	}
	
	public static int[] brute(int[] arr , int target)
	{
		for(int i = 0; i < arr.length - 1; i++)
		{
			for(int j = i + 1; j < arr.length; j++)
			{
				if((arr[i] + arr[j]) == target)
				{
					return new int[] {i,j};
				}
			}
		}
		
		return new int[] {-1,-1};
	}
}
