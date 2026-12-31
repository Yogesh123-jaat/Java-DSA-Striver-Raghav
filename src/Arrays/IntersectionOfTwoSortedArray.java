package Arrays;

import java.util.ArrayList;

public class IntersectionOfTwoSortedArray 
{
	public static void main(String[] args) 
	{
		int[] nums1 = {1,2,2,3,5};
		int[] nums2 = {1,2,7};
		
		System.out.println(intersectionArrayBrute(nums1 , nums2));  // TC : O(n1*n2) SC : O(n2)
		System.out.println(intersectionArrayOptimal(nums1 , nums2));  // TC : O(n1+n2) SC : O(n1+n2)
	}
	
	public static ArrayList<Integer> intersectionArrayOptimal(int[] nums1 , int[] nums2)
	{
		ArrayList<Integer> ans = new ArrayList<>();
		int n1 = nums1.length;
		int n2 = nums2.length;
		
		int i = 0;
		int j = 0;
		
		while(i < n1 && j < n2)
		{
			if(nums1[i] == nums2[j])
			{
				ans.add(nums1[i]);
				i++;
				j++;
			}
			else if(nums1[i] < nums2[j])
			{
				i++;
			}
			else if(nums2[j] < nums1[i])
			{
				j++;
			}
		}
		
		return ans;
		
	}
	
	public static ArrayList<Integer> intersectionArrayBrute(int[] nums1 , int[] nums2)
	{
		ArrayList<Integer> arr = new ArrayList<>();
		int[] vis = new int[nums2.length];
		
		for(int i = 0; i < nums1.length; i++)
		{
			for(int j = 0; j < nums2.length; j++)
			{
				if(nums1[i] == nums2[j] && vis[j] == 0)
				{
					arr.add(nums1[i]);
					vis[j] = 1;
					break;
				}
				
				if(nums2[j] > nums1[i]) break;
			}
		}
		
		return arr;
		
	}
}
