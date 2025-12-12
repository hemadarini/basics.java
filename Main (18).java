//Write a Java Program to print pass/fail result based on marks.

import java.util.Scanner;   
public class Main
{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();

     System.out.println((a>=50)?"pass":"fail");
    }
    
}