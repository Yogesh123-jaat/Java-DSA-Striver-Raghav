package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class RearrangeArrayElementsBySign 
{
	public static void main(String[] args) 
	{
		int[] arr = {3,1,-2,-5,2,-4};
		
		System.out.println(Arrays.toString(rearrangeArrayBrute(arr)));
		System.out.println(Arrays.toString(rearrangeArrayOptimal(arr)));
	}
	
	public static int[] rearrangeArrayOptimal(int[] nums) 
    {
        int n = nums.length;
        int[] ans = new int[n];
        int posIdx = 0;
        int negIdx = 1;

        for(int i = 0; i < n; i++)
        {
            if(nums[i] < 0)
            {
                ans[negIdx] = nums[i];
                negIdx += 2;
            }
            else
            {
                ans[posIdx] = nums[i];
                posIdx += 2;
            }
        }    

        return ans;
    }
	
	public static int[] rearrangeArrayBrute(int[] arr)
	{
		ArrayList<Integer> pos = new ArrayList<>();
		ArrayList<Integer> neg = new ArrayList<>();
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] < 0) neg.add(arr[i]);
			else pos.add(arr[i]);
		}
		
		for(int i = 0; i < arr.length / 2; i++)
		{
			arr[2*i] = pos.get(i);
			arr[2*i+1] = neg.get(i);
		}
		
		return arr;
	}
}
