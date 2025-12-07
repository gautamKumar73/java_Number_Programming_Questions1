import java.util.Scanner;
class largestgNum 
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) 
	{
		
		System.out.print("Enter a value: ");
		int a=sc.nextInt();
		System.out.print("Enter b value: ");
		int b=sc.nextInt();
		System.out.print("Enter c value: ");
		int c=sc.nextInt();
		if(a>b){
			System.out.println("largest value is: "+a);
		}else if(b>c){
			System.out.println("largest value is: "+b);
		}else{
			System.out.println("largest value is: "+c);
		}
		
		
		
		
	/*	int res=a>b?a:b>c?b:c>a?c:a;
		System.out.println("Answer is: "+res); 
		*/
		
		
	}
} 
