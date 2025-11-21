import java.util.Scanner;

/**
 * Write a description of class q1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q1
{
   public static void main(String[]arg)
   {
    Scanner sc=new Scanner(System.in);
   System.out.println("enter first number");
   int first= sc.nextInt();
   
   System.out.println("enter second number");
   int Second= sc.nextInt();
   
   String b=(first==Second)?"equal":"not equal";
   String a=(first>Second)?"first number is greater":"first number is smaller";
   
   System.out.println (b);
   System.out.println (a);
    }
}