import java.util.Scanner;
public class Studentresult{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks for Subject1: ");
        int subject1 = sc.nextInt();
        System.out.println("Enter marks for Subject2: ");
        int subject2 = sc.nextInt();
        System.out.println("Enter the marks for Subject3: ");
        int subject3 = sc.nextInt();
        int total = subject1 + subject2 + subject3;
        double percentage = total /3.0;
        System.out.println("Total Marks: "+total);
        System.out.println("Percentage: "+percentage + "%");
        if(percentage>=90){
            System.out.println("Garde A");
        }else if(percentage >=80){
            System.out.println("Grade B");
        }else if(percentage>=70){
            System.out.println("Grade C");
        }else if(percentage>=60){
            System.out.println("Grade D");
        }else{
            System.out.println("Garde F");
        }

    }
}