import java.util.Scanner;
class palindrome
{
	static Scanner sc=new Scanner(System.in);
	public static void main (String [] args){
		System.out.print("Enter the number");
		int number =sc.nextInt();
		boolean res=isPalindrome(number);
		if(res){
			System.out.println("it is a palindrome number");
		}else{
			System.out.println("it is not a palindrome number");
		}
		
	}
	public static boolean isPalindrome(int n)
	{
		int rev=0;
		int temp=n;
		while(n>0){
			rev=(rev*10)+(n%10);
			n=n/10;
		}
		return temp==rev;
	}
}
