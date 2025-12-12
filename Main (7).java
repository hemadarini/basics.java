//swapping of two digits using without thrird variable

import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int a=sc.nextInt();
	    int b=sc.nextInt();
	    b=a+b;
	    a=b-a;
	    b=b-a;
		System.out.println(a+" "+b);
	}
}
