import java.util.*;
class preacticeAllQuestions 
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) 
	{
		/*int a=30;
		int b=20;
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println(a+" "+b);
		
		int a=90;
		int b=50;
		int c=20;
		
		if(a>b && a>c)
		{
			System.out.println("A is largest value");
		}else if(b>a && b>c)
		{
			System.out.println("B is largest value");
		}else if(c>b && c>a)
		{
						System.out.println("C is largest value");
		}
		
		System.out.print("Enter the year: ");
		int year=sc.nextInt();
		if(year%400!=0 && year%4==0 || year%400==0)
		{
			System.out.println("it is a leap year");
		}else{
			System.out.println("it is not a leap year");
		}
		
		
		//compound interest
		
		System.out.print("Enter Principle Amount: ");
		int p=sc.nextInt();
		System.out.print("Enter rate of interest: ");
		int r=sc.nextInt();
		System.out.println("Enter the time: ");
		int t=sc.nextInt();
		
		double interest=p*Math.pow((1+r/100),t);
		System.out.println("compound interest is: "+interest);
		
		
		System.out.print("Enter the number: ");
		int n=sc.nextInt();
		if(n%2==0)
		{
			System.out.println("it is a even number.");
		}else
		{
			System.out.println("it is a odd number.");
		}
		
		System.out.print("Enter the number: ");
		int n=sc.nextInt();
		int ans=1;
		for(int i=n; i>=1; i--)
		{
			System.out.print(i+"*");
			ans*=i;
		}
		System.out.println(":"+ans);
		
		System.out.print("Enter the number: ");
		int n=sc.nextInt();
		if(isPalindrome(n))
		{
			System.out.println("it is a palindrome.");
		}else{
			System.out.println("it is not a palindrome");
		}
		
		
	}
	public static boolean isPalindrome(int n)
	{
		int reserve=n;
		
		int rev=0;
		while(n>0)
		{
			rev=rev*10+(n%10);
			n=n/10;
		}
		return reserve==rev;
		
		System.out.print("Enter the number: ");
		int n=sc.nextInt();
		if(isPrime(n))
		{
			System.out.println("it is a Prime number.");
		}else{
			System.out.println("it is not a prime number");
		}
		
	}
	public static boolean isPrime(int n)
	{
		if(n<2)
			return false;
		for(int i=2; i<n; i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
	
		
		System.out.print("Enter Start value: ");
		int s=sc.nextInt();
		System.out.print("Enter End Value: ");
		int e=sc.nextInt();
		int totalPrime=0;
		for(int i=s;i<=e;i++)
		{
			if(isPrime(i))
			{
				
				System.out.println("it is a prime number.");
				totalPrime++;
			}else{
				System.out.println("it is not a prime number");
			}
		}
		System.out.println("total prime number is: "+totalPrime);
	}
	public static boolean isPrime(int n)
	{
		if(n<2){
			return false;
		}
		for(int i=2; i<n;i++)
		{
			if(n%i==0){
				return false;
			}
		}
		return true;
		
		
		System.out.print("Enter the n value: ");
		int n=sc.nextInt();
		int first=0, second=1; int	next=0;
		for(int i=1; i<n; i++)
		{
			next=first+second;
			System.out.println(first+" + "+second+": "+next+" ");
			first=second;
			second=next;
			
			
		}
		
			
			
			System.out.print("Enter the digit: ");
			int digit=sc.nextInt();
			int length=findlength(digit);
			if(isArmStrong(digit, length ))
		{
			System.out.println("it is a armstrong number");
		}else{
			System.out.println("it is not a armstrong number");
		}
	}
	public static int findlength(int n)
	{
		int count=0;
		while(n>0)
		{
			n=n/10;
			count++;
		}
		return count;
	}
	public static boolean isArmStrong(int n,int l)
	{
		int reserve=n;
		int sum=0;
		while(n>0)
		{
			int lastDigit=n%10;
			sum+=Math.pow(lastDigit,l);
			n=n/10;
		}
		return reserve==sum;
		
		int n=9;
		for(int i=0; i<n; i++)
		{
			k=i
			for (int j=0;j<n;j++ )
			{
				if(i>=j&&i+j>=n-1){
				System.out.print("*");
				}else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		
		int n=5;
		for(int i=1; i<n; i++)
		{
			for(int j=1; j<n; j++)
			{
				if(i>=j)
				{
					System.out.print(j+" ");
				}else{
					System.out.print(" ");
				}
			}
			System.out.println();
	}
	
	
	int n=9;
	for(int i=1; i<n;i++)
		{
			for(int j=1; j<n; j++)
			{
				if(i>=j&&i+j>=n-1)
				{
					System.out.print(j+" ");
				}else{
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	
		
		int []a={1,2,3,4,5,6,7,8};
		System.out.println(Arrays.toString(a));
		int r=0;
		int l=a.length-1;
		while(r<=l)
		{
			int temp=a[r];
			a[r]=a[l];
			a[l]=temp;
			r++;
			l--;
		}
		System.out.println(Arrays.toString(a));
		
		
		int []a={1,2,3,4,5};
		System.out.println(Arrays.toString(a));
		int n=5;
		for(int i=0; i<n; i++8){
		rotate(a,n);
			System.out.println(Arrays.toString(a));
			
		}
	}
	public static void rotate(int []a, int n)
	{
		for(int i=1; i<5; i++)
		{
			int first =a[0];
			for(int j=1; j<a.length; j++)
			{
				a[j-1]=a[j];
			}
			a[a.length-1]=first;
		}
		
		int []a={2,5,6,7,8,4,4,3,5};
		 System.out.println(Arrays.toString(a));
		   Arrays.sort(a);
		   System.out.println(Arrays.toString(a));
		   int firstvalue=a[0];
		   for(int i=0; i<a.length-1; i++)
		{
			if(firstvalue!=a[i+1])
			{
				firstvalue=a[i+1];
			}else{
				System.out.println(firstvalue);
			}
				
		}
		
		
		int []a={1,2, 3};
		int []b={4,5,6,7};
		int length=a.length+b.length;
		int []c=new int[length];
		for(int i=0,x=0,y=0; i<c.length;i++)
		{
			if(x<a.length){
			c[i]=a[x];
			x++;
			}
			else if(y<b.length)
			{
				c[i]=b[y];
				y++;
			}
			
		}
		System.out.println(Arrays.toString(c));
		
		
		int []a={5,6,8,9,7,11,13,19,20};
		int primeCount=0;
		for(int i=0; i<a.length; i++)
		{
			if(isPrime(a[i]))
			{
				primeCount++;
				System.out.println("it is a prime number");
			}else{
				System.out.println("it is not a prime number");
			}
			
		}
		System.out.println("Number of prime: "+primeCount);
	}
	
	public static boolean isPrime(int n)
	{
		if(n<2)
			return false;
		for(int i=2; i<n; i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
		
		
		String str="abcde";
		String reverse=" ";
		for(int i=str.length()-1; i>=0; i--)
		{
			reverse+=str.charAt(i);
		}
		System.out.println(reverse);
		
		
		String str="ABCcde&$%#";
		int upperCase=0;
		int Lowercase=0;
		int SpecialCase=0;
		for(int i=0; i<str.length(); i++)
		{
			if(str.charAt(i)>=65 && str.charAt(i)<=96)
			{
				upperCase++;
				System.out.println("UpperCase");
			}else if(str.charAt(i)>=97 && str.charAt(i)<=123){
				Lowercase++;
				System.out.println("Lover case");
			}else{
				SpecialCase++;
				System.out.println("Special character");
			}
		}
		System.out.println("upperCase"+upperCase);
		System.out.println("Lowercase"+Lowercase);
		System.out.println("SpecialCase"+SpecialCase);
	
		
		String str="aaa";
		String reserve=str;
		String reverse="";
		for(int i=str.length()-1; i>=0; i--)
		{
			reverse+=str.charAt(i);
		}
		if(reserve.equals(reverse)){
			System.out.println("it is palindrone");
		}else{
			System.out.println("it is not a palindrone");
		}
			*/
			
		 String b="Abcdefgh";
		 char []a=b.toCharArray();
			 System.out.println(Arrays.toString(a));
			  String curent="";
			  String maxLengthStr=" ";
			  
		for(int i=0; i<a.length; i++)
		{
			
		  for(int j=i; j<=a.length-1;j++)
			{
				for(int k=i; k<j; k++)
				{
				
					System.out.print(a[k]);
				}
				System.out.println();
			}
			System.out.println();
		}
		
	}
}
