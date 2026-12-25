import java.util.Scanner;
public class do_while1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the positive number: ");
        int num = sc.nextInt();
        do{
            if(num<0){
                System.out.println("You entered: "+num);
                num= sc.nextInt();
            }
        } while(num<0);
    }
}
