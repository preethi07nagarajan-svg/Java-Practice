import java.util.Scanner;
public class Operator {
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter your First number: ");
        int num1=scan.nextInt();
        System.out.println("Enter your Second number: ");
        int num2=scan.nextInt();
        System.out.println("Enter your operation +,-,*,/: ");
        char operator = scan.next().charAt(0);
        if(operator=='+') {
            System.out.println(num1 + num2);
        }
        else if(operator=='-')
        {
        System.out.println(num1-num2);
        }
        else if(operator=='*')
        {
        System.out.println(num1*num2);
        }
        else if(operator=='/')
        {
        System.out.println(num1/num2);
        }
        else{
            System.out.println("Invalid Operator");
        }
    }
}
