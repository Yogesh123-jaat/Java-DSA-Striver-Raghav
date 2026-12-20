package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class MoveZeroesToEndStriver 
{
	public static void main(String[] args) 
	{
		int[] arr = {1,0,2,3,2,0,0,4,5,1,0,1,2,3,5,7,4,8};
		
//		movesBrute(arr);
		movesOptimal(arr);
		
		System.out.println(Arrays.toString(arr));
	}
	
	public static void movesOptimal(int[] arr)
	{
		int j = 0;
		
		for(j = 0; j < arr.length; j++)
		{
			if(arr[j] == 0) break;
		}
		
		int i = j+1;
		while(i < arr.length)
		{
			if(arr[i] != 0 && arr[j] == 0)
			{
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				i++;
				j++;
			}
			else if(arr[i] == 0)
			{
				i++;
			}
		}
	}
	
	public static void movesBrute(int[] arr)
	{
		ArrayList<Integer> ans = new ArrayList<>();
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] != 0) ans.add(arr[i]);
		}
		
		for(int i = 0; i < ans.size(); i++)
		{
			arr[i] = ans.get(i);
		}
		
		for(int i = ans.size(); i < arr.length; i++)
		{
			arr[i] = 0;
		}
	}
}
