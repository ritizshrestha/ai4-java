import java.util.Scanner;

/**
 * Write a description of class q3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q3
{
   public static void main(String[]arg)
   {
   Scanner sc=new Scanner(System.in);
   System.out.println("enter second");
   int sec= sc.nextInt();
   int hour= sec/3600;
   int remainder1= sec%3600;
   int min= remainder1/60;
   int remainder2= remainder1%60;
   int remaindersec= remainder2%60;
   
   
   System.out.println( hour+ "hours,"+ min+ "min,"+ remaindersec+ "seconds." );
   
    
    
    }
}