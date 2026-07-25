import java.util.Scanner;
public class Largestoftwo {
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        int num1=scan.nextInt();
        int num2=scan.nextInt();
        if(num1>num2)
        {
            System.out.println("The largest number is: "+num1);
        }
        else if(num1<num2)
        {
            System.out.println("The largest number is: "+num2);
        }
        else
        {
            System.out.println("Both are equal");
        }
    }
}
