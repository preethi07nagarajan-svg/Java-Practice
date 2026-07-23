import java.util.Scanner;
public class Studentdata {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        String name=scan.nextLine();
        Double score=scan.nextDouble();
        scan.nextLine();
        int age=scan.nextInt();
        scan.nextLine();
        String dept=scan.nextLine();
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Score: "+score/10+"/10");
        System.out.println("Department: "+dept);

    }

}
