package Arrays;

public class PascalTriangle1 
{
	public static void main(String[] args) 
	{
		int r = 5;
		int c = 3;
		System.out.println(funNcR(r-1 , c-1));  // TC : O(r) SC : O(1)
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
