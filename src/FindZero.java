import java.util.Scanner;
public class FindZero {
    public static void main(String[]args)
    {
       Scanner scan=new Scanner(System.in);
       int num=scan.nextInt();
       if(num<0)
       {
           System.out.println("The given number is Negative");
       }
       else if(num>0)
        {
            System.out.println("The given number is Positive");
        }
       else
        {
            System.out.println("The given number is Zero");
        }
    }
}
