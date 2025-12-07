import java.util.Scanner;
class fabnacci 
{
	static int n1=0, n2=1, n3=0; 
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) 
	{
		System.out.print("Enter the value: ");
		int nummber=sc.nextInt();
		printfabnacci(nummber);
	}
	public static int printfabnacci(int n)
	{
		if(n>=1){
			System.out.println(n3);
		n1=n2;
		n2=n3;
		n3=n1+n2;
		n--;
		printfabnacci(n);	}
		return n3 ;
	}
}