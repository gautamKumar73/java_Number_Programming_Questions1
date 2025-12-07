import java.util.Scanner;
class perfectSquare
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String [] args)
	{
		System.out.print("Enter the value: ");
		int number=sc.nextInt();
		boolean res=perfectSquare(number);
		System.out.print("O/P is: "+res);
	}
	
	public static boolean perfectSquare(int n)
	{
		for(int i=1; i<n; i++){
			if(n==i*i){
				return true;
			}
		}
		return false;
	}
}
