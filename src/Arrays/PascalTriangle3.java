package Arrays;

import java.util.ArrayList;

public class PascalTriangle3 
{
	public static void main(String[] args) 
	{
		System.out.println(triangle());    // TC : O(n*n*r)
		
		System.out.println(triangleOptimal());  // TC : O(N*N)
		
	}
	
	public static ArrayList<ArrayList<Integer>> triangleOptimal()
	{
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		int n = 6;
		for(int i = 1; i <= n; i++)
		{
			ans.add(optimal(i));
		}
		
		return ans;
	}
	
	public static ArrayList<Integer> optimal(int n)
	{
		ArrayList<Integer> arr = new ArrayList<>();
		int ans = 1;
		arr.add(ans);
		
		for(int i = 1; i < n; i++)
		{
			ans = ans * (n-i);
			ans = ans/i;
			
			arr.add(ans);
		}
		
		return arr;
	}
	
	public static ArrayList<ArrayList<Integer>> triangle()
	{
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		
		for(int r = 1; r <= 6; r++)
		{
			ArrayList<Integer> arr = new ArrayList<>();
			for(int c = 1; c <= r; c++)
			{
				arr.add(funNcR(r-1,c-1));
			}
			ans.add(arr);
		}
		
		return ans;
	}
	
	public static int funNcR(int n , int r)
	{
		int res = 1;
		
		for(int i = 0; i < r; i++)
		{
			res = res * (n-i);
			res = res/(i+1);
		}
		
		return res;
	}
}
