//Write a Java Program to check if a number is power of 2 using bitwise AND.

import java.util.Scanner;   
public class Main
{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.println((a&(a-1))==0);
        
    }
    
}