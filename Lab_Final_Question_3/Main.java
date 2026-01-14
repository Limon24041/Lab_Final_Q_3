import java.util.Scanner;

public class Main {
    public static double gradePoint(int marks) {
        if (marks >= 80) return 4.00;
        else if (marks >= 75) return 3.75;
        else if (marks >= 70) return 3.50;
        else if (marks >= 65) return 3.25;
        else if (marks >= 60) return 3.00;
        else if (marks >= 55) return 2.75;
        else if (marks >= 50) return 2.50;
        else if (marks >= 45) return 2.25;
        else if (marks >= 40) return 2.00;
        else return 0.00;
    }

    public static String grade(double cgpa) {
        if (cgpa >= 4.00) return "A+";
        else if (cgpa >= 3.75) return "A";
        else if (cgpa >= 3.50) return "A-";
        else if (cgpa >= 3.25) return "B+";
        else if (cgpa >= 3.00) return "B";
        else if (cgpa >= 2.75) return "B-";
        else if (cgpa >= 2.50) return "C+";
        else if (cgpa >= 2.25) return "C";
        else if (cgpa >= 2.00) return "D";
        else return "F";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Student ID: ");
        String studentId = sc.nextLine();
        System.out.print("No. of courses: ");
        int n = sc.nextInt();
        int totalCredit = 0;
        double totalWeightedGP = 0.0;

        for (int i = 1; i <= n; i++) {
            System.out.print("C" + i + ": Credit (Max 3): ");
            int credit = sc.nextInt();
            System.out.print("CT (Max 30): ");
            int ct = sc.nextInt();
            System.out.print("AT (Max 10): ");
            int at = sc.nextInt();
            System.out.print("FE (Max 60): ");
            int fe = sc.nextInt();
            int totalMarks = ct + at + fe;
            double gp = gradePoint(totalMarks);
            totalCredit += credit;
            totalWeightedGP += credit * gp;
        }

        double cgpa = totalWeightedGP / totalCredit;
        String finalGrade = grade(cgpa);
        System.out.printf("\nStudent ID: %s\n Credit Taken: %d\n Credit Earned: %d\n CGPA: %.2f, Grade: %s\n",
                studentId, totalCredit, totalCredit, cgpa, finalGrade);
        sc.close();
    }
}
