
package Arrays;

import java.util.Arrays;

public class MulOddIndexAddEvenIndex 
{
	public static void main(String[] args) 
	{
		int[] arr = {14,15,12,78,52,65,41,23,58};
		
		for(int i = 0; i < arr.length; i++)
		{
			if(i % 2 == 1)
			{
				arr[i] = arr[i] * 2;
			}
			else
			{
				arr[i] = arr[i] + 10;
			}
		}
		
		System.out.println(Arrays.toString(arr));
	}
}
