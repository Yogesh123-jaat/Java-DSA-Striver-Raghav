package Arrays;

public class MaximumConsecutiveOnesStriver 
{
	public static void main(String[] args) 
	{
		int[] arr = {1,1,0,1,1,1,0,1,1};
		System.out.println(found(arr));
	}
	
	public static int found(int[] arr)
	{
		int cnt = 0;
		int max = 0;
		
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i] == 1)
			{
				cnt++;
				max = Math.max(max, cnt);
			}
			else 
			{
				cnt = 0;
			}
		}
		
		return max;
	}
}
