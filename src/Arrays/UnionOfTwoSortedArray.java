package Arrays;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class UnionOfTwoSortedArray 
{
	public static void main(String[] args) 
	{
		int[] nums1 = {1,2,3,4,5};
		int[] nums2 = {1,2,7};
		
		
		System.out.println(Arrays.toString(unionArrayBrute(nums1 , nums2)));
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
