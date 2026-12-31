package Arrays;

import java.util.HashMap;

public class MajorityElementStriver 
{
	public static void main(String[] args) 
	{
		int[] nums = {7, 0, 0, 1, 7, 7, 2, 7, 7};
		
		System.out.println(majorityElementBrute(nums)); // TC : O(n1*n2) SC : O(1)
		System.out.println(majorityElementBetter(nums));  // TC : O(N logN) + O(N)  SC : O(N)
		System.out.println(majorityElementOptimal(nums));  // TC : O(N) + O(N) SC : O(1)
		// Moore's Voting Algo
	}
	
	public static int majorityElementOptimal(int[] nums)
	{
		int cnt = 0;
		int ele = -1;
		for(int i = 0; i < nums.length; i++)
		{
			if(cnt == 0)
			{
				cnt = 1;
				ele = nums[i];
			}
			else if(nums[i] == ele)
			{
				cnt++;
			}
			else
			{
				cnt--;
			}
		}
		
		int cnt1 = 0;
		for(int i = 0; i < nums.length; i++)
		{
			if(nums[i] == ele) cnt1++;
		}
		
		if(cnt1 > (nums.length / 2))
		{
			return ele;
		}
		
		return -1;
	}
	
	public static int majorityElementBetter(int[] nums)
	{
		int threshold = nums.length / 2;
		
		HashMap<Integer , Integer> frequencies = new HashMap<>();
		
		for(int value : nums)
		{
			int updatedFrequency = frequencies.getOrDefault(value , 0) + 1;
			frequencies.put(value, updatedFrequency);
			
			if(updatedFrequency > threshold)
			{
				return value;
			}
		}
		
		return -1;
	}
	
	public static int majorityElementBrute(int[] nums)
	{
		for(int i = 0; i < nums.length; i++)
		{
			int cnt = 0;
			for(int j = 0; j < nums.length; j++)
			{
				if(nums[i] == nums[j])
				{
					cnt++;
				}
			}
			
			if(cnt > nums.length/2) return nums[i];
		}
		
		return -1;
	}
}
