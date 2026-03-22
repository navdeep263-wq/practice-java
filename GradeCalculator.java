import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks: ");
        int marks = sc.nextInt();

        if (marks>=50) {
            System.out.println("The Student Grade is A+ ");
        }else if(marks>=30){
            System.out.println("The Student Grade is B ");
        }else{
            System.out.println("The Student Grade is C ");
        }
    
      

    }
}
