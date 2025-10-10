import java.util.*;

public class studentmarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter total number of Subjects : ");
        int subjects = sc.nextInt();

        int totalMarks = 0;
            for(int i=1 ;i<=subjects; i++) {
                System.out.println("Enter Marks for Subjects " + i + "(out of 100): ");
                int marks = sc.nextInt();
                while(marks<0 || marks>100) {
                    System.out.println("Invalid Marks!");
                    System.out.println("Enter marks for Subjects" + i + "(out of 100): ");
                    marks = sc.nextInt();
                }
                totalMarks += marks;
                
            }

            System.out.println("Student Results: ");
            System.out.println("Total marks obtained by student is: " + totalMarks);

            int AVG = totalMarks / subjects;
            System.out.println("Average Percentage: " + AVG);

            if(AVG>=90) {
                System.out.println("Your Grade: A");
            } 
            else if(AVG>=80) {
                System.out.println("Your Grade: B");
            }
            else if(AVG>=70) {
                System.out.println("Your Grade : C");
            }
            else if(AVG>=60) {
                System.out.println("Your Grade: D");
            }
            else if(AVG>=50) {
                System.out.println("Your Grade: E");
            }
            else {
                System.out.println("Your Grade : F");
            }

            sc.close();
    }
}
