import java.util.Scanner;

/**
 * Write a description of class MathOperations here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MathOperations
{
   public static void main(String[]arg)
    {
      Scanner sc=new Scanner(System.in);
   System.out.println("what is student's marks");
   int grades= sc.nextInt();
   int a = 40;
   
   String b=(grades>=a)?"pass":"fail";
   System.out.println(b);
    
    }
}