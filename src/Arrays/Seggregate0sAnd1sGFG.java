package Arrays;

import java.util.Arrays;

public class Seggregate0sAnd1sGFG 
{
	public static void main(String[] args) 
	{
		int[] arr = {0, 1, 0, 1, 0, 0, 1, 1, 1, 0};
		
		segregate0and1(arr);
		
		System.out.println(Arrays.toString(arr));
	}
	
	public static void segregate0and1(int[] arr) 
	{
        
        int nOfOnes = 0;
        int nOfZeroes = 0;
        
        
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 0) nOfZeroes++;
            else nOfOnes++;
        }
        
        for(int i = 0; i < nOfZeroes; i++)
        {
            arr[i] = 0;
        }
        
        for(int i = nOfZeroes; i < arr.length; i++)
        {
            arr[i] = 1;
        }
    }
}
