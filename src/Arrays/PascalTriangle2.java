package Arrays;

public class PascalTriangle2 
{
	public static void main(String[] args) 
	{
		int n = 6;    // n row me n elements so that n columns
		
		for(int c = 1; c <= n; c++)
		{
			System.out.print(funNcRBrute(n-1 , c-1) + " ");
		}
		System.out.println();
		
		optimal(n);   // TC : O(N) SC : O(1)
	}
	
	public static void optimal(int n)
	{
		int ans = 1;
		System.out.print(ans + " ");
		
		for(int i = 1; i < n; i++)
		{
			ans = ans * (n-i);
			ans = ans/i;
			
			System.out.print(ans + " ");
		}
	}
	
	public static int funNcRBrute(int n , int r)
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
