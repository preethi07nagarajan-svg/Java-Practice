import java.util.Scanner;
public class do_while2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Addition");
        System.out.println("2.Subraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Exit");
        int choice;
        do{
            System.out.println("Enter a num1: ");
            int a = sc.nextInt();
            System.out.println("Enter a num2: ");
            int b = sc.nextInt();
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Addition is: "+(a+b));
                    break;
                case 2:
                    System.out.println("Subraction is: "+(a-b));
                    break;
                case 3:
                    System.out.println("Multiplication is: "+(a*b));
                    break;
                case 4:
                    System.out.println("Program ended");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        } while(choice!=4);
        sc.close();
    }
}
