package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class RearrangeArrayElementsBySign2nd 
{
	public static void main(String[] args) 
	{
		int[] arr = {-1,2,3,4,-3,1};
		System.out.println(Arrays.toString(rearrangeElements(arr)));  // TC : O(2N) SC : O(N)
	}
	
	public static int[] rearrangeElements(int[] arr)
	{
		ArrayList<Integer> pos = new ArrayList<>();
		ArrayList<Integer> neg = new ArrayList<>();
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] < 0)
			{
				neg.add(arr[i]);
			}
			else
			{
				pos.add(arr[i]);
			}
		}
		
		if(pos.size() > neg.size())
		{
			for(int i = 0; i < neg.size(); i++)
			{
				arr[i*2] = pos.get(i);
				arr[i*2+1] = neg.get(i);
			}
			
			int index = neg.size() * 2;
			
			for(int i = neg.size(); i < pos.size(); i++)
			{
				arr[index] = pos.get(i);
				index++;
			}
		}
		else
		{
			for(int i = 0; i < pos.size(); i++)
			{
				arr[i*2] = pos.get(i);
				arr[i*2+1] = neg.get(i);
			}
			
			int index = pos.size() * 2;
			
			for(int i = pos.size(); i < neg.size(); i++)
			{
				arr[index] = neg.get(i);
				index++;
			}
		}
		
		return arr;
	}
}
