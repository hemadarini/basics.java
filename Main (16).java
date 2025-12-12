//Write a Java Program to check whether a number is positive or negative.

import java.util.Scanner;   
public class Main
{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println((a>0)?"pos":"neg");
        
    }
    
}