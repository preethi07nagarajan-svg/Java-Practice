import java.util.Scanner;
public class StudentGrade {
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        int mark= scan.nextInt();
        if (mark>=90 && mark<=100)
        {
            System.out.println("Grade A");
        }
        else if(mark>=80 && mark<=89)
        {
            System.out.println("Grade B");
        }
        else if(mark>=70 && mark<=79)
        {
            System.out.println("Grade c");
        }
        else if(mark>=60 && mark<=69)
        {
            System.out.println("Grade d");
        }
        else
        {
            System.out.println("Grade f");
        }
    }
}
