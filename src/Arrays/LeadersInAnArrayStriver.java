package Arrays;

import java.util.ArrayList;
import java.util.Collections;

public class LeadersInAnArrayStriver 
{
	public static void main(String[] args) 
	{
		int[] arr = {10,22,12,3,0,6};
		
		System.out.println(leadersArrayBrute(arr));  // TC : O(N*N)
		System.out.println(leadersArrayOptimal(arr));
	}
	
	public static ArrayList<Integer> leadersArrayOptimal(int[] arr)
	{
		ArrayList<Integer> ans = new ArrayList<>();
		
		int max = Integer.MIN_VALUE;
		
		for(int i = arr.length - 1; i >= 0; i--)
		{	
			if(arr[i] > max)
			{
				ans.add(arr[i]);
			}
			
			max = Math.max(max, arr[i]);
		}

		return ans;
	}
	
	public static ArrayList<Integer> leadersArrayBrute(int[] arr)
	{
		ArrayList<Integer> ans = new ArrayList<>();
		for(int i = 0; i < arr.length; i++)
		{
			boolean leader = true;
			
			for(int j = i+1; j <arr.length; j++)
			{
				if(arr[j] > arr[i])
				{
					leader = false;
					break;
				}
			}
			
			if(leader) ans.add(arr[i]);
		}
		
		return ans;
	}
}
