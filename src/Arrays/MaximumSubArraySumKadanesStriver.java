package Arrays;

public class MaximumSubArraySumKadanesStriver 
{
	public static void main(String[] args) 
	{
		int[] arr = {-2,-3,4,-1,-2,1,5,-3};
		
		System.out.println(brute(arr));   // TC : O(N^3) SC : O(1)
		System.out.println(better(arr));  // TC : O(N^2) SC : O(1)
		System.out.println(optimal(arr));  // TC : O(N) SC : O(1)
	}
	
	public static int optimal(int[] arr)
	{
		int sum = 0;
		int max = Integer.MIN_VALUE;
		int start = -1;
		int ansStart = -1;
		int ansEnd = -1;
		
		for(int i = 0; i < arr.length; i++)
		{
			if (sum == 0) start = i;
			
			sum += arr[i];
			
			if(sum > max)
			{
				max = sum;
				ansStart = start;
				ansEnd = i;
			}
			
			if(sum < 0)
			{
				sum = 0;
			}
		}
		
		return max;
	}
	
	public static int better(int[] arr)
	{
		int max = Integer.MIN_VALUE;
		
		for(int i = 0; i < arr.length; i++)
		{
			int sum = 0;
			
			for(int j = i; j < arr.length; j++)
			{
				sum += arr[j];
				
				if(sum > max)
				{
					max = sum;
				}
			}
		}
		
		return max;
	}
	
	public static int brute(int[] arr)
	{
		int max = Integer.MIN_VALUE;
		
		for(int i = 0; i < arr.length; i++)
		{
			for(int j = i; j < arr.length; j++)
			{
				int sum = 0;
				
				for(int k = i; k < j; k++)
				{
					sum += arr[k];
				}
				
				if(sum > max)
				{
					max = sum;
				}
			}
		}
		
		return max;
	}
}
