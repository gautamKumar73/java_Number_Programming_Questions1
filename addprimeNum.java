import java.util.*;
class addprimeNum 
{
	public static void main(String[] args) 
	{
		int []a={4,5,7,11,13,45,44,55,88,79,51,43};
		System.out.println(Arrays.toString(a));
		int res=addprime(a);
		System.out.print(res);
	}
	public static boolean isPrime(int n)
	{
		if(n==0 || n==1){
			return false;
		}
			for(int i=2; i<n; i++){
				if(n%i==0)
					return false;
			}
			return true;
	}
	
	public static int addprime(int[]a)
	{
		int sum=0;
		for(int i=0; i<a.length; i++)
		{
			if(isPrime(a[i]))
				sum+=a[i];
		}
		return sum;
	}

}
