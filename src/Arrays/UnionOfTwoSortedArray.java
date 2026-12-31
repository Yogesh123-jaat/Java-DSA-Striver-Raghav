package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class UnionOfTwoSortedArray 
{
	public static void main(String[] args) 
	{
		int[] nums1 = {1,2,3,4,5};
		int[] nums2 = {1,2,7};
		
		
		System.out.println(Arrays.toString(unionArrayBrute(nums1 , nums2)));  // TC : O((n+m)log(n+m)) SC: O(n+m)
		System.out.println(unionArrayOptimal(nums1 , nums2));  // TC : O(n1+n2) SC : O(n1+n2) 
	}
	
	public static ArrayList<Integer> unionArrayOptimal(int[] nums1 , int[] nums2)
	{
		int n1 = nums1.length;
		int n2 = nums2.length;
		
		ArrayList<Integer> arr = new ArrayList<>();
		
		int i = 0;
		int j = 0;
		
		while(i < n1 && j < n2)
		{
			if(nums1[i] <= nums2[j])
			{
				if(arr.size() == 0 || arr.get(arr.size() - 1) != nums1[i])
				{
					arr.add(nums1[i]);
				}
				i++;
			}
			else
			{
				if(arr.size() == 0 || arr.get(arr.size() - 1) != nums2[j])
				{
					arr.add(nums2[j]);
				}
				j++;
			}
		}
		
		
		while(j < n2)
		{
			if(arr.size() == 0 || arr.get(arr.size() - 1) != nums2[j])
			{
				arr.add(nums2[j]);
			}
			j++;
		}
		
		while(i < n1)
		{
			if(arr.size() == 0 || arr.get(arr.size() - 1) != nums1[i])
			{
				arr.add(nums1[i]);
			}
			i++;
		}
		
		return arr;
	}
	
	public static int[] unionArrayBrute(int[] nums1 , int[] nums2)
	{
		Set<Integer> unionSet = new TreeSet<>();
		
		for(int value : nums1)
		{
			unionSet.add(value);
		}
		
		for(int value : nums2)
		{
			unionSet.add(value);
		}
		
		int[] union = new int[unionSet.size()];
		
		int i = 0;
		
		for(int value : unionSet)
		{
			union[i++] = value;
		}
		
		return union;
	}
}
