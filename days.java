import java.util.Scanner;

/**
 * Write a description of class days here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class days
{
    public static void main(String[]arg)
   {
   Scanner sc=new Scanner(System.in);
   System.out.println("enter days");
   int day= sc.nextInt();
   int year= day/365;
   int remainder1= day%365;
   int month= remainder1/30;
   int days= month%30;
   
   
   
   System.out.println( year+ "years,"+ month+ "month,"+ days+ "days." );
}
}