import java.util.Scanner;
public class OddEven{
    public static void main(String[]args)
    {
        Scanner scan=new Scanner(System.in);
        int num1=scan.nextInt();
        if(num1%2==0)
        {
            System.out.println("The given number is Even");
        }
        else{
            System.out.println("The given number is Odd");
        }
    }
}