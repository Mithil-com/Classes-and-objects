import java.util.Scanner;
public class Student {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String Student1 = scanner.nextLine();
        int Student1gradelevel = scanner.nextInt();
        double Student1average = scanner.nextDouble();
        scanner.nextLine();
        String student2 = scanner.nextLine();
        int Student2gradelevel = scanner.nextInt();
        double Student2average = scanner.nextDouble();
        displayStudentInfo(Student1, Student1gradelevel, Student1average, student2, Student2gradelevel, Student2average);
    }

public static void displayStudentInfo(String Student1, int Student1gradelevel, double Student1average, String student2, int Student2gradelevel, double Student2average) {
        System.out.println("Name of first student: " + Student1);
        System.out.println("Name of second student: " + student2);
    System.out.println("Grade level student1: " + Student1gradelevel);
    System.out.println("Grade level student 2: " + Student2gradelevel);
    System.out.println("Average of student1: " + Student1average);
    System.out.println("Average of Student2: " + Student2average);
    }
    }
