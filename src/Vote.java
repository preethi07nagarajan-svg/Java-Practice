import java.util.Scanner;
public class Vote {
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        int age=scan.nextInt();
        if(age>=18)
        {
            System.out.println("Eligible to vote");
        }
        else
        {
            System.out.println("Not eligible to vote");
        }
    }
}
